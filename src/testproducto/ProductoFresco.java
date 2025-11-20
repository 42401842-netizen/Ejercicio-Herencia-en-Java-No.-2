/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testproducto;

/**
 *
 * @author xavis
 */
public class ProductoFresco extends Producto {
    //Declaración de campos especifícos de ProductoFresco
    private String fechaenvasado; //Fecha de envasado
    private String lugarorigen;  //Lugar de origen
    
    // Constructor que recibe todos los atributos de la Superclase además de los específicos
    public ProductoFresco(String claveproducto, String nombreproducto, String fechacaducidad, int numlote, 
            double precioventa, String fechaenvasado, String lugarorigen){
        //Hereda los campos de la Superclase
        super(claveproducto, nombreproducto, fechacaducidad, numlote, precioventa);
        
        //Campos específicos
        this.fechaenvasado = fechaenvasado;
        this.lugarorigen = lugarorigen;
        
    }
    
    //Getters y Setters de los campos específicos
    
    public String getFechaenvasado() {
        return fechaenvasado;
    }

    public void setFechaenvasado(String fechaenvasado) {
        this.fechaenvasado = fechaenvasado;
    }

    public String getLugarorigen() {
        return lugarorigen;
    }

    public void setLugarorigen(String lugarorigen) {
        this.lugarorigen = lugarorigen;
    }
    
    // devuelve representación String del objeto Producto
    @Override
    public String toString() {
        return String.format("%s: %s %n %s: %s %n %s: %s %n %s: %d %n %s: %.2f %n %s: %s %n %s: %s",
        "Clave del producto", getClaveproducto(),
        "Nombre del producto", getNombreproducto(),
        "Fecha de caducidad", getFechacaducidad(),
        "Número de lote", getNumlote(),
        "Precio de venta", getPrecioventa(),
        "Fecha de envasado", fechaenvasado,
        "Lugar de origen", lugarorigen);
    }
       
}
