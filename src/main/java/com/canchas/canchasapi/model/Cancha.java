package com.canchas.canchasapi.model;

import lombok.Data;
@Data
public class Cancha {
    private int id;
    private String nombre;
    private String tipoSuperficie;
    private String dimensiones;
    private String medidas;
    private String jugadores;
    private String descripcion;
    private String ubicacion;
    private int precioHora;
    private String imagen;
}

