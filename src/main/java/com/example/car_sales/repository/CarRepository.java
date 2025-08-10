package com.example.car_sales.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.car_sales.models.Car;
import java.util.List;


public interface CarRepository extends JpaRepository<Car, Long> {
    
    

}
