package model;

/**
 * Clase que representa un tour en los lagos de la región.
 */
public class PaseoLacustre extends Tour
{
   private String lago;
   private String embarcacion;

   /**
    * Constructor vacío de la clase PaseoLacustre.
    */
   public PaseoLacustre()
   {

   }

   /**
    * Constructor de la clase PaseoLacustre.
    */
   public PaseoLacustre(int id, String nombre, String descripcion, double precio, int duracion, int cupos, String lago, String embarcacion)
   {
       super(id, nombre, descripcion, precio, duracion, cupos);
       this.lago = lago;
       this.embarcacion = embarcacion;
   }

   /**
    * Get y Set de la clase PaseoLacustre.
    */
   public String getLago()
   {
       return lago;
   }
   public void setLago(String lago)
   {
       this.lago = lago;
   }

   public String getEmbarcacion()
   {
       return embarcacion;
   }
   public void setEmbarcacion(String embarcacion)
   {
       this.embarcacion = embarcacion;
   }

   @Override
   public String obtenerTipo()
   {
       return "Paseo Lacustre";
   }

   @Override
   public String toString()
   {
       return super.toString() +
               "\nLago: " + lago +
               "\nEmbarcación: " + embarcacion;
   }
}
