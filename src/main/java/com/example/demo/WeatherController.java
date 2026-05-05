package com.example.demo;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@CrossOrigin
public class WeatherController {

    private final String API_KEY = "7c33c22f34a99e65d3c73128dc0e8ea1";

    // ✅ Home route
    @GetMapping("/")
    public String home() {
        return "Weather API is running ✅ Use /weather?city=Delhi or /weather?city=lat,lon";
    }

    // ✅ Weather API (city OR lat,lon)
    @GetMapping("/weather")
    public String getWeather(@RequestParam(defaultValue = "Patna") String city) {
        try {
            String url;

            // 🔹 If input is lat,lon
            if (city.contains(",")) {
                String[] parts = city.split(",");

                String lat = parts[0].trim();
                String lon = parts[1].trim();

                url = "https://api.openweathermap.org/data/2.5/weather?lat="
                        + lat + "&lon=" + lon
                        + "&appid=" + API_KEY + "&units=metric";

            } else {
                // 🔹 Normal city
                url = "https://api.openweathermap.org/data/2.5/weather?q="
                        + city
                        + "&appid=" + API_KEY
                        + "&units=metric";
            }

            RestTemplate restTemplate = new RestTemplate();
            String response = restTemplate.getForObject(url, String.class);

            return response;

        } catch (Exception e) {
            return "{ \"error\": \"Failed to fetch weather. Check city name or API key.\" }";
        }
    }
}