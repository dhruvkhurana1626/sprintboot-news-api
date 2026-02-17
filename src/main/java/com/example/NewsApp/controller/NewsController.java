package com.example.NewsApp.controller;

import com.example.NewsApp.dto.NewsResponse;
import com.example.NewsApp.service.NewsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/news")
@RequiredArgsConstructor
public class NewsController {

    private final NewsService newsService;

    @GetMapping("/top-headline")
    public ResponseEntity<NewsResponse> getNewsByCategory(@RequestParam (value = "country" , required = false , defaultValue = "in") String countyCode){
        ResponseEntity<NewsResponse> response = newsService.getNewsByCategory(countyCode);
        return new ResponseEntity(response, HttpStatus.OK);
    }
}
