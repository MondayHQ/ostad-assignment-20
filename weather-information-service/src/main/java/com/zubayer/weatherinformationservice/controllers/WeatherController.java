package com.zubayer.weatherinformationservice.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// Local Imports
import com.zubayer.weatherinformationservice.dto.WeatherAPIResponse;
import com.zubayer.weatherinformationservice.services.WeatherService;

@RestController
@RequestMapping(path = "/api/weather")
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping
    public ResponseEntity<WeatherAPIResponse> getWeather(@RequestParam String city) {
        WeatherAPIResponse response = weatherService.fetchWeatherInformation(city);

        return ResponseEntity.ok(response);
    }

}
