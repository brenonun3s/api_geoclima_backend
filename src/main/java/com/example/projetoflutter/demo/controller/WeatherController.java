package com.example.projetoflutter.demo.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.projetoflutter.demo.dto.AppWeatherResponseDTO;
import com.example.projetoflutter.demo.service.WeatherService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/weather")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class WeatherController {

    private final WeatherService weatherService;

    @GetMapping
    public ResponseEntity<AppWeatherResponseDTO> getWeather(
            @RequestParam(required = false) String city,
            @RequestParam(required = false) Double lat,
            @RequestParam(required = false) Double lon
    ) {
        if (city == null && (lat == null || lon == null)) {
            return ResponseEntity.badRequest().build();
        }

        AppWeatherResponseDTO response = weatherService.getWeather(city, lat, lon);
        return ResponseEntity.ok(response);
    }
}