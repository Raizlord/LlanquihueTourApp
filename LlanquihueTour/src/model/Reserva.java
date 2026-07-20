package model;

import interfaces.Registrable;
import java.time.LocalDate;

/**
 * Clase que representa la reserva de un cliente.
 */
public class Reserva implements Registrable
{
    private int idReserva;
    private Cliente cliente;
    private Tour tour;
    private LocalDate fecha;
    private int cantidadPersonas;
    private String estado;

    /**
     * Constructor vacío de la clase Reserva.
     */
    public Reserva()
    {

    }

    /**
     * Constructor de la clase Reserva.
     */
    public Reserva(int idReserva, Cliente cliente, Tour tour, LocalDate fecha, int cantidadPersonas)
    {
        this.idReserva = idReserva;
        this.cliente = cliente;
        this.tour = tour;
        this.fecha = fecha;
        this.cantidadPersonas = cantidadPersonas;
        this.estado = "Pendiente";
    }

    /**
     * Get y Set de las variables de la clase Reserva.
     */
    public int getIdReserva()
    {
        return idReserva;
    }

    public Cliente getCliente()
    {
        return cliente;
    }

    public Tour getTour()
    {
        return tour;
    }

    public LocalDate getFecha()
    {
        return fecha;
    }
    public void setFecha(LocalDate fecha)
    {
        this.fecha = fecha;
    }

    public int getCantidadPersonas()
    {
        return cantidadPersonas;
    }
    public void setCantidadPersonas(int cantidadPersonas)
    {
        this.cantidadPersonas = cantidadPersonas;
    }

    public String getEstado()
    {
        return estado;
    }

    /**
     * Métodos que cambian el estado de una reserva.
     */
    public void confirmarReserva()
    {
        estado = "Confirmada";
    }
    public void cancelarReserva()
    {
        estado = "Cancelada";
    }

    @Override
    public String toString()
    {
        return "Reserva Nº: " + idReserva +
                "\nCliente: " + cliente.getNombre() +
                "\nTour: " + tour.getNombre() +
                "\nFecha: " + fecha +
                "\nCantidad personas: " + cantidadPersonas +
                "\nEstado: " + estado;
    }

    /**
     * Implementación de la interfaz Registrable.
     */
    @Override
    public void registrar()
    {
        System.out.println("Reserva registrada correctamente.");
    }

    @Override
    public String mostrarDatos()
    {
        return toString();
    }
}
