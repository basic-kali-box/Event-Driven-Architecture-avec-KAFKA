#!/bin/bash

# Kafka Version
KAFKA_VERSION="3.6.1"
SCALA_VERSION="2.13"
KAFKA_DIR="kafka_${SCALA_VERSION}-${KAFKA_VERSION}"
KAFKA_TGZ="${KAFKA_DIR}.tgz"
DOWNLOAD_URL="https://downloads.apache.org/kafka/${KAFKA_VERSION}/${KAFKA_TGZ}"

if [ ! -d "$KAFKA_DIR" ]; then
    echo "Downloading Kafka ${KAFKA_VERSION}..."
    wget "$DOWNLOAD_URL"
    echo "Extracting Kafka..."
    tar -xzf "$KAFKA_TGZ"
    rm "$KAFKA_TGZ"
    echo "Kafka setup complete."
else
    echo "Kafka already installed in $KAFKA_DIR"
fi
