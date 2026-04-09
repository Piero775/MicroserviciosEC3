package com.example.ms_estadisticas.service;

import com.example.ms_estadisticas.model.TareaDTO;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class TareaConsultaService {

    private final RestTemplate restTemplate;

    public TareaConsultaService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<TareaDTO> obtenerTareasDeUsuario(String username, String token) {
        String url = "http://localhost:8082/api/tareas";

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + token);

        HttpEntity<String> entity = new HttpEntity<>(headers);

        ResponseEntity<List<TareaDTO>> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                entity,
                new ParameterizedTypeReference<List<TareaDTO>>() {}
        );

        return response.getBody();
    }
}