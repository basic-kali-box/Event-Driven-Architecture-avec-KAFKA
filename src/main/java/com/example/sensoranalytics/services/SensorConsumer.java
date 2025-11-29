package com.example.sensoranalytics.services;

import com.example.sensoranalytics.entities.SensorData;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

import java.util.function.Consumer;

@Service
public class SensorConsumer {

    @Bean
    public Consumer<SensorData> sensorConsumerBean() {
        return input -> {
            System.out.println("*********************************");
            System.out.println("Received Sensor Data:");
            System.out.println(input.toString());
            System.out.println("*********************************");
        };
    }
}
