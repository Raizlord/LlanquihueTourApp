package model;

/**
 * Clase que representa un tour de tipo gastronómico.
 */
public class RutaGastronomica extends Tour
{
   private String tipoComida;
   private String restaurante;

   /**
    * Constructor vacío de la clase RutaGastronomica.
    */
   public RutaGastronomica()
   {

   }

   public RutaGastronomica(int id, String nombre, String descripcion, double precio, int duracion, int cupos, String tipoComida, String restaurante)
   {
      super(id, nombre, descripcion, precio, duracion, cupos);
      this.tipoComida = tipoComida;
      this.restaurante = restaurante;
   }

   /**
    * Get y Set de las variables de la clase RutaGastronomica.
    */
   public String getTipoComida()
   {
      return tipoComida;
   }
   public void setTipoComida(String tipoComida)
   {
       this.tipoComida = tipoComida;
   }

   public String getRestaurante()
   {
       return restaurante;
   }
   public void setRestaurante(String restaurante)
   {
       this.restaurante = restaurante;
   }

   @Override
   public String obtenerTipo()
   {
       return "Ruta Gastronómica";
   }

   @Override
   public String toString()
   {
       return super.toString() +
               "\nTipo de comida: " + tipoComida +
               "\nRestaurante: " + restaurante;
   }
}
