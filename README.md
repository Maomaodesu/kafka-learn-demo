# Kafka Demo Project

这是一个基于Spring Boot、MyBatis Plus和Kafka的示例项目，用于演示如何在Spring Boot应用中集成Kafka消息队列。

## 快速开始

1. **启动Docker环境**:
   ```bash
   docker-compose up -d
   ```

2. **创建Kafka主题**:
   ```bash
   # Linux/macOS
   ./create-kafka-topics.sh
   
   # Windows
   create-kafka-topics.bat
   ```

3. **启动应用程序**:
   ```bash
   mvn spring-boot:run
   ```

4. **测试功能**:
   ```bash
   # 发送消息
   curl -X POST "http://localhost:8080/api/kafka/send?topic=test-topic&message=HelloWorld"
   
   # 查看消息
   curl -X GET "http://localhost:8080/api/kafka/messages"
   ```

## 项目结构

```
kafka-demo/
├── src/
│   ├── main/
│   │   ├── java/com/example/kafkademo/
│   │   │   ├── KafkaDemoApplication.java       # 主应用入口
│   │   │   ├── config/                         # 配置类
│   │   │   │   ├── KafkaConfig.java            # Kafka配置
│   │   │   │   └── MybatisPlusConfig.java      # MyBatis Plus配置
│   │   │   ├── controller/                     # 控制器层
│   │   │   │   └── KafkaController.java        # REST API控制器
│   │   │   ├── entity/                         # 实体类
│   │   │   │   └── Message.java                # 消息实体
│   │   │   ├── mapper/                         # Mapper接口
│   │   │   │   └── MessageMapper.java          # 消息Mapper
│   │   │   └── service/                        # 服务层
│   │   │       ├── KafkaProducerService.java   # Kafka生产者服务
│   │   │       └── KafkaConsumerService.java   # Kafka消费者服务
│   │   └── resources/
│   │       ├── application.properties          # 应用配置
│   │       └── schema.sql                      # 数据库初始化脚本
│   └── test/                                   # 测试代码
└── pom.xml                                     # Maven配置文件
```

## 技术栈

- Java 17
- Spring Boot 2.7.0
- MyBatis Plus 3.5.2
- Apache Kafka
- MySQL 8
- Maven 3.9.9

## 注意事项

- 项目使用MyBatis Plus作为ORM框架，已移除与之冲突的Spring Data JPA依赖
- MySQL 8需要特定的连接参数以确保兼容性

## 配置要求

1. **Kafka服务器**: 确保Kafka服务正在运行，默认地址为 `localhost:9092`
   - 需要创建主题: `test-topic`
   - 可以使用以下命令创建主题:
     ```bash
     kafka-topics.sh --create --topic test-topic --bootstrap-server localhost:9092 --partitions 1 --replication-factor 1
     ```
2. **MySQL数据库**: 确保MySQL服务正在运行，默认配置为:
   - Host: localhost
   - Port: 3306
   - Database: kafka_demo
   - Username: root
   - Password: root

### 数据库连接池配置

项目使用HikariCP作为数据库连接池，配置如下：
- 最大连接数: 20
- 最小空闲连接数: 5
- 连接超时: 20秒
- 空闲超时: 5分钟
- 最大生命周期: 20分钟

### Docker环境配置

如果您在Docker中运行MySQL，可以使用我们提供的脚本快速设置环境：

### Kafka主题配置

在运行应用程序之前，请确保创建所需的Kafka主题。应用程序会监听两个主题：
- `test-topic`
- `another-topic`

**使用脚本自动创建（推荐）**

**Windows系统:**
```cmd
create-kafka-topics.bat
```

**Linux/macOS系统:**
```bash
chmod +x create-kafka-topics.sh
./create-kafka-topics.sh
```

**手动创建主题:**
```bash
# 创建test-topic主题
kafka-topics.sh --create --topic test-topic --bootstrap-server localhost:9092 --partitions 1 --replication-factor 1

# 创建another-topic主题
kafka-topics.sh --create --topic another-topic --bootstrap-server localhost:9092 --partitions 1 --replication-factor 1
```

