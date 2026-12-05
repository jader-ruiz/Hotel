package com.hotel.modelo;

abstract public class Huesped {
    private String nombre;
    private String documento;
    private int edad;


    public Huesped(String nombre, String documento, int edad){
        Validador.validarNombre(nombre); // Llama a el metodo estatico de la clase Validador "validarNombre" y pasa por argumento nombre. O sea el parametro que recibe el constructor
        Validador.validarDocumento(documento); // Lo mismo que arriba pero con .validarDocumento y argumento el parametro del constructor String documento
        if(edad < 0 || edad > 120){
            throw new IllegalArgumentException("Edad invalida: " + edad);
        }
        this.nombre = nombre;
        this.documento = documento;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public String getDocumento() {
        return documento;
    }

    abstract public String obtenerInfo();
}
