package com.hotel.modelo;

import com.hotel.excepciones.ReservaInvalidaException;

import java.util.ArrayList;

public class Recepcionista extends Empleado{
    private ArrayList<Reserva> reservas;

    public Recepcionista(String nombre, String id, String cargo) {
        super(nombre, id, cargo);
        reservas = new ArrayList<>(); // ArrayList(Lista) de Reserva, o sea una lista de objetos tipo Reserva llamada la lista reservas...
    }

    public void hacerReserva(String fecha, Huesped huesped) throws ReservaInvalidaException { // El 'throws' en la firma del metodo quiere decir: pilas, de pronto se genera una expecion(ReservaInvalida)
        if(fecha == null || fecha.isEmpty()){
            throw new ReservaInvalidaException("La fecha no puede estar vacia");
        }
        if(huesped == null){
            throw new ReservaInvalidaException("Debe indicarse un huesped valido");
        }
        Reserva r = new Reserva(fecha,"Alojamiento estandar",huesped,this); // Se crea un objeto de tipo Reserva para agregarlo al ArrayList. Esto es segun el constructor de Reserva. 'this' es este mismo objeto "Recepcionista"
        reservas.add(r); // Se agrega el objeto a la lista. Objeto de tipo Reserva
        System.out.println("Reserva hecha para " + fecha + " a nombre de " + huesped.getNombre());
    }

    public void hacerResrva(String fecha, String servicio, Huesped huesped) throws ReservaInvalidaException{ // El 'throws' en la firma del metodo quiere decir: pilas, de pronto se genera una expecion(ReservaInvalida)
        if(fecha == null || fecha.isEmpty()){
            throw new ReservaInvalidaException("La fecha no puede estar vacia");
        }
        if(huesped == null){
            throw new ReservaInvalidaException("Debe indicarse un huesped valido");
        }
        if(servicio == null || servicio.isEmpty()){
            throw new ReservaInvalidaException("El servicio no puede estar vacio");
        }
        Reserva r = new Reserva(fecha,servicio,huesped,this); // Se crea un objeto de tipo Reserva para agregarlo al ArrayList. Esto es segun el constructor de Reserva. 'this' es este mismo objeto "Recepcionista"
        reservas.add(r);
        System.out.println("Reserva hecha para " + fecha + " con servicio " + servicio + " a nombre de " + huesped.getNombre());
    }

    @Override
    public String generarReporte() {
        return "=== RECEPCIONISTA ===\nNombre: " + getNombre() + "\nID: " + getId() +
                "\nCargo: " + getCargo() + "\nReservas gestionadas: " + reservas.size();
    }

    public ArrayList<Reserva> getReservas() {
        return reservas;
    }

    @Override
    public String toString(){
        return getId() + " - " + getNombre() +"(" + getCargo() + ")";
    }
}
