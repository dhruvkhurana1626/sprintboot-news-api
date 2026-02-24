package com.example.NewsApp.configuration;

import com.example.NewsApp.dao.CustomerDao;
import com.example.NewsApp.models.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Component
public class CustomUserDetailsManager implements UserDetailsService {

    @Autowired
    CustomerDao customerDao;

    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Customer customer = customerDao.findByUsername(username);
        if(customer==null) throw new UsernameNotFoundException("No user exists with same username");
        return new CustomerUserDetails(customer);
    }
}
