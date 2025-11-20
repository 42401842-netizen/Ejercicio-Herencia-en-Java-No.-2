/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testproducto;

/**
 *
 * @author xavis
 */
public class ProductoRefrigerado extends Producto{
    //declaración del campo específico
    private String codigoorganismo;
    
    // Constructor que recibe todos los atributos de la Superclase además de los específicos
    public ProductoRefrigerado(String claveproducto, String nombreproducto, String fechacaducidad, int numlote, double precioventa,
            String codigoorganismo){
        
        //Hereda los campos de la Superclase
        super(claveproducto, nombreproducto, fechacaducidad, numlote, precioventa);
        
        //Campos específicos
        this.codigoorganismo = codigoorganismo;
    }

    //Getters y Setters de los campos específicos
    public String getCodigoorganismo() {
        return codigoorganismo;
    }

    public void setCodigoorganismo(String codigoorganismo) {
        this.codigoorganismo = codigoorganismo;
    }
    
    // devuelve representación String del objeto Producto
    @Override
    public String toString() {
        return String.format("%s: %s %n %s: %s %n %s: %s %n %s: %d %n %s: %.2f %n %s: %s",
        "Clave del producto", getClaveproducto(),
        "Nombre del producto", getNombreproducto(),
        "Fecha de caducidad", getFechacaducidad(),
        "Número de lote", getNumlote(),
        "Precio de venta", getPrecioventa(),
        "Código del organismo de supervisión alimentaria", codigoorganismo);
    }
    
}
