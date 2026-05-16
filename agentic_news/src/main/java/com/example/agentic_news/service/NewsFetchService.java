package com.example.agentic_news.service;

import com.example.agentic_news.model.NewsArticle;
import com.example.agentic_news.repository.NewsRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class NewsFetchService {

    @Autowired
    private NewsRepository repository;

    @Value("${news.api.key}")
    private String apiKey;

    public String fetchNews() {

        String[] categories = {
                "technology",
                "sports",
                "business",
                "health"
        };

        RestTemplate restTemplate = new RestTemplate();

        for (String category : categories) {

            String url =
                    "https://newsapi.org/v2/top-headlines?country=us&category="
                            + category
                            + "&apiKey="
                            + apiKey;

            Map response =
                    restTemplate.getForObject(url, Map.class);

            List<Map<String, Object>> articles =
                    (List<Map<String, Object>>) response.get("articles");

            for (Map<String, Object> article : articles) {

                NewsArticle news = new NewsArticle();

                news.setTitle(
                        (String) article.get("title")
                );

                news.setDescription(
                        (String) article.get("description")
                );

                news.setUrl(
                        (String) article.get("url")
                );

                news.setCategory(category);

                String description =
                        (String) article.get("description");

                // summary generation
                if (description != null
                        && description.length() > 120) {

                    news.setSummary(
                            description.substring(0, 120) + "..."
                    );

                } else {

                    news.setSummary(description);
                }

                // duplicate prevention
                if (repository
                        .findByTitle(news.getTitle())
                        .isEmpty()) {

                    repository.save(news);

                    System.out.println(
                            "Saved: "
                                    + news.getTitle()
                    );

                } else {

                    System.out.println(
                            "Duplicate skipped"
                    );
                }
            }
        }

        return "News fetched successfully";
    }
}