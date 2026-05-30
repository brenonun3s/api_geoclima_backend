package com.example.projetoflutter.demo.dto;

import java.util.List;

public record AppWeatherResponseDTO(
                String cidade,
                Double temperaturaAtual,
                Double sensacaoTermica,
                Integer umidade,
                String descricao,
                List<PrevisoesDiarias> previsaoSemanal) {
        public record PrevisoesDiarias(String dataHora, Double temperatura, String descricao) {
        }

}
