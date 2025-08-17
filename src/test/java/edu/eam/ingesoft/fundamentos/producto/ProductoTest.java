package edu.eam.ingesoft.fundamentos.producto;

import edu.eam.ingesoft.fundamentos.producto.logica.Producto;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class ProductoTest {
    
    private Producto producto;
    
    @BeforeEach
    public void setUp() {
        producto = new Producto("Cuaderno A5", 5.00, "Basica", 12);
    }
    
    @Test
    public void testCalcularPrecioTotalCategoriaBasica() {
        double total = producto.calcularPrecioTotal(3);
        assertEquals(15.00, total, 0.01);
    }
    
    @Test
    public void testCalcularPrecioTotalCategoriaSilver() {
        Producto productoSilver = new Producto("Audífonos Lite", 20.00, "Silver", 15);
        double total = productoSilver.calcularPrecioTotal(10);
        assertEquals(180.50, total, 0.01);
    }
    
    @Test
    public void testCalcularPrecioTotalCategoriaGold() {
        Producto productoGold = new Producto("Mochila Pro", 45.00, "Gold", 30);
        double total = productoGold.calcularPrecioTotal(20);
        assertEquals(729.00, total, 0.01);
    }
    
    @Test
    public void testCalcularPrecioTotalCategoriaPlatinum() {
        Producto productoPlatinum = new Producto("Teclado Mecánico", 80.00, "Platinum", 15);
        double total = productoPlatinum.calcularPrecioTotal(10);
        assertEquals(646.00, total, 0.01);
    }
    
    @Test
    public void testVentaRechazadaPorFaltaDeStock() {
        Producto productoConPocoStock = new Producto("Mochila Pro", 45.00, "Gold", 18);
        double total = productoConPocoStock.calcularPrecioTotal(20);
        assertEquals(0.0, total, 0.01);
        assertFalse(productoConPocoStock.vender(20));
        assertEquals(18, productoConPocoStock.getStockDisponible());
    }
    
    @Test
    public void testVentaExitosa() {
        assertTrue(producto.vender(3));
        assertEquals(9, producto.getStockDisponible());
    }
    
    @Test
    public void testRecargarStock() {
        producto.recargarStock(6);
        assertEquals(18, producto.getStockDisponible());
    }
    
    @Test
    public void testSecuenciaDeOperaciones() {
        Producto memoriaUSB = new Producto("Memoria USB 64GB", 12.00, "Silver", 30);
        
        assertTrue(memoriaUSB.vender(12));
        assertEquals(18, memoriaUSB.getStockDisponible());
        
        assertTrue(memoriaUSB.vender(8));
        assertEquals(10, memoriaUSB.getStockDisponible());
        
        memoriaUSB.recargarStock(5);
        assertEquals(15, memoriaUSB.getStockDisponible());
        
        assertTrue(memoriaUSB.vender(15));
        assertEquals(0, memoriaUSB.getStockDisponible());
    }
    
    @Test
    public void testDescuentoPorCantidad() {
        Producto productoTest = new Producto("Test Product", 100.00, "Basica", 100);
        
        double total1a9 = productoTest.calcularPrecioTotal(5);
        assertEquals(500.00, total1a9, 0.01);
        
        double total10a19 = productoTest.calcularPrecioTotal(10);
        assertEquals(950.00, total10a19, 0.01);
        
        double total20a49 = productoTest.calcularPrecioTotal(20);
        assertEquals(1800.00, total20a49, 0.01);
        
        double total50mas = productoTest.calcularPrecioTotal(50);
        assertEquals(4250.00, total50mas, 0.01);
    }
    
    @Test
    public void testGettersYSetters() {
        producto.setNombre("Nuevo Nombre");
        assertEquals("Nuevo Nombre", producto.getNombre());
        
        producto.setPrecioUnitario(10.00);
        assertEquals(10.00, producto.getPrecioUnitario(), 0.01);
        
        producto.setCategoria("Gold");
        assertEquals("Gold", producto.getCategoria());
        
        producto.setStockDisponible(20);
        assertEquals(20, producto.getStockDisponible());
    }
    
    @Test
    public void testConstructor() {
        Producto nuevoProducto = new Producto("Laptop", 1000.00, "Platinum", 5);
        assertEquals("Laptop", nuevoProducto.getNombre());
        assertEquals(1000.00, nuevoProducto.getPrecioUnitario(), 0.01);
        assertEquals("Platinum", nuevoProducto.getCategoria());
        assertEquals(5, nuevoProducto.getStockDisponible());
    }
    
    @Test
    public void testCategoriaDesconocida() {
        Producto productoDesconocido = new Producto("Producto X", 50.00, "Desconocida", 10);
        double total = productoDesconocido.calcularPrecioTotal(5);
        assertEquals(250.00, total, 0.01);
    }
}