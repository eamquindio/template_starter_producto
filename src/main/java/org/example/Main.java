package org.example;

import edu.eam.ingesoft.fundamentos.producto.logica.Producto;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== PRUEBAS DEL SISTEMA DE PRODUCTOS ===\n");
        
        System.out.println("Situación 1: Cuaderno A5");
        Producto cuaderno = new Producto("Cuaderno A5", 5.00, "Basica", 12);
        probarVenta(cuaderno, 3);
        
        System.out.println("\nSituación 2: Audífonos Lite");
        Producto audifonos = new Producto("Audífonos Lite", 20.00, "Silver", 15);
        probarVenta(audifonos, 10);
        
        System.out.println("\nSituación 3: Mochila Pro (sin stock suficiente)");
        Producto mochila = new Producto("Mochila Pro", 45.00, "Gold", 18);
        probarVenta(mochila, 20);
        
        System.out.println("\nSituación 4: Teclado Mecánico (con recarga)");
        Producto teclado = new Producto("Teclado Mecánico", 80.00, "Platinum", 9);
        System.out.println("Stock inicial: " + teclado.getStockDisponible());
        teclado.recargarStock(6);
        System.out.println("Stock después de recarga: " + teclado.getStockDisponible());
        probarVenta(teclado, 10);
        
        System.out.println("\nSituación 5: Memoria USB (múltiples operaciones)");
        Producto memoria = new Producto("Memoria USB 64GB", 12.00, "Silver", 30);
        System.out.println("Stock inicial: " + memoria.getStockDisponible());
        
        probarVenta(memoria, 12);
        System.out.println("Stock después de primera venta: " + memoria.getStockDisponible());
        
        probarVenta(memoria, 8);
        System.out.println("Stock después de segunda venta: " + memoria.getStockDisponible());
        
        memoria.recargarStock(5);
        System.out.println("Stock después de recarga: " + memoria.getStockDisponible());
        
        probarVenta(memoria, 15);
        System.out.println("Stock final: " + memoria.getStockDisponible());
    }
    
    private static void probarVenta(Producto producto, int cantidad) {
        System.out.println("Producto: " + producto.getNombre());
        System.out.println("Precio unitario: $" + String.format("%.2f", producto.getPrecioUnitario()));
        System.out.println("Categoría: " + producto.getCategoria());
        System.out.println("Cantidad solicitada: " + cantidad);
        
        double total = producto.calcularPrecioTotal(cantidad);
        if (total > 0) {
            if (producto.vender(cantidad)) {
                System.out.println("Total: $" + String.format("%.2f", total));
                System.out.println("Venta exitosa!");
            }
        } else {
            System.out.println("Venta rechazada - Stock insuficiente");
        }
    }
}