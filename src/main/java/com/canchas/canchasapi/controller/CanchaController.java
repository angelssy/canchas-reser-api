package com.canchas.canchasapi.controller;

import com.canchas.canchasapi.model.Cancha;
import com.canchas.canchasapi.service.CanchaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/canchas")
@CrossOrigin("*") // permite llamadas desde tu app Android
public class CanchaController {
    private final CanchaService service;

    public CanchaController(CanchaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Cancha> obtenerCanchas() {
        return service.getCanchas();
    }

    @GetMapping("/{id}")
    public Cancha obtenerPorId(@PathVariable int id) {
        return service.getCanchaById(id);
    }
}
