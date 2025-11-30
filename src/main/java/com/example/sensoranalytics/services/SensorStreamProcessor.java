package com.example.sensoranalytics.services;

import com.example.sensoranalytics.entities.SensorData;
import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.streams.KeyValue;
import org.apache.kafka.streams.kstream.Grouped;
import org.apache.kafka.streams.kstream.KStream;
import org.apache.kafka.streams.kstream.Materialized;
import org.apache.kafka.streams.kstream.TimeWindows;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.function.Function;

@Service
public class SensorStreamProcessor {

    @Bean
    public Function<KStream<String, SensorData>, KStream<String, Long>> sensorAnalytics() {
        return input -> input
                .map((k, v) -> new KeyValue<>(v.getType(), v)) // Key by Type
                .groupByKey(Grouped.with(Serdes.String(), null)) // Group by Key (Type)
                .windowedBy(TimeWindows.of(Duration.ofSeconds(5))) // 5 second window
                .count(Materialized.as("sensor-analytics-store")) // Count occurrences
                .toStream()
                .map((k, v) -> new KeyValue<>(k.key(), v)); // Flatten key
    }
}
