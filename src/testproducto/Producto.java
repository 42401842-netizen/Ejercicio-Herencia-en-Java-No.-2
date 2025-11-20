/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testproducto;

/**Super clase Prodcto en el cual tiene 5 parámetros en común
 * de sus sub clases: ProductosFrescos, ProductosCongelados
 * y ProductosRefrigerados con sus métodos getters y setters.
 *
 * @author xavis
 */
public class Producto {
    //Declaración de campos generales de la Superclase
    private String claveproducto; //Clave del producto
    private String nombreproducto; //Nombre del producto
    private String fechacaducidad; //Fecha de caducidad
    private int numlote; // Numero de lote
    private double precioventa; //Precio de venta

    public Producto(String claveproducto, String nombreproducto, String fechacaducidad, int numlote, double precioventa) {
        
        // si precioventa no es válida, lanza excepción
        if ( precioventa <= 0.0)
            throw new IllegalArgumentException(
                    "El precio del producto deben ser > 0.0");
            
        this.claveproducto = claveproducto;
        this.nombreproducto = nombreproducto;
        this.fechacaducidad = fechacaducidad;
        this.numlote = numlote;
        this.precioventa = precioventa;
    }

    /**
     * @return the claveproducto
     */
    public String getClaveproducto() {
        return claveproducto;
    }

    /**
     * @param claveproducto the claveproducto to set
     */
    public void setClaveproducto(String claveproducto) {
        this.claveproducto = claveproducto;
    }

    /**
     * @return the nombreproducto
     */
    public String getNombreproducto() {
        return nombreproducto;
    }

    /**
     * @param nombreproducto the nombreproducto to set
     */
    public void setNombreproducto(String nombreproducto) {
        this.nombreproducto = nombreproducto;
    }

    /**
     * @return the fechacaducidad
     */
    public String getFechacaducidad() {
        return fechacaducidad;
    }

    /**
     * @param fechacaducidad the fechacaducidad to set
     */
    public void setFechacaducidad(String fechacaducidad) {
        this.fechacaducidad = fechacaducidad;
    }

    /**
     * @return the numlote
     */
    public int getNumlote() {
        return numlote;
    }

    /**
     * @param numlote the numlote to set
     */
    public void setNumlote(int numlote) {
        this.numlote = numlote;
    }

    /**
     * @return the precioventa
     */
    public double getPrecioventa() {
        return precioventa;
    }

    /**
     * @param precioventa the precioventa to set
     */
    public void setPrecioventa(double precioventa) {
        this.precioventa = precioventa;
    }
    
    // devuelve representación String del objeto Producto
    @Override
    public String toString() {
        return String.format("%s: %s %n %s: %s %n %s: %s %n %s: %d %n %s: %.2f ",
        "Clave del producto", claveproducto,
        "Nombre del producto", nombreproducto,
        "Fecha de caducidad", fechacaducidad,
        "Número de lote", numlote,
        "Precio de venta", precioventa);
    }
}
