package com.myrepublic.backend.trial.testcase6.service;

import com.myrepublic.backend.trial.testcase6.client.ExternalApiClient;
import com.myrepublic.backend.trial.testcase6.dto.UserDto;
import com.myrepublic.backend.trial.testcase6.response.UserDetailsResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TestCase6 {

    private final ExternalApiClient externalApiClient;

    public UserDto getUserContact() {
        UserDetailsResponse response = externalApiClient.getUserById();
        return new UserDto(
                response.getName(),
                response.getWebsite(),
                response.getEmail(),
                response.getPhone()
        );
    }
}
