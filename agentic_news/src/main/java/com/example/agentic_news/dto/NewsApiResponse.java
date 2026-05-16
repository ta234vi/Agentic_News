package com.example.agentic_news.dto;

import lombok.Data;

import java.util.List;

@Data
public class NewsApiResponse {

    private List<Article> articles;

    @Data
    public static class Article {
        private String title;
        private String description;
        private String content;
        private String url;
    }
}