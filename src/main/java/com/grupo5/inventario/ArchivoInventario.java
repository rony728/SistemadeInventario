package com.grupo5.inventario;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ArchivoInventario {
    public void guardarInventario(Inventario inventario, File archivo) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(archivo))) {
            for (Producto producto : inventario.getProductos()) {
                writer.write(producto.convertirARegistro());
                writer.newLine();
            }
        }
    }

    public List<Producto> cargarInventario(File archivo) throws IOException {
        List<Producto> productos = new ArrayList<>();

        if (!archivo.exists()) {
            return productos;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    productos.add(Producto.desdeRegistro(linea));
                }
            }
        }

        return productos;
    }
}
