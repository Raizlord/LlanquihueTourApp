package model;

/**
 * Clase que representa un tour.
 */
public abstract class Tour
{
   private int id;
   private String nombre;
   private String descripcion;
   private double precio;
   private int duracion;
   private int cupos;

   /**
    * Constructor vacío de la clase Tour.
    */
   public Tour()
   {

   }

   /**
    * Constructor de la clase Tour.
    */
   public Tour(int id, String nombre, String descripcion, double precio, int duracion, int cupos)
   {
      this.id = id;
      this.nombre = nombre;
      this.descripcion = descripcion;
      this.precio = precio;
      this.duracion = duracion;
      this.cupos = cupos;
   }

   /**
    * Get y Set de las variables de la clase Tour.
    */
   public int getId()
   {
      return id;
   }
   public void setId(int id)
   {
      this.id = id;
   }

   public String getNombre()
   {
      return nombre;
   }
   public void setNombre(String nombre)
   {
      this.nombre = nombre;
   }

   public String getDescripcion()
   {
      return descripcion;
   }
   public void setDescripcion(String descripcion)
   {
      this.descripcion = descripcion;
   }

   public double getPrecio()
   {
      return precio;
   }
   public void setPrecio(double precio)
   {
      this.precio = precio;
   }

   public int getDuracion()
   {
      return duracion;
   }
   public void setDuracion(int duracion)
   {
      this.duracion = duracion;
   }

   public int getCupos()
   {
      return  cupos;
   }
   public void setCupos(int cupos)
   {
      this.cupos = cupos;
   }

   /**
    * Método que implementa cada tipo de tour.
    */
   public abstract String obtenerTipo();

   @Override
   public String toString()
   {
      return "ID: " + id +
              "\nNombre: " + nombre +
              "\nDescripción: " + descripcion +
              "\nPrecio: $" + precio +
              "\nDuración: " + duracion + " horas" +
              "\nCupos disponibles: " + cupos;
   }
}
