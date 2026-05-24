# Spring Boot 简单 Web 示例

## 运行

```bash
cd springboot-demo
mvn spring-boot:run
```

浏览器访问（注意路径）：

- 首页：http://localhost:8080/
- 接口：http://localhost:8080/api/hello

## 常见问题

**404 Whitelabel Error Page**

- 请访问 `/` 或 `/api/hello`，不要访问 `/hello` 等未定义路径
- IDE 运行前请先执行 `mvn compile`，确保 `static/index.html` 已复制到 `target/classes`
- 若提示 **Port 8080 is already in use**，先关闭占用 8080 的旧进程，或在 `application.properties` 中改为 `server.port=8081`

## 打包运行

```bash
mvn package -DskipTests
java -jar target/springboot-demo-1.0.0.jar
```
