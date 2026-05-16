package com.example.agentic_news.controller;

import com.example.agentic_news.model.NewsArticle;
import com.example.agentic_news.repository.NewsRepository;
import com.example.agentic_news.service.NewsFetchService;
import com.example.agentic_news.service.NewsService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/news")
@RequiredArgsConstructor
@CrossOrigin("*")
public class NewsController {

    private final NewsService newsService;
    private final NewsFetchService newsFetchService;
    private final NewsRepository newsRepository;

    @GetMapping
    public List<NewsArticle> getAllNews() {
        return newsService.getAllNews();
    }

    @GetMapping("/fetch")
    public String fetchNews() {
        return newsFetchService.fetchNews();
    }

    @GetMapping("/{category}")
    public List<NewsArticle> getByCategory(
            @PathVariable String category) {

        return newsRepository.findByCategory(category);
    }

    @GetMapping("/summarize/{id}")
    public NewsArticle summarizeNews(
            @PathVariable String id) {

        return newsService.summarizeNews(id);
    }
}