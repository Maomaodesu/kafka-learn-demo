@echo off
echo 创建Kafka主题...

echo 创建test-topic主题...
kafka-topics.bat --create --topic test-topic --bootstrap-server localhost:9092 --partitions 1 --replication-factor 1

echo 创建another-topic主题...
kafka-topics.bat --create --topic another-topic --bootstrap-server localhost:9092 --partitions 1 --replication-factor 1

echo 主题创建完成！
pause