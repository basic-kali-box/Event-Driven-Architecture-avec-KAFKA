# Sensor Analytics - Real-time Data Processing

This project demonstrates an Event-Driven Architecture using Apache Kafka and Spring Cloud Streams. It simulates a real-time sensor network where data is produced, consumed, processed, and visualized.

## Architecture

The application consists of several microservice-like components running within a single Spring Boot application:

1.  **Sensor Producer (REST)**: `SensorController` allows manual publishing of sensor data via HTTP POST to `sensor-topic`.
2.  **Sensor Supplier**: `SensorSupplier` automatically generates random sensor data (Temperature/Humidity) every second to `sensor-topic`.
3.  **Sensor Consumer**: `SensorConsumer` listens to `sensor-topic` and logs incoming data.
4.  **Stream Processor**: `SensorStreamProcessor` aggregates data from `sensor-topic` using Kafka Streams (windowed count per type) and outputs to `sensor-analytics-topic`.
5.  **Web Analytics**: `AnalyticsController` consumes `sensor-analytics-topic` and exposes real-time updates via Server-Sent Events (SSE) to a web dashboard (`index.html`).

## Prerequisites

- Java 17
- Docker & Docker Compose

## Getting Started

### 1. Start Infrastructure (Kafka & Zookeeper)

Using Docker Compose:
```bash
docker-compose up -d
```

Or manually (see [MANUAL_SETUP.md](MANUAL_SETUP.md)).

### 2. Run the Application

```bash
./mvnw spring-boot:run
```

### 3. Usage

- **Dashboard**: Open [http://localhost:8080](http://localhost:8080) to see real-time analytics.
- **Manual Publish**:
  ```bash
  curl -X POST http://localhost:8080/publish \
       -H "Content-Type: application/json" \
       -d '{"sensorId": "manual-1", "value": 25.5, "type": "TEMP"}'
  ```

## Project Structure

- `src/main/java/com/example/sensoranalytics`: Source code.
- `scripts/`: Helper scripts for manual Kafka setup.
- `docker-compose.yml`: Docker configuration.
