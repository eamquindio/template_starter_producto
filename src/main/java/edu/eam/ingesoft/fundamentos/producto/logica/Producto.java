package edu.eam.ingesoft.fundamentos.producto.logica;

public class Producto {
    private String nombre;
    private double precioUnitario;
    private String categoria;
    private int stockDisponible;

    public Producto(String nombre, double precioUnitario, String categoria, int stockInicial) {
        this.nombre = nombre;
        this.precioUnitario = precioUnitario;
        this.categoria = categoria;
        this.stockDisponible = stockInicial;
    }

    public double calcularPrecioTotal(int cantidadSolicitada) {
        return 0;
    }

    private double aplicarDescuentoCategoria(double precio) {
        return 0;
    }

    private double obtenerPorcentajeDescuentoCategoria() {
        return 0;
    }

    private double aplicarDescuentoCantidad(double precio, int cantidad) {
        return 0;
    }

    private double calcularDescuentoPorCantidad(int cantidad) {
        return 0;
    }

    public boolean vender(int cantidad) {
        return false;
    }

    public void recargarStock(int cantidad) {

    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getStockDisponible() {
        return stockDisponible;
    }

    public void setStockDisponible(int stockDisponible) {
        this.stockDisponible = stockDisponible;
    }
}