package com.myrepublic.backend.trial.testcase6.client;


import com.myrepublic.backend.trial.testcase6.response.UserDetailsResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "userClient", url = "https://jsonplaceholder.typicode.com")
public interface ExternalApiClient {
    @GetMapping("/users/2")
    UserDetailsResponse getUserById();
}
