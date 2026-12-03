/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package casodeestudio2;

/**
 *
 * @author Laboratorio
 */
public class Hotel {
    private Habitacion[] habitaciones;
    private int pisos;
    private int habitacionesPorPiso;

    public Hotel() {
        pisos = 5;
        habitacionesPorPiso = 5;
        habitaciones = new Habitacion[pisos * habitacionesPorPiso];
        precargarHabitaciones();
    }
    
    private void precargarHabitaciones() {
        habitaciones[0] = new Habitacion(101, Tipo.SIMPLE, 30, Estado.LIBRE);
        habitaciones[1] = new Habitacion(102, Tipo.DOBLE, 30, Estado.LIBRE);
        habitaciones[2] = new Habitacion(103, Tipo.SIMPLE, 30, Estado.OCUPADA);
        habitaciones[3] = new Habitacion(104, Tipo.DOBLE, 30, Estado.LIBRE);
        habitaciones[4] = new Habitacion(105, Tipo.SIMPLE, 40, Estado.SUCIA);
     
        habitaciones[5] = new Habitacion(201, Tipo.SIMPLE, 40, Estado.SUCIA);
        habitaciones[6] = new Habitacion(202, Tipo.DOBLE, 40, Estado.LIBRE);
        habitaciones[7] = new Habitacion(203, Tipo.SIMPLE, 40, Estado.OCUPADA);
        habitaciones[8] = new Habitacion(204, Tipo.DOBLE, 40, Estado.LIBRE);
        habitaciones[9] = new Habitacion(205, Tipo.SIMPLE, 40, Estado.SUCIA);

        habitaciones[10] = new Habitacion(301, Tipo.DOBLE, 50, Estado.SUCIA);
        habitaciones[11] = new Habitacion(302, Tipo.DOBLE, 60, Estado.LIBRE);
        habitaciones[12] = new Habitacion(303, Tipo.SIMPLE, 40, Estado.SUCIA);
        habitaciones[13] = new Habitacion(304, Tipo.DOBLE, 30, Estado.OCUPADA);
        habitaciones[14] = new Habitacion(305, Tipo.SIMPLE, 40, Estado.SUCIA);

        habitaciones[15] = new Habitacion(401, Tipo.SIMPLE, 50, Estado.OCUPADA);
        habitaciones[16] = new Habitacion(402, Tipo.DOBLE, 60, Estado.LIBRE);
        habitaciones[17] = new Habitacion(403, Tipo.SIMPLE, 40, Estado.OCUPADA);
        habitaciones[18] = new Habitacion(404, Tipo.DOBLE, 40, Estado.OCUPADA);
        habitaciones[19] = new Habitacion(405, Tipo.SIMPLE, 40, Estado.SUCIA);

        habitaciones[20] = new Habitacion(501, Tipo.SIMPLE, 50, Estado.SUCIA);
        habitaciones[21] = new Habitacion(502, Tipo.DOBLE, 60, Estado.LIBRE);
        habitaciones[22] = new Habitacion(503, Tipo.SIMPLE, 40, Estado.OCUPADA);
        habitaciones[23] = new Habitacion(504, Tipo.DOBLE, 40, Estado.LIBRE);
        habitaciones[24] = new Habitacion(505, Tipo.SIMPLE, 40, Estado.SUCIA);
    }

    public String mostrarHabitaciones() {
        String texto = "Número de habitación | Tipo de habitación | Precio x noche | Estado\n";
        for (int piso = pisos; piso >= 1; piso--) {
            texto += "\nPiso " + piso + "\n";
            for (int j = 0; j < habitacionesPorPiso; j++) {
                int posicion = (piso - 1) * habitacionesPorPiso + j;
                texto += habitaciones[posicion].describir() + "\n";
            }
        }
        return texto;
    }

    public Habitacion buscarHabitacion(int numero) {
        int piso = numero / 100;
        int numeroEnPiso = numero % 100;
        if (piso >= 1 && piso <= pisos && numeroEnPiso >= 1 && numeroEnPiso <= habitacionesPorPiso) {
            return habitaciones[(piso - 1) * habitacionesPorPiso + (numeroEnPiso - 1)];
        }
        return null;
    }

    public String generarResumen() {
        int libres = 0;
        int ocupadas = 0;
        int sucias = 0;
        int ganancia = 0;

        for (int i = 0; i < habitaciones.length; i++) {
            Habitacion h = habitaciones[i];
            if (h.getEstado() == Estado.LIBRE) {
                libres++;
            } else if (h.getEstado() == Estado.OCUPADA) {
                ocupadas++;
                ganancia += h.getPrecio();
            } else {
                sucias++;
            }
        }

        int total = habitaciones.length;
        double porcLibres = (int) (libres * 100.0 / total * 100) / 100.0;
        double porcOcupadas = (int) (ocupadas * 100.0 / total * 100) / 100.0;
        double porcSucias = (int) (sucias * 100.0 / total * 100) / 100.0;

        return "RESUMEN DEL HOTEL FIESTA\n\n" + "Total de habitaciones: " + total + "\n" + "Libres: " + libres + " (" + porcLibres + "%)\n" + "Ocupadas: " + ocupadas + " (" + porcOcupadas + "%)\n" + "Sucias: " + sucias + " (" + porcSucias + "%)\n\n" + "Ganancia actual: " + ganancia + "$";
    }
}

