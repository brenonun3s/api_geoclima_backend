package com.example.projetoflutter.demo.clients;



import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import com.example.projetoflutter.demo.dto.OpenWeatherForecastDTO;
import com.example.projetoflutter.demo.dto.OpenWeatherResponseDTO;

@Component
public class OpenWeatherClient {

    private final RestClient restClient;

    @Value("${openweathermap.api.key}")
    private String apiKey;

    private final String baseUrl = "https://api.openweathermap.org/data/2.5";

    public OpenWeatherClient(RestClient.Builder restClientBuilder) {
        this.restClient = restClientBuilder.build();
    }

    public OpenWeatherResponseDTO getWeatherByCity(String city) {
        return restClient.get()
                .uri(baseUrl + "/weather?q={city}&appid={apiKey}&units=metric&lang=pt_br", city, apiKey)
                .retrieve().body(OpenWeatherResponseDTO.class);
    }

    public OpenWeatherResponseDTO getWeatherByCoordinates(double lat, double lon) {
        return restClient.get()
                .uri(baseUrl + "/weather?lat={lat}&lon={lon}&appid={apiKey}&units=metric&lang=pt_br", lat, lon, apiKey)
                .retrieve().body(OpenWeatherResponseDTO.class);
    }

    public OpenWeatherForecastDTO getForecast(Double lat, Double lon, String city) {
        String uri = baseUrl + "/forecast?appid=" + apiKey + "&units=metric&lang=pt_br";
        
        if (lat != null && lon != null) {
            return restClient.get().uri(uri + "&lat=" + lat + "&lon=" + lon).retrieve().body(OpenWeatherForecastDTO.class);
        } else {
            return restClient.get().uri(uri + "&q=" + city).retrieve().body(OpenWeatherForecastDTO.class);
        }
    }
}