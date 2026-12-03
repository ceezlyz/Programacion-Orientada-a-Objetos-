/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package casodeestudio2;

import javax.swing.JOptionPane;

/**
 *
 * @author Laboratorio
 */
public class Recepcion {
    private Hotel hotel;

    public Recepcion() {
        hotel = new Hotel();
    }
    private int leerEntero(String mensaje) {
        String lectura = JOptionPane.showInputDialog(mensaje);
        if (lectura == null) {
            return 0;
        }
        return Integer.parseInt(lectura);
    }

    public void iniciar() {
        int opcion;
        do {
            opcion = leerEntero("SISTEMA DE RESERVAS DEL HOTEL FIESTA \n\n" + "1. Ver estado de las habitaciones\n" + "2. Modificar una habitación\n" + "3. Resumen del hotel\n" + "0. Salir");

            switch (opcion) {
                case 1:
                    JOptionPane.showMessageDialog(null, hotel.mostrarHabitaciones());
                    break;
                case 2:
                    modificarHabitacion();
                    break;
                case 3:
                    JOptionPane.showMessageDialog(null, hotel.generarResumen());
                    break;
                case 0:
                    JOptionPane.showMessageDialog(null, "Hasta luego.");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida.");
            }
        } while (opcion != 0);
    }

    private void modificarHabitacion() {
        int numero = leerEntero("Ingrese el número de la habitación que desea modificar: ");
        Habitacion h = hotel.buscarHabitacion(numero);

        if (h == null) {
            JOptionPane.showMessageDialog(null, "La habitación " + numero + " no existe.");
        } else {
            int campo = leerEntero("Habitación actual:\n" + h.describir() + "\n\n" + "¿Que modificación desea realizar?\n" + "1. Estado de la habitación\n" + "2. Tipo de habitación\n" + "3. Precio por noche\n" + "0. Cancelar");

            switch (campo) {
                case 1:
                    modificarEstado(h);
                    break;
                case 2:
                    modificarTipo(h);
                    break;
                case 3:
                    modificarPrecio(h);
                    break;
                case 0:
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida.");
            }
        }
    }

    private void modificarEstado(Habitacion h) {
        int estado = leerEntero("Nuevo estado:\n1. Libre\n2. Ocupada\n3. Sucia");
        switch (estado) {
            case 1:
                h.setEstado(Estado.LIBRE);
                break;
            case 2:
                h.setEstado(Estado.OCUPADA);
                break;
            case 3:
                h.setEstado(Estado.SUCIA);
                break;
            default:
                JOptionPane.showMessageDialog(null, "Opción no válida");
                return;
        }
        JOptionPane.showMessageDialog(null, "Se actualizo correctamente la habitación\n" + h.describir());
    }

    private void modificarTipo(Habitacion h) {
        int tipo = leerEntero("Nuevo tipo:\n1. Simple\n2. Doble");
        switch (tipo) {
            case 1:
                h.setTipo(Tipo.SIMPLE);
                break;
            case 2:
                h.setTipo(Tipo.DOBLE);
                break;
            default:
                JOptionPane.showMessageDialog(null, "Opción no válida");
                return;
        }
        JOptionPane.showMessageDialog(null, "Se actualizo correctamente la habitación\n" + h.describir());
    }

    private void modificarPrecio(Habitacion h) {
        int precio = leerEntero("Digite el nuevo precio por noche:");
        if (precio > 0) {
            h.setPrecio(precio);
            JOptionPane.showMessageDialog(null, "Se actualizo correctamente\n" + h.describir());
        } else {
            JOptionPane.showMessageDialog(null, "El precio debe ser mayor que 0, intentelo de nuevo");
        }
    }
}