package com.example.projetoflutter.demo.dto;

import java.util.List;

public record OpenWeatherForecastDTO(List<ForecastItem> list) {
    public record ForecastItem(
            long dt, 
            OpenWeatherResponseDTO.Main main, 
            List<OpenWeatherResponseDTO.Weather> weather, 
            String dt_txt
    ) {}
}
