package com.mycompany.ejercicioRestaurante;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Plato {
    private int n;
    private String nombre;
    private double precio;
    private String descripcion;

    public Plato() {
    }

    public Plato(int n, String nombre, double precio, String descripcion) {
        this.n = n;
        this.nombre = nombre;
        this.precio = precio;
        this.descripcion = descripcion;
    }
}
