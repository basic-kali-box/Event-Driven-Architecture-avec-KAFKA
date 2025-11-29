# Manual Kafka Setup and Testing

## 1. Install Kafka
Run the installation script to download and extract Kafka:
```bash
chmod +x scripts/install-kafka.sh
./scripts/install-kafka.sh
```

## 2. Start Zookeeper
Open a terminal and run:
```bash
cd kafka_2.13-3.6.1
bin/zookeeper-server-start.sh config/zookeeper.properties
```

## 3. Start Kafka Broker
Open a NEW terminal and run:
```bash
cd kafka_2.13-3.6.1
bin/kafka-server-start.sh config/server.properties
```

## 4. Test with Console Tools

### Create a Topic
```bash
cd kafka_2.13-3.6.1
bin/kafka-topics.sh --create --topic test-topic --bootstrap-server localhost:9092 --partitions 1 --replication-factor 1
```

### Start Producer
```bash
bin/kafka-console-producer.sh --topic test-topic --bootstrap-server localhost:9092
```
Type some messages and press Enter.

### Start Consumer
Open a NEW terminal and run:
```bash
bin/kafka-console-consumer.sh --topic test-topic --from-beginning --bootstrap-server localhost:9092
```
You should see the messages you typed in the producer.
