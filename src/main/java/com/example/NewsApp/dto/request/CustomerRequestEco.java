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
public class CustomerRequestEco {
    private String name;
    private int age;
    private String email;
    private Gender gender;
    private String phonenumber;
}
