package com.hotel.modelo;

import com.hotel.excepciones.HabitacionLlenaException;
import com.hotel.excepciones.HuespedNoEncontradoException;

import java.util.ArrayList;

public class Habitacion {
    private String numero;
    private int capacidad;
    private ArrayList<Huesped> huespedes; // AQUI SE EVIDENCIA AGREGACION

    public Habitacion(String numero, int capacidad){
        if(capacidad <= 0 ){
            throw new IllegalArgumentException("Capacidad debe ser mayor a 0");
        }
        huespedes = new ArrayList<>(); // AQUI SE EVIDENCIA AGREGACION
    }

    public void alojarHuesped(Huesped h) throws HabitacionLlenaException {
        if(huespedes.size() >= capacidad){
            throw new HabitacionLlenaException("Habitacion " + numero + " sin cupo disponible");
        }else{
            huespedes.add(h);
            System.out.println("Huésped " + h.getNombre() + " alojado en habitación " + numero);
            // h.getNombre() llama al al getNombre de h, h es el argumento (huesped) que se recibira
        }
    }

    public void liberarHuesped(String documento) throws HuespedNoEncontradoException {
        for(Huesped h: huespedes){
            if(h.getDocumento().equals(documento)){
                huespedes.remove(h);
                System.out.println("Check-out realizado.");  // AQUI ES UN FOR EACH, RECORRE LA LISTA "huespedes" y dentro de el FOR EACH COMPRUEBA SI HAY UN ALGUN ATRIBUTO "documento" QUE COINCIDA CON EL DOCUMENTO QUE SE PASO POR PARAMETRO. SI ES ASI EJECUTA LO QUE ESTA ADENTRO. SI NO, LANZA EXCEPCION(ERROR)
                break;
            }else
                throw new HuespedNoEncontradoException("No se encontro al huesped por el documento: " + documento);
        }
    }

    public Huesped buscarHuesped(String documento) throws HuespedNoEncontradoException {
        for (Huesped h : huespedes){
            if(h.getDocumento().equals(documento)) { // Este metodo es para buscar a un huesped por documento, se utiliza un FOR EACH para recorrer la lista, dentro del for each se utiliza un IF para comprobar si son iguales el documento h.getDocumento() con el documento del parametro con un .equals. Si es asi, retorna el huesped, sino lanza EXCEPTION(ERROR)
                return h;
            }else
                throw new HuespedNoEncontradoException("No se encontro al huesped con el documento: " + documento);
        }
        return null;
    }

    public String listarHuespedes(){
        if(huespedes.isEmpty()){
            System.out.println("No hay huéspedes en esta habitación.");
            return null;
        }
        String resultado = "";
        for (Huesped h: huespedes) {
            resultado += h.obtenerInfo() + "\n";
            // Llamamos al método obtenerInfo() del huésped actual, le agregamos un salto de línea ("\n")
            // y lo vamos pegando (+=) al final de nuestra variable 'resultado'
        }
        return resultado;
        // Cuando el bucle termina de revisar a todos los huéspedes, devolvemos el texto completo
    }

    public String getNumero() {
        return numero;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public ArrayList<Huesped> getHuespedes() {
        return huespedes;
    }
}

/*

    Clase Habitacion (agregación con Huesped)
    FOR EACH: ejemplo (Huesped h : huespedes) --> un objeto de tipo Huesped que se llama h recorre la lista huespedes

 */