package data;

import java.util.ArrayList;
import model.Tour;

/**
 * Clase que se encarga de almacenar los tours(rutas gastronómicas, paseos Lacustres y excursiones).
 */
public class GestorTours
{
    private ArrayList<Tour> tours;

    /**
     * Constructor de la clase GestorTours.
     */
    public GestorTours()
    {
        tours = new ArrayList<>();
    }

    /**
     * Método que agrega un tour a la lista.
     */
    public void agregarTour(Tour tour)
    {
        tours.add(tour);
    }

    /**
     * Método que agrega una colección de tours.
     */
    public void agregarTours(ArrayList<Tour> tours)
    {
        this.tours.addAll(tours);
    }

    /**
     * Método que muestra todos los tours registrados.
     */
    public void mostrarTours()
    {
        for(Tour tour : tours)
        {
            System.out.println(tour);
            System.out.println("----------------------");
        }
    }

    /**
     * Retorna la cantidad de tours registrados.
     */
    public int cantidadTours()
    {
        return tours.size();
    }
}
