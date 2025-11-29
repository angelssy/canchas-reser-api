package com.canchas.canchasapi.service;

import com.canchas.canchasapi.model.Cancha;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.List;

@Service
public class CanchaService {
    private final List<Cancha> canchas;

    public CanchaService() {
        ObjectMapper mapper = new ObjectMapper();

        try {
            InputStream input = getClass().getResourceAsStream("/canchas.json");
            this.canchas = mapper.readValue(input, new TypeReference<List<Cancha>>() {});
        } catch (Exception e) {
            throw new RuntimeException("Error leyendo canchas.json", e);
        }
    }

    public List<Cancha> getCanchas() {
        return canchas;
    }

    public Cancha getCanchaById(int id) {
        return canchas.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);
    }
}


