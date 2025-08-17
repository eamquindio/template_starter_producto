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
        if (cantidadSolicitada > stockDisponible) {
            return 0.0;
        }

        double precioConDescuentoCategoria = aplicarDescuentoCategoria(precioUnitario);
        double precioConAmbosDescuentos = aplicarDescuentoCantidad(precioConDescuentoCategoria, cantidadSolicitada);
        
        return Math.round(precioConAmbosDescuentos * cantidadSolicitada * 100.0) / 100.0;
    }

    private double aplicarDescuentoCategoria(double precio) {
        double porcentajeDescuento = obtenerPorcentajeDescuentoCategoria();
        return precio * (1 - porcentajeDescuento / 100);
    }

    private double obtenerPorcentajeDescuentoCategoria() {
        switch (categoria.toLowerCase()) {
            case "basica":
                return 0.0;
            case "silver":
                return 5.0;
            case "gold":
                return 10.0;
            case "platinum":
                return 15.0;
            default:
                return 0.0;
        }
    }

    private double aplicarDescuentoCantidad(double precio, int cantidad) {
        double porcentajeDescuento = calcularDescuentoPorCantidad(cantidad);
        return precio * (1 - porcentajeDescuento / 100);
    }

    private double calcularDescuentoPorCantidad(int cantidad) {
        if (cantidad >= 50) {
            return 15.0;
        } else if (cantidad >= 20) {
            return 10.0;
        } else if (cantidad >= 10) {
            return 5.0;
        } else {
            return 0.0;
        }
    }

    public boolean vender(int cantidad) {
        if (cantidad <= stockDisponible) {
            stockDisponible -= cantidad;
            return true;
        }
        return false;
    }

    public void recargarStock(int cantidad) {
        stockDisponible += cantidad;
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