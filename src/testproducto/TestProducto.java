/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package testproducto;

/**
 *
 * @author xavis
 */
public class TestProducto {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Prueba de la superclase
        Producto miProducto =
        new Producto("7432938", "abc", "23/10/2025", 1, 2500);

        // Imprimiendo los datos de prueba de la superclase
        System.out.println("Prueba de la superclase:\n" + miProducto.toString());
        
        // Prueba de la subclase ProductoFresco
        ProductoFresco productoFresco = new ProductoFresco(
        "2839283", "Tilapia", "19/11/2025", 1, 180.23, "20/11/2025", "China");

        // Imprimiendo los datos del producto Fresco
        System.out.println("\nDatos del producto fresco:\n" + productoFresco.toString());
        
        // Prueba de la subclase ProductoRefrigerado
        ProductoRefrigerado productoRefrigerado = new ProductoRefrigerado(
        "65949", "Yogurt", "13/08/2025", 2, 75.2, "código");

        // Imprimiendo los datos del producto Refrigerado
        System.out.println("\nDatos del producto Refrigerado:\n" + productoRefrigerado.toString());
        
        // Prueba de la subclase ProductoCongelado
        ProductoCongelado productoCongelado = new ProductoCongelado(
        "64101589", "Helado de fresa", "15/07/2025", 7, 180.7, -19.3);

        // Imprimiendo los datos del producto Congelado
        System.out.println("\nDatos del producto Congelado:\n" + productoCongelado.toString());
    }
    
}
