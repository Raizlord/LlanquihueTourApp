package model;

/**
 * Clase que representa a una persona.
 */
public abstract class Persona
{
   private String nombre;
   private Rut rut;
   private Direccion direccion;
   private String telefono;
   private String correo;

   /**
    * Constructor vacío de la clase Persona.
    */
   public Persona()
   {

   }

   /**
    * Constructor de la clase Persona.
    */
   public Persona(String nombre, Rut rut, Direccion direccion, String telefono, String correo)
   {
      this.nombre = nombre;
      this.rut = rut;
      this.direccion = direccion;
      this.telefono = telefono;
      this.correo = correo;
   }

   /**
    * Get y Set de las variables de la clase Persona.
    */
   public String getNombre()
   {
      return nombre;
   }
   public void setNombre(String nombre)
   {
      this.nombre = nombre;
   }

   public Rut getRut()
   {
      return rut;
   }
   public void setRut(Rut rut)
   {
      this.rut = rut;
   }

   public Direccion getDireccion()
   {
      return direccion;
   }
   public void setDireccion(Direccion direccion)
   {
      this.direccion = direccion;
   }

   public String getTelefono()
   {
      return telefono;
   }
   public void setTelefono(String telefono)
   {
      this.telefono = telefono;
   }

   public String getCorreo()
   {
      return correo;
   }
   public void setCorreo()
   {
      this.correo = correo;
   }

   @Override
   public String toString()
   {
      return "Nombre: " + nombre +
              "\nRut: " + rut +
              "\nDirección: " + direccion +
              "\nTeléfono: " + telefono +
              "\nCorreo: " + correo;
   }
}
