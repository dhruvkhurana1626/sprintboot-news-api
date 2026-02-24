package com.example.NewsApp.dao;

import com.example.NewsApp.models.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerDao extends JpaRepository<Customer,Integer> {
    Customer findByUsername(String username);
}
