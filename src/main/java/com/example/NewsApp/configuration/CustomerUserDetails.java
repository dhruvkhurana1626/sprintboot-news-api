package com.example.NewsApp.configuration;

import com.example.NewsApp.models.Customer;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class CustomerUserDetails implements UserDetails {

    String username;
    String password;

    List<GrantedAuthority> grantedAuthorities;

    public CustomerUserDetails(Customer customer){
        this.username = customer.getUsername();
        this.password = customer.getPassword();

        String[] roles = customer.getRoles().split(",");
        List<GrantedAuthority> grantedAuthorityList = new ArrayList<>();

        for(String role:roles){
            SimpleGrantedAuthority simpleGrantedAuthority = new SimpleGrantedAuthority("ROLE_"+role);
            grantedAuthorityList.add(simpleGrantedAuthority);
        }

        this.grantedAuthorities = grantedAuthorityList;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return grantedAuthorities;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return username;
    }
}
