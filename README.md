# MCP Weather Server

A Spring AI MCP Server implementation that provides weather forecasting and alert services using the National Weather Service API.

## Project Structure
```
my-mcp-server/
├── pom.xml
├── README.md
├── .gitignore
├── src/
│   ├── main/
│   │   ├── java/com/example/mcpweather/
│   │   │   ├── McpServerApplication.java
│   │   │   └── WeatherService.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
└── mcp_server_documentation.md
```

## Prerequisites
- Java 17 or higher
- Maven 3.6+ or higher
- Internet connection (for API calls and dependency downloads)

## Building the Project
```bash
mvn clean install -DskipTests
```

## Running the Server
### Default WebMVC SSE Mode
```bash
java -jar target/mcp-weather-server-0.0.1-SNAPSHOT.jar
```

### STDIO Mode
```bash
java -Dspring.ai.mcp.server.stdio=true -Dspring.main.web-application-type=none -jar target/mcp-weather-server-0.0.1-SNAPSHOT.jar
```

## Accessing the Server
- SSE Endpoint: http://localhost:8080/mcp/message
- Server Port: 8080 (configurable in application.properties)

## Available Tools
1. **Weather Forecast**
   - Method: getWeatherForecastByLocation
   - Parameters: latitude (double), longitude (double)
   - Description: Returns weather forecast for given coordinates

2. **Weather Alerts**
   - Method: getAlerts
   - Parameters: state (String, two-letter US state code)
   - Description: Returns active weather alerts for specified state

## API Integration
This project uses the [National Weather Service API](https://www.weather.gov/documentation/services-web-api) for weather data.
No API key is required for basic usage.

## Troubleshooting
- If port 8080 is in use, change the server port in application.properties
- For network issues, verify firewall settings and internet connectivity
- Check application logs for detailed error information