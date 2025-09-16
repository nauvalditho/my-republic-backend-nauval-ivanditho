package com.myrepublic.backend.trial.testcase6.controller;

import com.myrepublic.backend.trial.testcase6.dto.UserDto;
import com.myrepublic.backend.trial.testcase6.service.TestCase6;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final TestCase6 testCase6;

    @GetMapping("/api/user/contact")
    public UserDto getUserContact() {
        return testCase6.getUserContact();
    }
}