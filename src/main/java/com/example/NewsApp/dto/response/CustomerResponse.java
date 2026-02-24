package com.example.NewsApp.dto.response;
import lombok.*;
import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder

public class CustomerResponse {
    private Integer id;
    private String name;
}

