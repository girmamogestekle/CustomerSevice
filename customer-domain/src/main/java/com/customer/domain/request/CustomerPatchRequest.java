package com.customer.domain.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomerPatchRequest {

    private String userName;
    private String firstName;
    private String lastName;
    @Email
    private String email;

}
