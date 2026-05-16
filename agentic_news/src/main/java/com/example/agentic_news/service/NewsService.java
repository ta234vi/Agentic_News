package com.example.agentic_news.service;

import com.example.agentic_news.model.NewsArticle;
import com.example.agentic_news.repository.NewsRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class NewsService {

    @Autowired
    private NewsRepository repository;

    /* GET ALL NEWS */

    public List<NewsArticle> getAllNews() {

        return repository.findAll();
    }

    /* GET NEWS BY CATEGORY */

    public List<NewsArticle> getNewsByCategory(
            String category
    ) {

        return repository.findByCategory(category);
    }

    /* AI SUMMARY */

    public NewsArticle summarizeNews(String id) {

        NewsArticle article =
                repository.findById(id)
                          .orElseThrow();

        RestTemplate restTemplate =
                new RestTemplate();

        String pythonApi =
                "http://127.0.0.1:8001/summarize";

        Map<String, String> request =
                new HashMap<>();

        request.put(
                "text",
                article.getDescription()
        );

        Map response =
                restTemplate.postForObject(
                        pythonApi,
                        request,
                        Map.class
                );

        String summary =
                (String) response.get("summary");

        article.setSummary(summary);

        repository.save(article);

        return article;
    }
}