package com.example.projetoflutter.demo.dto;

import java.util.List;

public record OpenWeatherResponseDTO(

        Main main,
        String name,
        List<Weather> weather) {
    public record Main(Double temp, Double feels_like, Integer humidity) {
    }

    public record Weather(String description) {
    }
}
