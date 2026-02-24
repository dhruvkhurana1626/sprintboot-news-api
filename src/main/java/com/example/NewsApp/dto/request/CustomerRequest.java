package com.example.NewsApp.dto.request;

import com.example.NewsApp.enums.Gender;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class CustomerRequest {
    private String username;
    private String password;
    private String name;
    private int age;
}

