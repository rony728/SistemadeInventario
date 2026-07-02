package com.grupo5.inventario;

import javax.swing.SwingUtilities;

public class Principal {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                InventarioFrame ventana = new InventarioFrame();
                ventana.setVisible(true);
            }
        });
    }
}
