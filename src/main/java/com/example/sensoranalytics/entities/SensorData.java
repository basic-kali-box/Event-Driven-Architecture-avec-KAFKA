package com.example.sensoranalytics.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data @AllArgsConstructor @NoArgsConstructor @ToString
public class SensorData {
    private String id;
    private String sensorId;
    private long timestamp;
    private double value;
    private String type; // e.g., "TEMP", "HUMIDITY", "PRESSURE"
}
