package com.example.demo.dto;

public class ArticleInfoDto {
    private Long id;
    private String title;
    private Integer readTime;

    public ArticleInfoDto(Long id, String title, Integer readTime) {
        this.id = id;
        this.title = title;
        this.readTime = readTime;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Integer getReadTime() { return readTime; }
    public void setReadTime(Integer readTime) { this.readTime = readTime; }
}
