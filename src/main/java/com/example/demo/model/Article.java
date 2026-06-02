package com.example.demo.model;

import com.example.demo.model.enums.PlantFamily;

public class Article {
    private Long id;
    private String title;
    private Integer readTime;
    private String description;
    private PlantFamily plantFamily;
    private Product product;

    public Article() {}

    public Article(Long id, String title, Integer readTime, String description, PlantFamily plantFamily, Product product) {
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

    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }
}

