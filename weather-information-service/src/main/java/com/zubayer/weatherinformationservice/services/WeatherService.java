package com.zubayer.weatherinformationservice.services;

import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.beans.factory.annotation.Value;

// Local Imports
import com.zubayer.weatherinformationservice.dto.WeatherAPIResponse;

@Service
@RequiredArgsConstructor
public class WeatherService {

    @Value("${app.weather.api.token}")
    private String weatherAPIToken;

    private final RestClient restClient;

    public WeatherAPIResponse fetchWeatherInformation(String city) {

        WeatherAPIResponseWrapper response = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/v1/current.json")
                        .queryParam("key", weatherAPIToken)
                        .queryParam("q", city)
                        .build()
                )
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .body(WeatherAPIResponseWrapper.class);

        assert response != null;

        return WeatherAPIResponse.builder()
                .latitude(response.location().lat())
                .longitude(response.location().lon())
                .temperature(response.current().tempC())
                .wind(response.current().windKph())
                .humidity(response.current().humidity())
                .build();

    }

}

record Location(double lat, double lon) {}

record Current(@JsonProperty("temp_c") double tempC, @JsonProperty("wind_kph") double windKph, double humidity) {}

record WeatherAPIResponseWrapper(Location location, Current current) {}
