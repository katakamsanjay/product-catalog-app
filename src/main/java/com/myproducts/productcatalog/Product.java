package com.myproducts.productcatalog;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity // 1. Tells Spring this class is a database table blueprint
public class Product {

    @Id // 2. Marks this field as the primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 3. Tells the database to automatically generate this ID
    private Long id;

    private String productName;
    private String brand;
    private String description;
    private String category;
    private double price;

    // 4. Getters and Setters (needed for the framework to access the fields)
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}