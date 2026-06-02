package com.example.demo.dto;

import jakarta.validation.constraints.*;

public class ProductRequestDto {
    @NotEmpty(message = "Название не должно быть пустым!")
    @Size(min = 3, message = "Название должно содержать не менее 3 символов!")
    private String name;

    @NotNull(message = "Цена не должна быть пустой!")
    @DecimalMin(value = "1.00", message = "Цена может быть меньше нуля!")
    private Double price;

    @NotEmpty(message = "Описание не должно быть пустым!")
    @Size(min = 20, message = "Описание должно содержать минимум 20 символов!")
    private String description;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
