package com.customer.application.exception;

public class CustomerException extends RuntimeException{

    private CustomerException(String message) {
        super(message);
    }

    public static CustomerException customerNotFoundExceptionByUserName(String userName) {
        return new CustomerException(
                "Customer with user name '" + userName + "' was not found");
    }

    public static CustomerException customerNotFoundExceptionById(Long id) {
        return new CustomerException(
                "Customer with id '" + id + "' was not found");
    }

    public static CustomerException customerNotFoundExceptionByEmail(String email) {
        return new CustomerException(
                "Customer with email '" + email + "' was not found");
    }

    public static CustomerException customerNotFoundExceptionByStatus(String status) {
        return new CustomerException(
                "Customers with status '" + status + "' was not found");
    }

}
