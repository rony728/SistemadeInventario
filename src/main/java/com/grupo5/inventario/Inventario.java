package com.grupo5.inventario;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Inventario {
    private final List<Producto> productos;

    public Inventario() {
        productos = new ArrayList<>();
    }

    public boolean agregarProducto(Producto producto) {
        if (buscarProducto(producto.getCodigo()) != null) {
            return false;
        }
        productos.add(producto);
        return true;
    }

    public boolean actualizarExistencias(String codigo, int nuevaCantidad) {
        Producto producto = buscarProducto(codigo);
        if (producto == null) {
            return false;
        }
        producto.setCantidad(nuevaCantidad);
        return true;
    }

    public Producto buscarProducto(String codigo) {
        for (Producto producto : productos) {
            if (producto.getCodigo().equalsIgnoreCase(codigo)) {
                return producto;
            }
        }
        return null;
    }

    public void reemplazarProductos(List<Producto> nuevosProductos) {
        productos.clear();
        productos.addAll(nuevosProductos);
    }

    public List<Producto> getProductos() {
        return Collections.unmodifiableList(productos);
    }
}
