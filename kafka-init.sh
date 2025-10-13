#!/bin/bash
# Wait for Kafka to be ready
sleep 10

# Create topics with appropriate replication factor
echo "Creating Kafka topics..."
docker exec kafka1 kafka-topics --create --topic test-topic --bootstrap-server localhost:9092 --replication-factor 1 --partitions 1
docker exec kafka1 kafka-topics --create --topic another-topic --bootstrap-server localhost:9092 --replication-factor 1 --partitions 1

echo "Topics created successfully!"