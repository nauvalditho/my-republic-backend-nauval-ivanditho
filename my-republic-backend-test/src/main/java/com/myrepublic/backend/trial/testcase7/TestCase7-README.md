# Test Case 7

## Problem
Review and Code Improvement Suggestion

## Review
1. One method tries to do too many things

```
// BEFORE: Everything in one massive method
@Transactional
public SimpleResponse update(Object param, String header) {
    // 400+ lines of mixed validation, business logic, and data access
}

// AFTER: Broken down into focused methods
@Transactional
public SimpleResponse update(Object param, String header) {
    try {
        UpdateVendorRequest request = parseRequest(param, header);
        
        SimpleResponse validation = validateRequest(request);
        if (validation != null) return validation;
        
        Vendor vendor = findAndValidateVendor(request.getVendorId());
        if (vendor == null) {
            return new SimpleResponse(GeneralConstants.VALIDATION_CODE, 
                "Vendor tidak ditemukan", "");
        }
        
        updateVendorData(vendor, request);
        updateRelatedData(vendor, request);
        
        return new SimpleResponse(GeneralConstants.SUCCESS_CODE, 
            GeneralConstants.SUCCESS, "");
            
    } catch (Exception e) {
        LOGGER.error("Error updating vendor: {}", e.getMessage(), e);
        return new SimpleResponse(GeneralConstants.FAIL_CODE, 
            "Terjadi kesalahan sistem", "");
    }
}
```

2. First 139 lines of codes only contains request validation. Could have created another class instead of putting it inside the method.

```
// BEFORE: Repetitive validation pattern
if (req.get("vendorId") == null || (req.get("vendorId") != null && EMPTY_STRING.equals(req.get("vendorId")))) {
    return new SimpleResponse(GeneralConstants.VALIDATION_CODE, "Vendor id harus diisi", "");
}

if (req.get("vendorName") == null || (req.get("vendorName") != null && EMPTY_STRING.equals(req.get("vendorName")))) {
    return new SimpleResponse(GeneralConstants.VALIDATION_CODE, "Nama vendor harus diisi", "");
}

if (req.get("vendorType") == null || (req.get("vendorType") != null && EMPTY_STRING.equals(req.get("vendorType")))) {
    return new SimpleResponse(GeneralConstants.VALIDATION_CODE, "Vendor type harus diisi", "");
}

// AFTER: Extract validation utility
public class ValidationUtils {
    public static SimpleResponse validateRequired(Object value, String fieldName) {
        if (value == null || EMPTY_STRING.equals(value.toString())) {
            return new SimpleResponse(GeneralConstants.VALIDATION_CODE, 
                fieldName + " harus diisi", "");
        }
        return null;
    }
    
    public static SimpleResponse validateEnum(String value, String[] allowedValues, String fieldName) {
        if (!Arrays.asList(allowedValues).contains(value.toLowerCase())) {
            return new SimpleResponse(GeneralConstants.VALIDATION_CODE, 
                fieldName + " tidak valid", "");
        }
        return null;
    }
}
```

3. Create DTOs for better readability and reduce casting of data types.
```
// BEFORE: Working with Map<String, Object> everywhere
Map<String, Object> req = om.convertValue(param, Map.class);
String vendorName = (String) req.get("vendorName"); // Unsafe casting

// AFTER: Proper DTOs
public class UpdateVendorRequest {
    private Long vendorId;
    private String vendorName;
    private String vendorType;
    private String vendorAddress;
    private String vendorPhone1;
    private String vendorPhone2;
    private List<WorkOrderTypeDTO> workOrderTypes;
    private List<VendorAreaDTO> areas;
    
    // Getters, setters, validation annotations
    @NotNull(message = "Vendor ID harus diisi")
    public Long getVendorId() { return vendorId; }
    
    @NotBlank(message = "Nama vendor harus diisi")
    public String getVendorName() { return vendorName; }
    
    @Pattern(regexp = "vendor|inhouse", message = "Vendor type tidak valid")
    public String getVendorType() { return vendorType; }
}

// Usage:
UpdateVendorRequest request = objectMapper.convertValue(param, UpdateVendorRequest.class);
```

