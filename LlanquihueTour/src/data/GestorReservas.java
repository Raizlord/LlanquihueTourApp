package data;

import java.util.ArrayList;
import model.Reserva;

/**
 * Clase que se encarga de almacenar las reservas.
 */
public class GestorReservas
{
    private ArrayList<Reserva> reservas;

    /**
     * Constructor de la clase GestorReservas.
     */
    public GestorReservas()
    {
        reservas = new ArrayList<>();
    }

    /**
     * Método que agrega una reserva a la lista.
     */
    public void agregarReserva(Reserva reserva)
    {
        reservas.add(reserva);
    }

    /**
     * Método que agrega una colección de reservas.
     */
    public void agregarReservas(ArrayList<Reserva> reservas)
    {
        this.reservas.addAll(reservas);
    }

    /**
     * Método que muestra todas las reservas registradas.
     */
    public void mostrarReservas()
    {
        for(Reserva reserva : reservas)
        {
            System.out.println(reserva);
            System.out.println("----------------------");
        }
    }

    /**
     * Retorna la cantidad de reservas registradas.
     */
    public int cantidadReservas()
    {
        return reservas.size();
    }
}
