package com.example.NewsApp.controller;

import com.example.NewsApp.dto.request.CustomerRequest;
import com.example.NewsApp.dto.request.CustomerRequestEco;
import com.example.NewsApp.dto.response.CustomerResponse;
import com.example.NewsApp.dto.response.CustomerResponseEco;
import com.example.NewsApp.models.Customer;
import com.example.NewsApp.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/customer")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    public ResponseEntity addCustomer(@RequestBody CustomerRequest customerRequest){
        CustomerResponse response = customerService.addCustomer(customerRequest);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/ecomdatabase")
    public ResponseEntity addCustomerInEcom(@RequestBody CustomerRequestEco customerRequestEco){
        CustomerResponseEco customerResponseEco = customerService.addCustomerToEcom(customerRequestEco);
        return new ResponseEntity(customerResponseEco, HttpStatus.OK);
    }
}