4. Create proper error handling to catch more specific errors instead of just catching generic exception.
```
// BEFORE: Some values are hard-coded and generic errors
if (Long.valueOf(customId.get("userId").toString()) == -99L) {
    return new SimpleResponse(GeneralConstants.VALIDATION_CODE, 
        GeneralConstants.UNAUTHORIZED, "");
}

// AFTER: Named constants and specific exceptions
public class VendorConstants {
    public static final Long INVALID_USER_ID = -99L;
    public static final String VENDOR_TYPE_VENDOR = "vendor";
    public static final String VENDOR_TYPE_INHOUSE = "inhouse";
}

public class VendorValidationException extends Exception {
    public VendorValidationException(String message) {
        super(message);
    }
}

// Usage:
if (request.getUserId().equals(VendorConstants.INVALID_USER_ID)) {
    throw new VendorValidationException("User tidak memiliki akses");
}

```

5. Create a better logging instead of generic one to better pinpoint the problem especially in production environment.
```
// BEFORE: Generic logging
} catch (Exception e) {
    LOGGER.error(e.getMessage(), e);
    return new SimpleResponse(GeneralConstants.FAIL_CODE, e.getMessage(), "");
}

// AFTER: Structured logging
} catch (VendorValidationException e) {
    LOGGER.error("Vendor validation failed for vendorId {}: {}", 
        request.getVendorId(), e.getMessage());
    return new SimpleResponse(GeneralConstants.VALIDATION_CODE, e.getMessage(), "");
} catch (DataAccessException e) {
    LOGGER.error("Database error updating vendor {}: {}", 
        request.getVendorId(), e.getMessage(), e);
    return new SimpleResponse(GeneralConstants.FAIL_CODE, 
        "Terjadi kesalahan database", "");
} catch (Exception e) {
    LOGGER.error("Unexpected error updating vendor {}: {}", 
        request.getVendorId(), e.getMessage(), e);
    return new SimpleResponse(GeneralConstants.FAIL_CODE, 
        "Terjadi kesalahan sistem", "");
}
```

6. Some Database related code can be batched instead of hitting it one-by-one which could raise network traffic and load to the connection pool.
```
// BEFORE: Delete for specific vendor
List<VendorWOType> vendorWoTypeDelete = VendorWOType.find("vendor_id", vendor.vendorId).list();
for (VendorWOType dataDelete : vendorWoTypeDelete) {
    dataDelete.delete();
}

// Then later recreate all records for those specific vendor

// AFTER: Use java stream and update the related vendor
private void updateWorkOrderTypes(Vendor vendor, List<WorkOrderTypeDTO> newWorkOrderTypes) {
    // Get existing records
    List<VendorWOType> existing = VendorWOType.find("vendor_id", vendor.vendorId).list();
    Map<String, VendorWOType> existingMap = existing.stream()
        .collect(Collectors.toMap(VendorWOType::getAppointmentTypeName, Function.identity()));
    
    Set<String> newTypeNames = newWorkOrderTypes.stream()
        .map(WorkOrderTypeDTO::getAppointmentTypeName)
        .collect(Collectors.toSet());
    
    // Delete removed types
    existing.stream()
        .filter(wo -> !newTypeNames.contains(wo.appointmentTypeName))
        .forEach(VendorWOType::delete);
    
    // Add or update existing types
    for (WorkOrderTypeDTO newType : newWorkOrderTypes) {
        VendorWOType existing = existingMap.get(newType.getAppointmentTypeName());
        if (existing != null) {
            // Update existing
            existing.zoneIdCode = newType.getZoneIdCode();
            existing.persist();
        } else {
            // Create new
            VendorWOType newRecord = new VendorWOType();
            newRecord.appointmentTypeName = newType.getAppointmentTypeName();
            newRecord.zoneIdCode = newType.getZoneIdCode();
            newRecord.vendorId = vendor.vendorId;
            newRecord.persist();
        }
    }
}
```