package model;

/**
 * Clase que representa la dirección en donde vive una persona.
 */
public class Direccion
{
   private String calle;
   private int numero;
   private String ciudad;
   private String comuna;

   /**
    * Constructor vacío de la clase Direccion.
    */
   public Direccion()
   {

   }

   /**
    * Constructor de la clase Direccion.
    */
   public Direccion(String calle, int numero, String ciudad, String comuna)
   {
      this.calle = calle;
      this.numero = numero;
      this.ciudad = ciudad;
      this.comuna = comuna;
   }

   /**
    * Get y Set de las variables de la clase Direccion.
    */
   public String getCalle()
   {
      return calle;
   }
   public void setCalle(String calle)
   {
      this.calle = calle;
   }

   public int getNumero()
   {
      return numero;
   }
   public void setNumero(int numero)
   {
      this.numero = numero;
   }

   public String getCiudad()
   {
      return ciudad;
   }
   public void setCiudad(String ciudad)
   {
      this.ciudad = ciudad;
   }

   public String getComuna()
   {
      return comuna;
   }
   public void setComuna(String comuna)
   {
      this.comuna = comuna;
   }

   @Override
   public String toString()
   {
      return calle + " #" + numero +
              ", " + comuna +
              ", " + ciudad;
   }
}
