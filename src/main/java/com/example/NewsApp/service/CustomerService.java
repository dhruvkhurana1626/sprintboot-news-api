package com.example.NewsApp.service;

import com.example.NewsApp.dao.CustomerDao;
import com.example.NewsApp.dto.request.CustomerRequest;
import com.example.NewsApp.dto.request.CustomerRequestEco;
import com.example.NewsApp.dto.response.CustomerResponse;
import com.example.NewsApp.dto.response.CustomerResponseEco;
import com.example.NewsApp.exception.ExternalServiceUnavailableException;
import com.example.NewsApp.models.Customer;
import com.example.NewsApp.transformers.CustomerTransformer;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final RestTemplate restTemplate;
    private final CustomerDao customerDao;
    private final PasswordEncoder passwordEncoder;

    private final String ECOMMERCE_BASE_URL = "http://localhost:8081/api/v1/";

    public CustomerResponse addCustomer(CustomerRequest customerRequest) {
        Customer customer = CustomerTransformer.customerRequestToCustomer(customerRequest);
        customer.setRoles("STUDENT");
        customer.setPassword(passwordEncoder.encode(customer.getPassword()));
        Customer savedCustomer = customerDao.save(customer);
        return CustomerTransformer.customerToCustomerResponse(savedCustomer);
    }

    public CustomerResponseEco addCustomerToEcom(CustomerRequestEco customerRequestEco) {
        String url = ECOMMERCE_BASE_URL+"/user";
        HttpEntity<CustomerRequestEco> httpEntity = new HttpEntity<>(customerRequestEco);
        try {
            ResponseEntity<CustomerResponseEco> response =
                    restTemplate.exchange(
                            url,
                            HttpMethod.POST,
                            httpEntity,
                            CustomerResponseEco.class
                    );
            return response.getBody();
        }
        catch (ResourceAccessException e){
            throw new ExternalServiceUnavailableException("E-commerce server is not running");
        }
    }
}
