package com.employee.exception;

public class AddressNotFound extends RuntimeException {

    public AddressNotFound(String message) {
        super(message);
    }
}
