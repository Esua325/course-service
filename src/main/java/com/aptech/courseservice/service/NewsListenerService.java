package com.aptech.courseservice.service;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class NewsListenerService {

    @Value("${fastnews.service.url:http://localhost:8081}")
    private String newsUrl;

    @PostConstruct
    public void listenToNews() {
        System.out.println("🎧 Subscribing to FastNews stream at: " + newsUrl);

        WebClient client = WebClient.create(newsUrl);

        client.get()
              .uri("/api/news/stream")
              .retrieve()
              .bodyToFlux(String.class)
              .subscribe(
                  news  -> System.out.println("🚨 Received News: " + news),
                  error -> System.err.println("❌ Stream Error: " + error.getMessage())
              );
    }
}
