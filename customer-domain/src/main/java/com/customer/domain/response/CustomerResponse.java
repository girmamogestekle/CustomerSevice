package com.customer.domain.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@Builder
public class CustomerResponse {

    private String userName;
    private String firstName;
    private String lastName;
    private String email;

}
