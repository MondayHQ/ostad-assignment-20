package com.zubayer.weatherinformationservice.dto;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WeatherAPIResponse {

    private double latitude;
    private double longitude;
    private double temperature;
    private double wind;
    private double humidity;

}