**验证主题创建:**
```bash
# 列出所有主题
kafka-topics.sh --list --bootstrap-server localhost:9092
```

#### 使用脚本自动配置（推荐）

**Windows系统:**
```cmd
start-mysql-docker.bat
```

**Linux/macOS系统:**
```bash
chmod +x start-mysql-docker.sh
./start-mysql-docker.sh
```

#### 手动配置

如果您想手动配置，可以按照以下步骤操作：

1. Docker容器端口正确映射:
   ```bash
   docker run --name mysql8 -p 3306:3306 -e MYSQL_ROOT_PASSWORD=root -d mysql:8.0
   ```

2. 创建数据库:
   ```bash
   # 进入MySQL容器
   docker exec -it mysql8 mysql -uroot -proot
   
   # 创建数据库
   CREATE DATABASE kafka_demo;
   exit;
   ```

3. 或者直接执行SQL脚本:
   ```bash
   # 将schema.sql文件复制到容器中
   docker cp src/main/resources/schema.sql mysql8:/tmp/schema.sql
   
   # 在容器中执行脚本
   docker exec mysql8 mysql -uroot -proot -e "source /tmp/schema.sql"
   ```

4. 验证数据库连接:
   ```bash
   # 测试数据库连接
   docker exec mysql8 mysql -uroot -proot -e "SHOW DATABASES;"
   ```

## 数据库初始化

执行 `src/main/resources/schema.sql` 脚本创建数据库和表:

```sql
CREATE DATABASE IF NOT EXISTS kafka_demo;

USE kafka_demo;

CREATE TABLE IF NOT EXISTS message (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    content VARCHAR(255) NOT NULL,
    topic VARCHAR(100) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

## 配置文件说明

在 `src/main/resources/application.properties` 中配置:

```properties
# Server configuration
server.port=8080

# MySQL configuration
spring.datasource.url=jdbc:mysql://localhost:3306/kafka_demo?useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Shanghai
spring.datasource.username=root
spring.datasource.password=root
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# MyBatis Plus configuration
mybatis-plus.configuration.map-underscore-to-camel-case=true
mybatis-plus.global-config.db-config.id-type=auto

