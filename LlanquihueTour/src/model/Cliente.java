package model;

import interfaces.Registrable;

/**
 * Clase que representa a una persona que es cliente de Llanquihue tour.
 */
public class Cliente extends Persona implements Registrable
{
   private int idCliente;
   private int puntos;
   private boolean clienteFrecuente;

   /**
    * Constructor vacío de la clase Cliente.
    */
   public Cliente()
   {

   }

   /**
    * Constructor de la clase Cliente.
    */
   public Cliente(int idCliente, String nombre, Rut rut, Direccion direccion, String telefono, String correo, int puntos, boolean clienteFrecuente)
   {
      super(nombre, rut, direccion, telefono, correo);
      this.idCliente = idCliente;
      this.puntos = puntos;
      this.clienteFrecuente = clienteFrecuente;
   }

   /**
    * Get y Set de las variables de la clase Cliente.
    */
   public int getPuntos()
   {
      return  puntos;
   }
   public void setPuntos(int puntos)
   {
      this.puntos = puntos;
   }

   public boolean isClienteFrecuente()
   {
      return clienteFrecuente;
   }
   public void setClienteFrecuente(boolean clienteFrecuente)
   {
      this.clienteFrecuente = clienteFrecuente;
   }

   public int getIdCliente()
   {
      return idCliente;
   }
   public void setIdCliente(int idCliente)
   {
      this.idCliente = idCliente;
   }

   @Override
   public String toString()
   {
      return "ID Cliente: " + idCliente +
              "\n" + super.toString() +
              "\nPuntos: " + puntos +
              "\nCliente frecuente: " + clienteFrecuente;
   }

   /**
    * Implementación de la interfaz Registrable.
    */
   @Override
   public void registrar()
   {
      System.out.println("Cliente registrado correctamente.");
   }

   @Override
   public String mostrarDatos()
   {
      return toString();
   }
}
