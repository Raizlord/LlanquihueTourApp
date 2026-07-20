package data;

import java.util.ArrayList;
import interfaces.Registrable;

/**
 * Clase que se encarga de almacenar clientes, guías turísticos y proveedores.
 */
public class GestorPersonas
{
    private ArrayList<Registrable> personas;

    /**
     * Constructor de la clase GestorPersonas.
     */
    public GestorPersonas()
    {
        personas = new ArrayList<>();
    }

    /**
     * Método que agrega una persona a la lista.
     */
    public void agregarPersona(Registrable persona)
    {
        personas.add(persona);
    }

    /**
     * Método que agrega una colección de personas registrables.
     */
    public void agregarPersonas(ArrayList<? extends Registrable> personas)
    {
        this.personas.addAll(personas);
    }

    /**
     * Método que muestra todas las personas registradas.
     */
    public void mostrarPersonas()
    {
        for(Registrable persona : personas)
        {
            System.out.println(persona.mostrarDatos());
            System.out.println("----------------------");
        }
    }

    /**
     * Retorna la cantidad de personas registradas.
     */
    public int cantidadPersonas()
    {
        return personas.size();
    }
}
