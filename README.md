# PROYECTO FINAL
### JADER RUIZ
### ANDREA MANUELA
### KENAN JOSUE

## ESTRUCTURA DEL PROYECTO
```text
SistemaHotel/
└── src/
    ├── com/hotel/modelo/
    │   ├── Empleado.java            ← abstracta
    │   ├── Recepcionista.java
    │   ├── Camarero.java
    │   ├── Huesped.java             ← abstracta
    │   ├── HuespedRegular.java
    │   ├── HuespedVIP.java          ← final
    │   ├── Reserva.java
    │   ├── Habitacion.java
    │   ├── Hotel.java
    │   └── Validador.java           ← utilidad de validación de datos
    ├── com/hotel/excepciones/
    │   ├── HabitacionLlenaException.java
    │   ├── HuespedNoEncontradoException.java
    │   ├── EmpleadoNoEncontradoException.java
    │   └── ReservaInvalidaException.java
    └── com/hotel/app/
        └── App.java
```

## DIAGRAMA DE CLASES
![Diagrama de clases](uml.png)

## RESPUESTAS
#### Decidan en equipo si exigen alojarlos primero (opción 3) o si también buscan en huespedesRegistrados, y documenten su decisión en el README.
Nosotros como equipo decidimos agregar de una al huesped a una habitacion, ya que nuestras experiencias estando en hoteles nos han dado a conocer que un huesped tiene que asignarse directamente a una habitacion, esto hace que el sistema sea mucho más cercano a la realidad. De pronto como el profesor ha viajado tanto no sea asi, pero para nosotros sí. Aparte que es una manera más facil de buscar a los huespedes