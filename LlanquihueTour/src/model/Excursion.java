package model;

/**
 * Clase que representa un tour de tipo excursión.
 */
public class Excursion extends Tour
{
   private String destino;
   private String dificultad;

    /**
     * Constructor vacío de la clase Excursion.
     */
   public Excursion()
   {

   }

   /**
    * Constructor de la clase Excursion.
    */
   public Excursion(int id, String nombre, String descripcion, double precio, int duracion, int cupos, String destino, String dificultad)
   {
       super(id, nombre, descripcion, precio, duracion, cupos);
       this.destino = destino;
       this.dificultad = dificultad;
   }

   public String getDestino()
   {
       return destino;
   }
   public void setDestino(String destino)
   {
       this.destino = destino;
   }

   public String getDificultad()
   {
       return dificultad;
   }
   public void setDificultad(String dificultad)
   {
       this.dificultad = dificultad;
   }

   @Override
   public String obtenerTipo()
   {
       return "Excursión";
   }

   @Override
   public String toString()
   {
       return super.toString() +
               "\nDestino: " + destino +
               "\nDificultad: " + dificultad;
   }
}
