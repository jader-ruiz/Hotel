package com.hotel.modelo;
abstract public class Empleado {
    private String nombre;
    private String id;
    private String cargo;

    public Empleado(String nombre, String id, String cargo){
        Validador.validarNombre(nombre); // Llama a el metodo estatico de la clase Validador "validarNombre" y pasa por argumento nombre. O sea el parametro que recibe el constructor
        this.nombre = nombre;
        this.id = id;
        this.cargo = cargo;
    }

    public String getCargo() {
        return cargo;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    abstract public String generarReporte();
}
