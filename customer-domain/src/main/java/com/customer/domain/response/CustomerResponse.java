package com.customer.domain.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class CustomerResponse {

    private String userName;
    private String firstName;
    private String lastName;
    private String email;

}