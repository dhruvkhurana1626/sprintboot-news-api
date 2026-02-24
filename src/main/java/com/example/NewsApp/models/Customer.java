package com.example.NewsApp.models;

import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Entity
@Table(name="customers")
public class Customer {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private int id;

    @Column(unique = true,nullable = false)
    private String username;

    @Column(unique = true,updatable = false)
    private String password;

    @Column
    private String roles;

    @Column
    private String name;

    @Column
    private int age;

}
