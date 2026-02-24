package com.example.NewsApp.transformers;

import com.example.NewsApp.dto.request.CustomerRequest;
import com.example.NewsApp.dto.response.CustomerResponse;
import com.example.NewsApp.models.Customer;

public class CustomerTransformer {

    public static Customer customerRequestToCustomer(CustomerRequest customerRequest){
        Customer customer = Customer.builder()
                .username(customerRequest.getUsername())
                .password(customerRequest.getPassword())
                .name(customerRequest.getName())
                .age(customerRequest.getAge())
                .build();

        return customer;
    }

    public static CustomerResponse customerToCustomerResponse(Customer customer){
        CustomerResponse customerResponse = CustomerResponse.builder()
                .id(customer.getId())
                .name(customer.getName())
                .build();

        return customerResponse;
    }
}
