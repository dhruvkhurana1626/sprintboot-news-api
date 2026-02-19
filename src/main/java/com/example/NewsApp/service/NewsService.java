package com.example.NewsApp.service;

import com.example.NewsApp.dto.request.CustomerRequest;
import com.example.NewsApp.dto.response.CustomerResponse;
import com.example.NewsApp.dto.response.NewsResponse;
import com.example.NewsApp.exception.ExternalServiceUnavailableException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class NewsService {

    @Autowired
    private final RestTemplate restTemplate;

    private final String BASE_URL = "https://newsapi.org/v2/";
    private final String KEY = "da39d5ec3ade4913b76be7b08ebb41e6";

    private final String ECOMMERCE_BASE_URL = "http://localhost:8081/api/v1/";


    public ResponseEntity<NewsResponse> getNewsByCategory(String countyCode) {
        String url = BASE_URL + "top-headlines?country=" + countyCode + "&apiKey=" + KEY;
        ResponseEntity<NewsResponse> response = restTemplate.getForEntity(url, NewsResponse.class);
        return response;
    }

    public CustomerResponse addCustomer(CustomerRequest customerRequest) {
        String url = ECOMMERCE_BASE_URL+"/user";
        HttpEntity<CustomerRequest> httpEntity = new HttpEntity<>(customerRequest);
        try {
            ResponseEntity<CustomerResponse> response =
                    restTemplate.exchange(
                            url,
                            HttpMethod.POST,
                            httpEntity,
                            CustomerResponse.class
                    );
            return response.getBody();
        }
        catch (ResourceAccessException e){
            throw new ExternalServiceUnavailableException("E-commerce server is not running");
        }
    }
}
