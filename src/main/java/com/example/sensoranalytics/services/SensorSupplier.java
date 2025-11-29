package com.example.sensoranalytics.services;

import com.example.sensoranalytics.entities.SensorData;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

import java.util.Random;
import java.util.UUID;
import java.util.function.Supplier;

@Service
public class SensorSupplier {

    @Bean
    public Supplier<SensorData> sensorSupplierBean() {
        return () -> {
            SensorData data = new SensorData();
            data.setId(UUID.randomUUID().toString());
            data.setTimestamp(System.currentTimeMillis());
            data.setSensorId("sensor-" + new Random().nextInt(10));
            data.setValue(Math.random() * 100);
            data.setType(Math.random() > 0.5 ? "TEMP" : "HUMIDITY");
            return data;
        };
    }
}
