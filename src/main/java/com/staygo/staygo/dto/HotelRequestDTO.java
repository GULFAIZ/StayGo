package com.staygo.staygo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Min;

public class HotelRequestDTO {

    @NotBlank
    private String name;

    @NotBlank
    private String location;

    @Min(1)
    private double price;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}