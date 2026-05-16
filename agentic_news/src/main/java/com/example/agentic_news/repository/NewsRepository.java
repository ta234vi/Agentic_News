package com.example.agentic_news.repository;

import com.example.agentic_news.model.NewsArticle;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface NewsRepository
        extends MongoRepository<NewsArticle, String> {

    List<NewsArticle> findByCategory(String category);

    Optional<NewsArticle> findByTitle(String title);
}