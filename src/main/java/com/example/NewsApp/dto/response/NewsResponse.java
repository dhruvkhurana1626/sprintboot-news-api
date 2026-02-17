package com.example.NewsApp.dto.response;

import com.example.NewsApp.models.Article;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter

public class NewsResponse {
    int totalResults;
    List<Article> articles;
}
