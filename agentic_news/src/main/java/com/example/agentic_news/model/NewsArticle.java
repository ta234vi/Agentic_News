package com.example.agentic_news.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "news")
public class NewsArticle {

    @Id
    private String id;

    private String title;

    private String description;

    private String url;

    private String category;

    private String summary;
}