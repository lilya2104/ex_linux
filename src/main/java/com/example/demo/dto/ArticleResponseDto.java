package com.example.demo.dto;

import com.example.demo.model.enums.PlantFamily;

public class ArticleResponseDto {
    private Long id;
    private String title;
    private Integer readTime;
    private String description;
    private PlantFamily plantFamily;
    private ProductInfoDto product;

    public ArticleResponseDto(Long id, String title, Integer readTime, String description, PlantFamily plantFamily, ProductInfoDto product) {
        this.id = id;
        this.title = title;
        this.readTime = readTime;
        this.description = description;
        this.plantFamily = plantFamily;
        this.product = product;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Integer getReadTime() { return readTime; }
    public void setReadTime(Integer readTime) { this.readTime = readTime; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public PlantFamily getPlantFamily() { return plantFamily; }
    public void setPlantFamily(PlantFamily plantFamily) { this.plantFamily = plantFamily; }

    public ProductInfoDto getProduct() { return product; }
    public void setProduct(ProductInfoDto product) { this.product = product; }
}
