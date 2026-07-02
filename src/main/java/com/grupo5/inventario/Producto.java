package com.grupo5.inventario;

public class Producto {
    private String codigo;
    private String nombre;
    private int cantidad;
    private double precio;

    public Producto(String codigo, String nombre, int cantidad, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.precio = precio;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public double getValorTotal() {
        return cantidad * precio;
    }

    public String convertirARegistro() {
        return codigo + ";" + nombre + ";" + cantidad + ";" + precio;
    }

    public static Producto desdeRegistro(String registro) {
        String[] partes = registro.split(";", -1);
        if (partes.length != 4) {
            throw new IllegalArgumentException("Registro de producto invalido.");
        }

        String codigo = partes[0];
        String nombre = partes[1];
        int cantidad = Integer.parseInt(partes[2]);
        double precio = Double.parseDouble(partes[3]);
        return new Producto(codigo, nombre, cantidad, precio);
    }
}
