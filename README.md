# 黑马商城 (hmall)

基于 Spring Boot + Spring Cloud Alibaba 的微服务商城项目。

## 模块说明

| 模块 | 说明 |
|------|------|
| `hm-common` | 公共模块：工具类、通用异常、配置等 |
| `hm-service` | 核心服务：用户、商品、购物车、订单、支付 |

## 技术栈

- **Spring Boot 2.7.12** / **Spring Cloud 2021.0.3**
- **Spring Cloud Alibaba 2021.0.4.0**
- **MyBatis-Plus 3.5.5**
- **MySQL 8.0**
- **Hutool 5.8.0.M3**
- **Lombok**
- **Java 17**

## 功能

- 用户注册登录（JWT）
- 商品管理（CRUD、分页查询）
- 购物车管理
- 订单管理
- 支付（余额支付）

## 快速启动

```bash
# 编译
mvn clean package

# 启动服务
mvn -pl hm-service spring-boot:run
```

配置文件位于 `hm-service/src/main/resources/application.yml`，需配置数据库连接信息。
