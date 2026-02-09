package com.stschool.ecommerce.controller;

import com.stschool.ecommerce.model.Customer;

public class CustomerController {
    public void handleCustomerSignup(Customer customer) {
        System.out.println("handling signup for: " + customer.getFirstName() + " " + customer.getLastName());

    }
}
