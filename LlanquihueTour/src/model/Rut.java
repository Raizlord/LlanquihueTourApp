package model;

import exceptions.RutInvalidoException;

/**
 * Clase que representa el rut de una persona.
 */
public class Rut
{
    private String numero;

    /**
     * Constructor vacío de la clase Rut.
     */
    public Rut()
    {

    }

    /**
     * Constructor de la clase Rut con excepción.
     */
    public Rut(String numero) throws RutInvalidoException
    {
        validarRut(numero);
        this.numero = numero;
    }

    /**
     * Get y Set de las variables de la clase Rut.
     */
    public String getNumero()
    {
        return numero;
    }
    public void setNumero(String numero)
    {
        this.numero = numero;
    }

    @Override
    public String toString()
    {
        return numero;
    }

    /**
     * Método para validar que el rut ingresado tengo los caracteres correctos.
     */
    private void validarRut(String numero) throws RutInvalidoException
    {
        if(numero == null || numero.isEmpty())
        {
            throw new RutInvalidoException("No puede ingresar un RUT vacío.");
        }

        if(!numero.matches("\\d{7,8}-[0-9kK]"))
        {
            throw new RutInvalidoException("Formato de RUT inválido.");
        }
    }
}
