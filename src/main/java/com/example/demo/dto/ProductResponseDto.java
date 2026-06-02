package com.example.demo.dto;

public class ProductResponseDto {
    private Long id;
    private String name;
    private Double price;
    private String description;
    private ArticleInfoDto article;

    public ProductResponseDto(Long id, String name, Double price, String description, ArticleInfoDto article) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.description = description;
        this.article = article;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public ArticleInfoDto getArticle() { return article; }
    public void setArticle(ArticleInfoDto article) { this.article = article; }
}
