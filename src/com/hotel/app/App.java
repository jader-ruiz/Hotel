package com.hotel.app;

import com.hotel.excepciones.*;
import com.hotel.modelo.*;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Huesped> huespedesRegistrados = new ArrayList<>();
        Hotel hotel = new Hotel("Hotel Sabana Real");
        Recepcionista r1 = new Recepcionista("Camila Prieto", "R001", "Recepción día");
        Recepcionista r2 = new Recepcionista("Andrés Mora", "R002", "Recepción noche");
        Camarero c1 = new Camarero("Luz Marina Díaz", "C001", "Housekeeping", "Piso 1");
        hotel.agregarEmpleado(r1);
        hotel.agregarEmpleado(r2);
        hotel.agregarEmpleado(c1);

        int opcion;
        do {
            System.out.println("===== BIENVENIDO =====");
            System.out.println("1. Registrar huésped");
            System.out.println("2. Listar huéspedes registrados");
            System.out.println("3. Alojar huésped en una habitación");
            System.out.println("4. Hacer una reserva");
            System.out.println("5. Ver huéspedes de una habitación");
            System.out.println("6. Ver reservas de un recepcionista");
            System.out.println("7. Check-out de un huésped");
            System.out.println("8. Buscar huésped por documento");
            System.out.println("9. Reporte general del hotel");
            System.out.println("10. Crear nueva habitación");
            System.out.println("0. Salir");
            opcion = leerEntero(sc, "Digite la opción: ");

            switch (opcion) {
                case 1 -> {
                    System.out.print("Digite el nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Digite el documento: ");
                    String documento = sc.nextLine();
                    if (buscarRegistrado(huespedesRegistrados, documento) != null) {
                        System.out.println("Ya existe un huésped registrado con ese documento.");
                        break;
                    }
                    int edad = leerEntero(sc, "Digite la edad: ");
                    int noches = leerEntero(sc, "Digite las noches: ");
                    int tipo = leerEntero(sc, "¿Es VIP? (1: Sí, 2: No): ");
                    Huesped huesped;
                    try {
                        if (tipo == 1) {
                            int descuento = leerEntero(sc, "Descuento (0 - 50)%: ");
                            huesped = new HuespedVIP(nombre, documento, edad, noches, descuento);
                        } else if (tipo == 2) {
                            huesped = new HuespedRegular(nombre, documento, edad, noches);
                        } else {
                            System.out.println("Tipo de huésped inválido.");
                            break;
                        }
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                        break;
                    }
                    Habitacion habitacion = seleccionarHabitacion(sc, hotel);
                    if (habitacion == null) break;
                    try {
                        habitacion.alojarHuesped(huesped);
                        huespedesRegistrados.add(huesped);
                        System.out.println("Huésped registrado correctamente.");
                    } catch (HabitacionLlenaException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
                case 2 -> {
                    for (Habitacion habitacion : hotel.getHabitaciones()) {
                        System.out.println("Habitación " + habitacion.getNumero() + ":");
                        if (habitacion.getHuespedes().isEmpty()) System.out.println("No hay huéspedes.");
                        for (Huesped huesped : habitacion.getHuespedes()) System.out.println(huesped.obtenerInfo());
                    }
                }
                case 3 -> {
                    System.out.print("Documento del huésped: ");
                    String documento = sc.nextLine();
                    Huesped huesped = buscarRegistrado(huespedesRegistrados, documento);
                    if (huesped == null) {
                        System.out.println("No hay un huésped registrado con ese documento.");
                        break;
                    }
                    Habitacion actual = buscarHabitacionHuesped(hotel, documento);
                    if (actual != null) {
                        System.out.println("El huésped ya está alojado en la habitación " + actual.getNumero() + ".");
                        break;
                    }
                    Habitacion destino = seleccionarHabitacion(sc, hotel);
                    if (destino == null) break;
                    try {
                        destino.alojarHuesped(huesped);
                    } catch (HabitacionLlenaException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
                case 4 -> {
                    System.out.println(hotel.listarRecepcionistas());
                    System.out.print("ID del recepcionista: ");
                    String id = sc.nextLine();
                    try {
                        Recepcionista recepcionista = hotel.buscarRecepcionista(id);
                        System.out.print("Documento del huésped: ");
                        String documento = sc.nextLine();
                        Huesped huesped = hotel.buscarHuesped(documento);
                        System.out.print("Fecha de la reserva: ");
                        String fecha = sc.nextLine();
                        System.out.print("¿Desea agregar un servicio? (s/n): ");
                        String respuesta = sc.nextLine();
                        if (respuesta.equalsIgnoreCase("s")) {
                            System.out.print("Servicio: ");
                            String servicio = sc.nextLine();
                            recepcionista.hacerReserva(fecha, servicio, huesped);
                        } else {
                            recepcionista.hacerReserva(fecha, huesped);
                        }
                    } catch (EmpleadoNoEncontradoException | HuespedNoEncontradoException | ReservaInvalidaException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
                case 5 -> {
                    Habitacion habitacion = seleccionarHabitacion(sc, hotel);
                    if (habitacion == null) break;
                    String lista = habitacion.listarHuespedes();
                    if (lista != null) System.out.println(lista);
                }
                case 6 -> {
                    System.out.println(hotel.listarRecepcionistas());
                    System.out.print("ID del recepcionista: ");
                    try {
                        Recepcionista recepcionista = hotel.buscarRecepcionista(sc.nextLine());
                        if (recepcionista.getReservas().isEmpty()) System.out.println("No tiene reservas.");
                        for (Reserva reserva : recepcionista.getReservas()) System.out.println(reserva.getInfo());
                    } catch (EmpleadoNoEncontradoException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
                case 7 -> {
                    System.out.print("Documento del huésped: ");
                    String documento = sc.nextLine();
                    boolean encontrado = false;
                    for (Habitacion habitacion : hotel.getHabitaciones()) {
                        try {
                            habitacion.liberarHuesped(documento);
                            encontrado = true;
                            break;
                        } catch (HuespedNoEncontradoException ignored) {
                            // Continúa buscando en las demás habitaciones.
                        }
                    }
                    if (!encontrado) {
                        System.out.println("Error: no se encontró al huésped con documento " + documento);
                    } else {
                        Huesped huesped = buscarRegistrado(huespedesRegistrados, documento);
                        if (huesped != null) huespedesRegistrados.remove(huesped);
                    }
                }
                case 8 -> {
                    System.out.print("Documento del huésped: ");
                    try {
                        Huesped huesped = hotel.buscarHuesped(sc.nextLine());
                        System.out.println(huesped.obtenerInfo());
                        System.out.println("Habitación: " + buscarHabitacionHuesped(hotel, huesped.getDocumento()).getNumero());
                    } catch (HuespedNoEncontradoException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
                case 9 -> System.out.println(hotel.generarReporteGeneral());
                case 10 -> {
                    System.out.print("Número de habitación: ");
                    String numero = sc.nextLine();
                    int capacidad = leerEntero(sc, "Capacidad: ");
                    try {
                        hotel.agregarHabitacion(numero, capacidad);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
                case 0 -> System.out.println("Hasta luego.");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
        sc.close();
    }

    private static Habitacion seleccionarHabitacion(Scanner sc, Hotel hotel) {
        System.out.println("Habitaciones disponibles:");
        for (Habitacion habitacion : hotel.getHabitaciones()) {
            System.out.println(habitacion.getNumero() + " (" + habitacion.getHuespedes().size() + "/" + habitacion.getCapacidad() + ")");
        }
        System.out.print("Número de habitación: ");
        Habitacion habitacion = hotel.buscarHabitacion(sc.nextLine());
        if (habitacion == null) System.out.println("La habitación no existe.");
        return habitacion;
    }

    private static Huesped buscarRegistrado(ArrayList<Huesped> registrados, String documento) {
        for (Huesped huesped : registrados) {
            if (huesped.getDocumento().equals(documento)) return huesped;
        }
        return null;
    }

    private static Habitacion buscarHabitacionHuesped(Hotel hotel, String documento) {
        for (Habitacion habitacion : hotel.getHabitaciones()) {
            for (Huesped huesped : habitacion.getHuespedes()) {
                if (huesped.getDocumento().equals(documento)) return habitacion;
            }
        }
        return null;
    }

    private static int leerEntero(Scanner sc, String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                int valor = sc.nextInt();
                sc.nextLine();
                return valor;
            } catch (InputMismatchException e) {
                System.out.println("Solo se permiten números.");
                sc.nextLine();
            }
        }
    }
}
