package model;

import interfaces.Registrable;

/**
 * Clase que representa un guía turístico de Llanquihue tour.
 */
public class GuiaTuristico extends Persona implements Registrable
{
   private String especialidad;
   private int tiempoExperiencia;

   /**
    * Constructor vacío de la clase GuiaTuristico.
    */
   public GuiaTuristico()
   {

   }

   /**
    * Constructor de la clase GuiaTuristico.
    */
   public GuiaTuristico(String nombre, Rut rut, Direccion direccion, String telefono, String correo, String especialidad, int tiempoExperiencia)
   {
      super(nombre, rut, direccion, telefono, correo);
      this.especialidad = especialidad;
      this.tiempoExperiencia = tiempoExperiencia;
   }

   public String getEspecialidad()
   {
      return especialidad;
   }
   public void setEspecialidad(String especialidad)
   {
      this.especialidad = especialidad;
   }

   public int getTiempoExperiencia()
   {
      return tiempoExperiencia;
   }
   public void setTiempoExperiencia(int tiempoExperiencia)
   {
      this.tiempoExperiencia = tiempoExperiencia;
   }

   @Override
   public String toString()
   {
      return super.toString() +
              "\nEspecialidad: " + especialidad +
              "\nAños de experiencia: " + tiempoExperiencia;
   }

   /**
    * Implementación de la interfaz Registrable.
    */
   @Override
   public void registrar()
   {
      System.out.println("Guía turístico registrado correctamente.");
   }

   @Override
   public String mostrarDatos()
   {
      return toString();
   }
}
