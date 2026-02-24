package com.example.NewsApp.dto.response;

import lombok.*;

import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder

public class CustomerResponseEco {
    private String name;
    private String email;
    private String phonenumber;
    private Date date;
}
