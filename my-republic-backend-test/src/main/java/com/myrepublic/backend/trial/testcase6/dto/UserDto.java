package com.myrepublic.backend.trial.testcase6.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserDto {
    private String name;
    private String website;
    private String email;
    private String phone;
}

