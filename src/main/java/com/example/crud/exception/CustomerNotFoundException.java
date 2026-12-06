package com.example.crud.exception;

/** Thrown when a customer with the given ID does not exist -> turned into 404 Not Found. */
public class CustomerNotFoundException extends RuntimeException {

    public CustomerNotFoundException(Long id) {
        super("Customer with id " + id + " not found");
    }
}
