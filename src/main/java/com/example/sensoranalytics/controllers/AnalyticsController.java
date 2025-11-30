package com.example.sensoranalytics.controllers;

import org.apache.kafka.streams.kstream.KStream;
import org.springframework.context.annotation.Bean;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

@RestController
public class AnalyticsController {

    private final Map<String, Long> analyticsData = new HashMap<>();

    @Bean
    public Consumer<KStream<String, Long>> analyticsConsumer() {
        return input -> input.foreach((key, value) -> {
            System.out.println("Analytics Update: " + key + " = " + value);
            analyticsData.put(key, value);
        });
    }

    @GetMapping(value = "/analytics", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<Map<String, Long>> getAnalytics() {
        return Flux.interval(Duration.ofSeconds(1))
                .map(sequence -> analyticsData);
    }
}
