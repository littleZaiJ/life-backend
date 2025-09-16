# Life Diary Backend

这是一个生活日记的后端项目，使用Spring Boot构建的RESTful API服务。

## 项目结构

```
backend/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── lifediary/
│       │           ├── config/          # 配置类
│       │           ├── controller/      # 控制器
│       │           ├── dto/            # 数据传输对象
│       │           ├── entity/         # 实体类
│       │           ├── repository/     # 数据访问层
│       │           └── service/        # 业务逻辑层
│       └── resources/
│           └── application.yml         # 应用配置
├── pom.xml                            # Maven配置
├── start.sh                           # 启动脚本
└── README.md                          # 项目说明
```

## 功能特性

- 用户管理
- 纪念品管理
- 评论系统
- RESTful API
- Spring Security集成

## 技术栈

- Java 8+
- Spring Boot 2.x
- Spring Data JPA
- Spring Security
- Maven
- H2/MySQL数据库

## 快速开始

### 环境要求

- Java 8 或更高版本
- Maven 3.6+

### 运行项目

1. 克隆项目
```bash
git clone <repository-url>
cd backend
```

2. 编译项目
```bash
mvn clean compile
```

3. 运行项目
```bash
mvn spring-boot:run
```

或者使用启动脚本：
```bash
./start.sh
```

### API文档

项目启动后，可以通过以下地址访问API文档：
- Swagger UI: http://localhost:8080/swagger-ui.html
- API文档: http://localhost:8080/v2/api-docs

## 开发说明

本项目是Life Diary应用的后端部分，提供RESTful API服务。