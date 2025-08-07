package org.example.borrow.service.client;

import org.example.borrow.service.response.PolicyResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Component
@FeignClient(name = "policy-service")
public interface PolicyClient {

    @GetMapping(value = "policy/{key}")
    PolicyResponse findPolicyByKey(@PathVariable("key") String key);
}
