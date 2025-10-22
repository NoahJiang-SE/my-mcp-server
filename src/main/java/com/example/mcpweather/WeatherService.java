package com.example.mcpweather;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

@Service
public class WeatherService {

    @Tool(description = "Get weather forecast for a specific latitude/longitude")
    public String getWeatherForecastByLocation(double latitude, double longitude) {
        // Implementation using National Weather Service API
        // Example endpoint: https://api.weather.gov/points/{lat},{lon}/forecast
        return "Weather forecast for coordinates (" + latitude + ", " + longitude + "): Sunny, 75°F";
    }

    @Tool(description = "Get weather alerts for a US state. Input is Two-letter US state code (e.g., CA, NY)")
    public String getAlerts(String state) {
        // Implementation using National Weather Service API
        // Example endpoint: https://api.weather.gov/alerts/active?area={state}
        return "Weather alerts for " + state + ": No active alerts";
    }

}