package com.example.car_sales.models;

import java.math.BigDecimal;
import java.time.Year;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "cars")
public class Car {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long  id;

    private String name;

    private String brand;

    private Year productionYear;

    private String description;

    private BigDecimal price;

    @ManyToOne
    @JoinColumn(name = "seller_id")
    private User seller;

    private boolean sold = false;

}
