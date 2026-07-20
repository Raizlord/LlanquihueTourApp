package model;

import interfaces.Registrable;

/**
 * Clase que representa un proveedor que trabaja con Llanquihue tour.
 */
public class Proveedor extends Persona implements Registrable
{
   private String empresa;
   private String servicio;

   /**
    * Constructor vacío de la clase Proveedor.
    */
   public Proveedor()
   {

   }

   /**
    * Constructor de la clase Proveedor.
    */
   public Proveedor(String nombre, Rut rut, Direccion direccion, String telefono, String correo, String empresa, String servicio)
   {
      super(nombre, rut, direccion, telefono, correo);
      this.empresa = empresa;
      this.servicio = servicio;
   }

   /**
    * Get y Set de las variables de la clase Proveedor.
    */
   public String getEmpresa()
   {
      return empresa;
   }
   public void setEmpresa(String empresa)
   {
      this.empresa = empresa;
   }

   public String getServicio()
   {
      return servicio;
   }
   public void setServicio(String servicio)
   {
      this.servicio = servicio;
   }

   @Override
   public String toString()
   {
      return super.toString() +
              "\nEmpresa: " + empresa +
              "\nServicio: " + servicio;
   }

   /**
    * Implementación de la interfaz Registrable.
    */
   @Override
   public void registrar()
   {
      System.out.println("Proveedor registrado correctamente.");
   }

   @Override
   public String mostrarDatos()
   {
      return toString();
   }
}