# Kafka configuration
spring.kafka.bootstrap-servers=localhost:9092
spring.kafka.consumer.group-id=kafka-demo-group
spring.kafka.consumer.auto-offset-reset=earliest
spring.kafka.consumer.key-deserializer=org.apache.kafka.common.serialization.StringDeserializer
spring.kafka.consumer.value-deserializer=org.apache.kafka.common.serialization.StringDeserializer
spring.kafka.producer.key-serializer=org.apache.kafka.common.serialization.StringSerializer
spring.kafka.producer.value-serializer=org.apache.kafka.common.serialization.StringSerializer
```

## 项目功能接口

### Kafka消息发送接口

**URL**: `POST /api/kafka/send`

**参数**:
- `topic` (必需): Kafka主题名称
- `message` (必需): 要发送的消息内容

**示例**:
```bash
curl -X POST "http://localhost:8080/api/kafka/send?topic=test-topic&message=HelloWorld"
```

**响应**:
```
Message sent to topic: test-topic
```

### 消息查询接口

#### 1. 获取所有消息

**URL**: `GET /api/kafka/messages`

**示例**:
```bash
curl -X GET "http://localhost:8080/api/kafka/messages"
```

**响应**:
```json
[
  {
    "id": 1,
    "content": "HelloWorld",
    "topic": "test-topic",
    "createdAt": "2023-01-01T12:00:00"
  }
]
```

#### 2. 根据主题获取消息

**URL**: `GET /api/kafka/messages/topic/{topic}`

**示例**:
```bash
curl -X GET "http://localhost:8080/api/kafka/messages/topic/test-topic"
```

#### 3. 分页获取消息

**URL**: `GET /api/kafka/messages/page`

**参数**:
- `page` (可选): 页码，默认为1
- `size` (可选): 每页大小，默认为10

**示例**:
```bash
curl -X GET "http://localhost:8080/api/kafka/messages/page?page=1&size=5"
```

#### 4. 根据时间范围获取消息

**URL**: `GET /api/kafka/messages/time-range`

**参数**:
- `startTime` (必需): 开始时间，格式为 `yyyy-MM-dd HH:mm:ss`
- `endTime` (必需): 结束时间，格式为 `yyyy-MM-dd HH:mm:ss`

**示例**:
```bash
curl -X GET "http://localhost:8080/api/kafka/messages/time-range?startTime=2023-01-01%2000:00:00&endTime=2023-12-31%2023:59:59"
```

#### 5. 获取消息统计信息

**URL**: `GET /api/kafka/messages/stats`

**示例**:
```bash
curl -X GET "http://localhost:8080/api/kafka/messages/stats"
```

**响应**:
```json
{
  "totalMessages": 100,
  "topicStats": [
    {
      "topic": "test-topic",
      "count": 60
    },
    {
      "topic": "another-topic",
      "count": 40
    }
  ]
}
```

## 核心组件说明

### Kafka配置类 (KafkaConfig.java)

配置了Kafka生产者和消费者的工厂类，以及序列化/反序列化方式。

### 生产者服务 (KafkaProducerService.java)

使用KafkaTemplate向指定主题发送消息。

### 消费者服务 (KafkaConsumerService.java)

监听两个主题(`test-topic`和`another-topic`)，接收到消息后将其保存到数据库。

### 控制器 (KafkaController.java)

提供REST API接口用于发送消息和查询数据库中的消息记录。

## 运行项目

使用Maven命令运行项目:

```bash
mvn spring-boot:run
```

或者打包后运行:

```bash
mvn clean package
java -jar target/kafka-demo-0.0.1-SNAPSHOT.jar
```

## Docker环境启动命令

### 使用Docker Compose一键启动所有服务（推荐）

项目根目录下提供了`docker-compose.yml`文件，可以一键启动Kafka、Zookeeper和MySQL服务：

```bash
# 在项目根目录下运行
docker-compose up -d
```

这将启动以下服务：
- Zookeeper: 端口 2181
- Kafka: 端口 9092
- MySQL: 端口 3306

### 分别启动服务

#### 启动MySQL Docker容器

```bash
# 使用脚本启动MySQL
./start-mysql-docker.sh  # Linux/macOS
start-mysql-docker.bat   # Windows
```

或者手动启动:

```bash
docker run --name mysql8 -p 3306:3306 -e MYSQL_ROOT_PASSWORD=root -d mysql:8.0
```

#### 启动Kafka Docker容器

```bash
# 进入Kafka目录并启动
cd C:\kafka-cluster
docker compose up -d
```

### 创建Kafka主题

```bash
# 使用脚本创建主题
./create-kafka-topics.sh  # Linux/macOS
create-kafka-topics.bat   # Windows
```

### 查看Docker服务状态

```bash
# 查看所有运行中的容器
docker-compose ps

# 查看服务日志
docker-compose logs kafka
docker-compose logs mysql
```

### 停止Docker服务

```bash
# 停止所有服务
docker-compose down

# 停止并删除数据卷
docker-compose down -v
```

## 测试流程

1. 启动项目
2. 使用POST接口发送消息到Kafka
3. 观察控制台输出，确认消息被消费者接收
4. 使用GET接口查询数据库中保存的消息记录

## 常见问题解决

### 数据库连接问题

如果遇到以下错误：
```
BeanCreationException: Error creating bean with name 'entityManagerFactory'
```

请检查：

1. MySQL服务是否正在运行
2. 数据库连接参数是否正确（URL、用户名、密码）
3. 数据库"kafka_demo"是否已创建

### Kafka连接问题

如果Kafka相关功能无法正常工作，请检查：
1. Kafka服务是否正在运行
2. 配置文件中的Kafka服务器地址是否正确
3. 防火墙设置是否允许相关端口通信

### 依赖问题

如果项目无法启动，请尝试：
1. 清理并重新构建项目：`mvn clean install`
2. 确保Java版本为17
3. 确保Maven版本为3.9.9

## 注意事项

1. 确保Kafka和MySQL服务在项目启动前已经运行
2. 根据实际环境修改配置文件中的数据库和Kafka连接信息
3. 可以根据需要添加更多的主题监听器#   k a f k a - l e a r n - d e m o  
 