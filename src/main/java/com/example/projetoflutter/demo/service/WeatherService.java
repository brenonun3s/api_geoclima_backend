package com.example.projetoflutter.demo.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.example.projetoflutter.demo.clients.OpenWeatherClient;
import com.example.projetoflutter.demo.dto.AppWeatherResponseDTO;
import com.example.projetoflutter.demo.dto.OpenWeatherForecastDTO;
import com.example.projetoflutter.demo.dto.OpenWeatherResponseDTO;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WeatherService {

    private final OpenWeatherClient openWeatherClient;

    public AppWeatherResponseDTO getWeather(String city, Double lat, Double lon) {
        OpenWeatherResponseDTO currentWeather;
        OpenWeatherForecastDTO forecast;

        if (lat != null && lon != null) {
            currentWeather = openWeatherClient.getWeatherByCoordinates(lat, lon);
            forecast = openWeatherClient.getForecast(lat, lon, null);
        } else {
            currentWeather = openWeatherClient.getWeatherByCity(city);
            forecast = openWeatherClient.getForecast(null, null, city);
        }

        String description = (currentWeather.weather() != null && !currentWeather.weather().isEmpty())
                ? currentWeather.weather().get(0).description() : "Sem descrição";

        List<com.example.projetoflutter.demo.dto.AppWeatherResponseDTO.PrevisoesDiarias> previsaoSemanal = forecast.list().stream()
                .filter(item -> item.dt_txt().contains("12:00:00")) // Pega o clima do meio-dia
                .map(item -> new AppWeatherResponseDTO.PrevisoesDiarias(
                        item.dt_txt().substring(0, 10), // Pega só a data (YYYY-MM-DD)
                        item.main().temp(),
                        item.weather().get(0).description()
                ))
                .collect(Collectors.toList());

        return new AppWeatherResponseDTO(
                currentWeather.name(),
                currentWeather.main().temp(),
                currentWeather.main().feels_like(),
                currentWeather.main().humidity(),
                description,
                previsaoSemanal
        );
    }
}