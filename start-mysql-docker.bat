@echo off
echo 启动MySQL 8 Docker容器...
docker run --name mysql8 -p 3306:3306 -e MYSQL_ROOT_PASSWORD=root -d mysql:8.0

echo 等待MySQL启动...
timeout /t 30 /nobreak >nul

echo 创建kafka_demo数据库...
docker exec mysql8 mysql -uroot -proot -e "CREATE DATABASE IF NOT EXISTS kafka_demo;"

echo 执行数据库初始化脚本...
docker cp src/main/resources/schema.sql mysql8:/tmp/schema.sql
docker exec mysql8 mysql -uroot -proot -e "USE kafka_demo; source /tmp/schema.sql;"

echo 验证数据库...
docker exec mysql8 mysql -uroot -proot -e "SHOW DATABASES;"

echo MySQL环境准备完成！
echo 现在可以启动Spring Boot应用程序了。
pause