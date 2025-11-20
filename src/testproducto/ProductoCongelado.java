/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testproducto;

/**
 *
 * @author xavis
 */
public class ProductoCongelado extends Producto {
    
    //Declaración de campo específico
    private double temperaturaRecom; //Temperatura recomendada
    
    // Constructor que recibe todos los atributos de la Superclase además de los específicos
    public ProductoCongelado(String claveproducto, String nombreproducto, String fechacaducidad, int numlote, double precioventa,
            double temperaturaRecom){
        
        //Hereda los campos de la Superclase
        super(claveproducto, nombreproducto, fechacaducidad, numlote, precioventa);
        
        if ( temperaturaRecom > -18.0)
            throw new IllegalArgumentException(
                    "La temperatura recomendada debe ser <= -18.0");
        
        //Campos específicos
        this.temperaturaRecom = temperaturaRecom;
            
    }
    
    //Getter y setters del campo en específico

    public double getTemperaturaRecom() {
        return temperaturaRecom;
    }

    public void setTemperaturaRecom(double temperaturaRecom) {
        this.temperaturaRecom = temperaturaRecom;
    }
    
    // devuelve representación String del objeto Producto
    @Override
    public String toString() {
        return String.format("%s: %s %n %s: %s %n %s: %s %n %s: %d %n %s: %.2f %n %s: %.2f",
        "Clave del producto", getClaveproducto(),
        "Nombre del producto", getNombreproducto(),
        "Fecha de caducidad", getFechacaducidad(),
        "Número de lote", getNumlote(),
        "Precio de venta", getPrecioventa(),
        "La temperatura de congelación recomendada", temperaturaRecom);
    }
    
}
