package com.example.car_sales.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.car_sales.models.User;
import java.util.List;


public interface UserRepository extends JpaRepository<User, Long> {
    
    User findByUsername(String username);
    User findByEmail(String email);   

}
