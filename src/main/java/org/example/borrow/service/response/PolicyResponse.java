package org.example.borrow.service.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PolicyResponse {

    private String policyKey;
    private Integer policyValue;
}
