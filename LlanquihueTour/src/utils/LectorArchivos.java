package utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.time.LocalDate;

import exceptions.RutInvalidoException;

import model.Cliente;
import model.Rut;
import model.Direccion;
import model.Tour;
import model.RutaGastronomica;
import model.PaseoLacustre;
import model.Excursion;
import model.Reserva;

/**
 * Clase que se encarga de los registros y convertir sus datos en objetos del sistema.
 */
public class LectorArchivos
{

    private ArrayList<String> leerLineas(String ruta)
    {
        ArrayList<String> lineas = new ArrayList<>();

        try(BufferedReader lector = new BufferedReader(new FileReader(ruta)))
        {
            String linea;

            while((linea = lector.readLine()) != null)
            {
                lineas.add(linea);
            }
        }
        catch(IOException e)
        {
            System.out.println("Error al leer archivo: " + e.getMessage());
        }

        return lineas;
    }

    /**
     * Método para leer los clientes ingresados.
     */
    public ArrayList<Cliente> leerClientes()
    {
        ArrayList<Cliente> clientes = new ArrayList<>();

        ArrayList<String> lineas = leerLineas("resources/clientes.txt");

        for(String linea : lineas)
        {
            if(linea.trim().isEmpty())
            {
                continue;
            }

            try
            {
                String[] datos = linea.split(";");

                if(datos.length != 11)
                {
                    System.out.println("Datos de cliente incompletos.");
                    continue;
                }

                Rut rut = new Rut(datos[2]);

                Direccion direccion = new Direccion(
                        datos[3],
                        Integer.parseInt(datos[4]),
                        datos[5],
                        datos[6]
                );

                Cliente cliente = new Cliente(
                        Integer.parseInt(datos[0]),
                        datos[1],
                        rut,
                        direccion,
                        datos[7],
                        datos[8],
                        Integer.parseInt(datos[9]),
                        Boolean.parseBoolean(datos[10])
                );

                clientes.add(cliente);
            }
            catch(RutInvalidoException | NumberFormatException e)
            {
                System.out.println("Error con cliente: " + e.getMessage());
            }
        }

        return clientes;
    }

    /**
     * Método para leer los tours ingresados.
     */
    public ArrayList<Tour> leerTours()
    {
        ArrayList<Tour> tours = new ArrayList<>();

        ArrayList<String> lineas = leerLineas("resources/tours.txt");

        for(String linea : lineas)
        {
            if(linea.trim().isEmpty())
            {
                continue;
            }

            String[] datos = linea.split(";");

            if(datos.length != 9)
            {
                System.out.println("Datos de tour incompletos.");
                continue;
            }

            try
            {
                String tipo = datos[0];

                Tour tour = null;

                switch(tipo)
                {
                    case "RutaGastronomica":

                        tour = new RutaGastronomica(
                                Integer.parseInt(datos[1]),
                                datos[2],
                                datos[3],
                                Double.parseDouble(datos[4]),
                                Integer.parseInt(datos[5]),
                                Integer.parseInt(datos[6]),
                                datos[7],
                                datos[8]
                        );

                        break;


                    case "PaseoLacustre":

                        tour = new PaseoLacustre(
                                Integer.parseInt(datos[1]),
                                datos[2],
                                datos[3],
                                Double.parseDouble(datos[4]),
                                Integer.parseInt(datos[5]),
                                Integer.parseInt(datos[6]),
                                datos[7],
                                datos[8]
                        );

                        break;


                    case "Excursion":

                        tour = new Excursion(
                                Integer.parseInt(datos[1]),
                                datos[2],
                                datos[3],
                                Double.parseDouble(datos[4]),
                                Integer.parseInt(datos[5]),
                                Integer.parseInt(datos[6]),
                                datos[7],
                                datos[8]
                        );

                        break;

                    default:

                        System.out.println("Tipo de tour desconocido: " + tipo);
                }

                if(tour != null)
                {
                    tours.add(tour);
                }

            }
            catch(NumberFormatException e)
            {
                System.out.println("Error en datos numéricos del tour.");
            }
        }

        return tours;
    }

    /**
     * Método para leer las reservas ingresadas.
     */
    public ArrayList<Reserva> leerReservas(ArrayList<Cliente> clientes, ArrayList<Tour> tours)
    {
        ArrayList<Reserva> reservas = new ArrayList<>();

        ArrayList<String> lineas = leerLineas("resources/reservas.txt");

        for(String linea : lineas)
        {
            if(linea.trim().isEmpty())
            {
                continue;
            }

            try
            {
                String[] datos = linea.split(";");

                if(datos.length != 5)
                {
                    System.out.println("Datos de reserva incompletos.");
                    continue;
                }

                int idReserva = Integer.parseInt(datos[0]);
                int idCliente = Integer.parseInt(datos[1]);
                int idTour = Integer.parseInt(datos[2]);

                LocalDate fecha = LocalDate.parse(datos[3]);

                int cantidadPersonas = Integer.parseInt(datos[4]);

                Cliente clienteEncontrado = null;
                Tour tourEncontrado = null;

                for(Cliente cliente : clientes)
                {
                    if(cliente.getIdCliente() == idCliente)
                    {
                        clienteEncontrado = cliente;
                        break;
                    }
                }

                for(Tour tour : tours)
                {
                    if(tour.getId() == idTour)
                    {
                        tourEncontrado = tour;
                        break;
                    }
                }

                if(clienteEncontrado != null && tourEncontrado != null)
                {
                    Reserva reserva = new Reserva(
                            idReserva,
                            clienteEncontrado,
                            tourEncontrado,
                            fecha,
                            cantidadPersonas
                    );

                    reservas.add(reserva);
                }
                else
                {
                    System.out.println("No se encontró el cliente o tour asociado.");
                }
            }
            catch(NumberFormatException e)
            {
                System.out.println("Error en datos numéricos de reserva.");
            }
        }

        return reservas;
    }
}
