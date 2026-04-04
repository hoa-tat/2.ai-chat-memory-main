package com.javatechie.tool;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class RealTimeDataTool {

    @Autowired
    private RestTemplate restTemplate;

    @Tool(description = "Get current weather for a given city")
    public String getWeatherInformation(@ToolParam(description = "City name like Vietnamese, Chinese") String city) {
        System.out.println("TOOL Calling : -- Fetching weather information for city: " + city);
        return restTemplate
                .getForObject("https://api.weatherapi.com/v1/current.json?q=" + city + "&key=a680c6ba7ad04a3486f144648262103", String.class);
    }

    @Tool(description = "Get current time, local time, timezone for any city")
    public  String getTimezoneInformation(@ToolParam(description = "City name like Vietnamese, Chinese") String city) {
        System.out.println("TOOL Calling : -- Fetching timezone information for city: " + city);
        return restTemplate
                .getForObject("https://api.weatherapi.com/v1/timezone.json?q=" + city + "&key=a680c6ba7ad04a3486f144648262103", String.class);
    }
}
