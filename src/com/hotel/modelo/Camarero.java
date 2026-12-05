package com.hotel.modelo;

public class Camarero extends Empleado{
    private String zona;

    public Camarero(String nombre, String id, String cargo, String zona) {
        super(nombre, id, cargo);
        this.zona = zona;
    }

    @Override
    public String generarReporte() {
        return "=== CAMARERO ===\\nNombre: " + getNombre() + "\\nID: " + getId() + "\\nCargo: " + getCargo() + "\\nZona:" + zona;
    }
}

/*

    Nada fuera de lo comun
    Lo unico dificil seria el super()

 */
