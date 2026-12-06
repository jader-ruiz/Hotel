package com.hotel.modelo;

import com.hotel.excepciones.EmpleadoNoEncontradoException;
import com.hotel.excepciones.HuespedNoEncontradoException;

import java.util.ArrayList;

public class Hotel {
    private String nombre;
    private ArrayList<Habitacion> habitaciones;
    private ArrayList<Empleado> empleados;

    public Hotel(String nombre){
        Validador.validarNombre(nombre);
        this.nombre = nombre;

        empleados = new ArrayList<>();
        habitaciones = new ArrayList<>();
        habitaciones.add(new Habitacion("101", 2));
        habitaciones.add(new Habitacion("102", 3)); // AQUI SE EVIDENCIA LA COMPOSICION
        habitaciones.add(new Habitacion("201", 4));
    }

    public void agregarHabitacion(String numero, int capacidad){
        habitaciones.add(new Habitacion(numero,capacidad));
        System.out.println("Habitación '" + numero + "' creada con capacidad " + capacidad);
    }

    public void agregarEmpleado(Empleado e){
        empleados.add(e);
        System.out.println(e.getNombre() + " registrado en el hotel");
    }

    public Habitacion buscarHabitacion(String numero){
        for (Habitacion habitacion : habitaciones) {
            if (habitacion.getNumero().equals(numero)) return habitacion;
        }
        return null;
    }

    public Huesped buscarHuesped(String documento) throws HuespedNoEncontradoException {
        for (Habitacion habitacion : habitaciones) {
            try {
                return habitacion.buscarHuesped(documento);
            } catch (HuespedNoEncontradoException ignored) {
                // El huésped puede estar en otra habitación.
            }
        }
        throw new HuespedNoEncontradoException("No se encontró al huésped con documento: " + documento);
    }

    public Recepcionista buscarRecepcionista(String id) throws EmpleadoNoEncontradoException {
        for(Empleado e : empleados){
            if (e instanceof Recepcionista && e.getId().equals(id)){
                return (Recepcionista) e;
            }
        }
        throw new EmpleadoNoEncontradoException("No se encontró al recepcionista por id: " + id);
    }

    public String listarRecepcionistas(){
        String resultado = "";
        if(empleados.isEmpty()){
            return "No hay recepcionistas";
        }
        for(Empleado e : empleados){
            if(e instanceof Recepcionista){
                resultado += e + "\n";
            }
        }
        return resultado;
    }

    public String generarReporteGeneral(){
        String resultado = "===== HABITACIONES =====\n";
        for (Habitacion h : habitaciones){
            resultado += "Habitacion: " + h.getNumero() + " | " + " Ocupacion: " + h.getHuespedes().size() + "/" + h.getCapacidad() + "\n";
        }
        resultado += "===== EMPLEADOS =====\n";
        if (empleados.isEmpty()) return resultado + "No hay empleados registrados.\n";
        for(Empleado e : empleados){
            resultado += e.generarReporte() + "\n";
        }
        return resultado;
    }

    public ArrayList<Habitacion> getHabitaciones() {
        return habitaciones;
    }

    public ArrayList<Empleado> getEmpleados() {
        return empleados;
    }
}

/*

    Clase Hotel (composición con Habitacion)
    Aqui es donde todas las partes > Empleado, Huesped, Habitacion son composicion. Porque sin el hotel it's doesn't make sense(no tienen sentido) las partes


 */
