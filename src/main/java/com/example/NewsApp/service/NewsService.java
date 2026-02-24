package com.example.NewsApp.service;

import com.example.NewsApp.dto.response.NewsResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class NewsService {

    @Autowired
    private final RestTemplate restTemplate;

    private final String BASE_URL = "https://newsapi.org/v2/";
    private final String KEY = "da39d5ec3ade4913b76be7b08ebb41e6";


    public ResponseEntity<NewsResponse> getNewsByCategory(String countyCode) {
        String url = BASE_URL + "top-headlines?country=" + countyCode + "&apiKey=" + KEY;
        ResponseEntity<NewsResponse> response = restTemplate.getForEntity(url, NewsResponse.class);
        return response;
    }

}
