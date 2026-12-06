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
        this.numero = numero;
        this.capacidad = capacidad;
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
        for(int i = 0; i < huespedes.size(); i++){
            Huesped h = huespedes.get(i);
            if(h.getDocumento().equals(documento)){
                huespedes.remove(i);
                System.out.println("Check-out realizado.");
                return;
            }
        }
        throw new HuespedNoEncontradoException("No se encontró al huésped por documento: " + documento);
    }

    public Huesped buscarHuesped(String documento) throws HuespedNoEncontradoException {
        for (Huesped h : huespedes){
            if(h.getDocumento().equals(documento)) { // Este metodo es para buscar a un huesped por documento, se utiliza un FOR EACH para recorrer la lista, dentro del for each se utiliza un IF para comprobar si son iguales el documento h.getDocumento() con el documento del parametro con un .equals. Si es asi, retorna el huesped, sino lanza EXCEPTION(ERROR)
                return h;
            }
        }
        throw new HuespedNoEncontradoException("No se encontró al huésped con documento: " + documento);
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
