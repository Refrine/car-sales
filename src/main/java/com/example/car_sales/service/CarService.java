package com.example.car_sales.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.car_sales.models.Car;
import com.example.car_sales.models.User;
import com.example.car_sales.repository.CarRepository;

import lombok.Data;

@Data
@Service
public class CarService {
    
    private final CarRepository carRepository;

    public List<Car> getAllCars(){
        return carRepository.findAll();
    }

    public Car saveCar(Car car, User seller){
        car.setSeller(seller);
        return carRepository.save(car);
    }


}
