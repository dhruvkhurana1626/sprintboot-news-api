package com.example.NewsApp.controller;

import com.example.NewsApp.dto.request.CustomerRequest;
import com.example.NewsApp.dto.response.CustomerResponse;
import com.example.NewsApp.dto.response.NewsResponse;
import com.example.NewsApp.service.NewsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/news")
@RequiredArgsConstructor
public class NewsController {

    private final NewsService newsService;

    @GetMapping("/home")
    public String getHomepage(){
        return "welcome to home";
    }

    @GetMapping("/admin")
    public String getAdminPage(){
        return "welcome to Admin page";
    }

    @GetMapping("/student")
    public String getStudentPage(){
        return "welcome to Student";
    }

    @GetMapping("/top-headline")
    public ResponseEntity<NewsResponse> getNewsByCategory(@RequestParam (value = "country" , required = false , defaultValue = "in") String countyCode){
        ResponseEntity<NewsResponse> response = newsService.getNewsByCategory(countyCode);
        return new ResponseEntity(response, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity addCustomer(@RequestBody CustomerRequest customerRequest){
        CustomerResponse response = newsService.addCustomer(customerRequest);
        return new ResponseEntity(response,HttpStatus.OK);
    }
}
