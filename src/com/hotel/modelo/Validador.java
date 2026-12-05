package com.hotel.modelo;

public class Validador {
    public static void validarNombre(String nombre){
        if(nombre == null || nombre.isEmpty()){
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        if(nombre.matches(".*[0-9].*")){ // .matches(".*[0-9].*") -> este es un metodo de un string para verificar si contiene algun digito. O sea, si nombre tiene algun digito lanza la excepcion(error)
            throw new IllegalArgumentException("El nombre no puede contener numeros: " + nombre);
        }
    }

    public static void validarDocumento(String documento){
        if(documento == null || !documento.matches("^.{5,12}$")){ // .matches("^.{5,12}$") -> Se lee asi: Si documento no tiene entre 5 y 12 digitos devuelve true
            throw new IllegalArgumentException("El documento debe tener entre 5 y 12 digitos");
        }
        if(!documento.matches("[0-9]+")){
            throw new IllegalArgumentException("El documento solo puede contener numeros."); // matches("[0-9]+") -> SI algún carácter del documento no es dígito ENTONCES lanzar exception(error)
        }
    }
}

/*
• ^ y $ indican el inicio y el fin de la cadena.
• . representa cualquier carácter (excepto saltos de línea).
• {5,12} exige que la longitud esté entre 5 y 12 caracteres (ambos inclusive).
 */
