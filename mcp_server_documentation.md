### Spring AI MCP服务器文档解析

#### 项目概述
该文档展示了如何使用Spring AI MCP Server Boot Starter与WebMVC传输创建MCP服务器，实现了一个天气服务，可通过国家气象局API获取天气信息。

#### 核心功能
- 集成`spring-ai-mcp-server-webmvc-spring-boot-starter`
- 支持SSE（服务器发送事件）和STDIO两种传输方式
- 使用Spring AI的`@Tool`注解自动注册工具
- 提供两个天气相关工具：
  - 通过经纬度获取天气预报
  - 通过美国州代码获取天气警报

#### 技术依赖
```xml
<dependency>
    <groupId>org.springframework.ai</groupId>
    <artifactId>spring-ai-mcp-server-webmvc-spring-boot-starter</artifactId>
</dependency>
```
该依赖提供HTTP传输、自动配置的SSE端点和可选的STDIO传输。

#### 服务器实现
```java
@SpringBootApplication
public class McpServerApplication {
    public static void main(String[] args) {
        SpringApplication.run(McpServerApplication.class, args);
    }

    @Bean
    public ToolCallbackProvider weatherTools(WeatherService weatherService){
      return MethodToolCallbackProvider.builder().toolObjects(weatherService).build();
    }
}
```

天气服务实现：
```java
@Service
public class WeatherService {
    @Tool(description = "Get weather forecast for a specific latitude/longitude")
    public String getWeatherForecastByLocation(double latitude, double longitude) {
        // 实现代码
    }

    @Tool(description = "Get weather alerts for a US state")
    public String getAlerts(String state) {
        // 实现代码
    }
}
```

#### 配置与运行
**配置文件（application.properties）**：
```properties
# 服务器标识
spring.ai.mcp.server.name=my-weather-server
spring.ai.mcp.server.version=0.0.1

# 服务器类型
spring.ai.mcp.server.type=SYNC

# 传输配置
spring.ai.mcp.server.stdio=false
spring.ai.mcp.server.sse-message-endpoint=/mcp/message
```

**构建与运行**：
```bash
# 构建项目
./mvnw clean install -DskipTests

# 默认WebMVC SSE模式运行
java -jar target/mcp-weather-starter-webmvc-server-0.0.1-SNAPSHOT.jar

# STDIO模式运行
java -Dspring.ai.mcp.server.stdio=true -Dspring.main.web-application-type=none -jar target/mcp-weather-starter-webmvc-server-0.0.1-SNAPSHOT.jar
```

#### 客户端连接
提供了多种客户端实现：
- **SSE传输**：通过HTTP连接到SSE端点
- **STDIO传输**：通过标准输入输出连接
- 示例客户端代码包括SampleClient.java、ClientStdio.java和ClientSse.java