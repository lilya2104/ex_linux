package com.example.demo.dto;

import com.example.demo.model.enums.PlantFamily;
import jakarta.validation.constraints.*;

public class ArticleRequestDto {
    @NotEmpty(message = "Заголовок статьи не должен быть пустым!")
    @Size(min = 5, message = "Заголовок статьи должен быть не менее 5 символов!")
    private String title;

    @NotNull(message = "Время чтения не должно быть пустым!")
    @Min(value = 1, message = "Время чтения должно быть не менее 1 минуты!")
    @Max(value = 120, message = "Время чтения должно быть не более 120 минут!")
    private Integer readTime;

    @NotEmpty(message = "Описание не должно быть пустым!")
    @Size(min = 10, message = "Описание должно содержать минимум 10 символов!")
    private String description;

    @NotNull(message = "Выберите семейство растения!")
    private PlantFamily plantFamily;

    @NotEmpty(message = "Название продукта не должно быть пустым.")
    private String productName;

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Integer getReadTime() { return readTime; }
    public void setReadTime(Integer readTime) { this.readTime = readTime; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public PlantFamily getPlantFamily() { return plantFamily; }
    public void setPlantFamily(PlantFamily plantFamily) { this.plantFamily = plantFamily; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }
}
