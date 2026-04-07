package com.example.ev1_.modelo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Solicitudes{
    private String nombre;
    private String rut;
    private Long id;
    private String especialidad;
    private String estado;
    private String fecha;
    private Long nivelp;
}

