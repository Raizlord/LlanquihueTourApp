package app;

import java.util.ArrayList;

import data.GestorPersonas;
import data.GestorReservas;
import data.GestorTours;

import model.Cliente;
import model.Reserva;
import model.Tour;

import utils.LectorArchivos;

/**
 * Clase principal del programa Llanquihue tour.
 */
public class Main
{
    public static void main(String[] args)
    {

        // Se crea el lector de archivos.
        LectorArchivos lector = new LectorArchivos();

        // datos desde los archivos.
        ArrayList<Cliente> clientes = lector.leerClientes();
        ArrayList<Tour> tours = lector.leerTours();
        ArrayList<Reserva> reservas = lector.leerReservas(clientes, tours);

        // Crea los gestores.
        GestorPersonas gestorPersonas = new GestorPersonas();
        GestorTours gestorTours = new GestorTours();
        GestorReservas gestorReservas = new GestorReservas();

        // Carga los datos en los gestores.
        gestorPersonas.agregarPersonas(clientes);
        gestorTours.agregarTours(tours);
        gestorReservas.agregarReservas(reservas);

        // Muestra la información.
        System.out.println("===== CLIENTES =====");
        gestorPersonas.mostrarPersonas();

        System.out.println("\n===== TOURS =====");
        gestorTours.mostrarTours();

        System.out.println("\n===== RESERVAS =====");
        gestorReservas.mostrarReservas();

        // Resume los datos.
        System.out.println("\n===== RESUMEN =====");
        System.out.println("Clientes registrados: " + gestorPersonas.cantidadPersonas());
        System.out.println("Tours registrados: " + gestorTours.cantidadTours());
        System.out.println("Reservas registradas: " + gestorReservas.cantidadReservas());
    }
}
