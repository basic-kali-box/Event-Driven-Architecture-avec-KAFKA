package com.example.sensoranalytics.controllers;

import com.example.sensoranalytics.entities.SensorData;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.UUID;

@RestController
public class SensorController {

    private final StreamBridge streamBridge;

    public SensorController(StreamBridge streamBridge) {
        this.streamBridge = streamBridge;
    }

    @PostMapping("/publish")
    public SensorData publish(@RequestBody SensorData sensorData) {
        sensorData.setId(UUID.randomUUID().toString());
        sensorData.setTimestamp(System.currentTimeMillis());
        streamBridge.send("sensor-topic", sensorData);
        return sensorData;
    }
}
