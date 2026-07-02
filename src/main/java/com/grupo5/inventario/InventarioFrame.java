package com.grupo5.inventario;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.File;
import java.io.IOException;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class InventarioFrame extends JFrame {
    private final Inventario inventario;
    private final ArchivoInventario archivoInventario;
    private final File archivoDatos;

    private JTextField campoCodigo;
    private JTextField campoNombre;
    private JTextField campoCantidad;
    private JTextField campoPrecio;
    private JTable tablaProductos;
    private DefaultTableModel modeloTabla;

    public InventarioFrame() {
        inventario = new Inventario();
        archivoInventario = new ArchivoInventario();
        archivoDatos = new File("data/inventario.txt");

        configurarVentana();
        crearComponentes();
        cargarInventarioInicial();
    }

    private void configurarVentana() {
        setTitle("Grupo 5 - Sistema de Inventario");
        setSize(850, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private void crearComponentes() {
        setLayout(new BorderLayout(10, 10));
        add(crearPanelFormulario(), BorderLayout.NORTH);
        add(crearPanelTabla(), BorderLayout.CENTER);
        add(crearPanelBotones(), BorderLayout.SOUTH);
    }

    private JPanel crearPanelFormulario() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        campoCodigo = new JTextField(12);
        campoNombre = new JTextField(18);
        campoCantidad = new JTextField(8);
        campoPrecio = new JTextField(8);

        agregarCampo(panel, gbc, "Codigo:", campoCodigo, 0);
        agregarCampo(panel, gbc, "Nombre:", campoNombre, 1);
        agregarCampo(panel, gbc, "Cantidad:", campoCantidad, 2);
        agregarCampo(panel, gbc, "Precio:", campoPrecio, 3);

        return panel;
    }

    private void agregarCampo(JPanel panel, GridBagConstraints gbc, String texto, JTextField campo, int columna) {
        gbc.gridx = columna * 2;
        gbc.gridy = 0;
        gbc.weightx = 0;
        panel.add(new JLabel(texto), gbc);

        gbc.gridx = columna * 2 + 1;
        gbc.weightx = 1;
        panel.add(campo, gbc);
    }

    private JScrollPane crearPanelTabla() {
        String[] columnas = {"Codigo", "Nombre", "Cantidad", "Precio", "Valor total"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaProductos = new JTable(modeloTabla);
        tablaProductos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaProductos.getSelectionModel().addListSelectionListener(e -> cargarProductoSeleccionado());

        return new JScrollPane(tablaProductos);
    }

    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JButton botonAgregar = new JButton("Agregar producto");
        JButton botonActualizar = new JButton("Actualizar existencias");
        JButton botonBuscar = new JButton("Buscar producto");
        JButton botonGuardar = new JButton("Guardar inventario");
        JButton botonCargar = new JButton("Cargar archivo");
        JButton botonLimpiar = new JButton("Limpiar campos");

        botonAgregar.addActionListener(e -> agregarProducto());
        botonActualizar.addActionListener(e -> actualizarExistencias());
        botonBuscar.addActionListener(e -> buscarProducto());
        botonGuardar.addActionListener(e -> guardarInventario());
        botonCargar.addActionListener(e -> cargarInventarioDesdeArchivo());
        botonLimpiar.addActionListener(e -> limpiarCampos());

        panel.add(botonAgregar);
        panel.add(botonActualizar);
        panel.add(botonBuscar);
        panel.add(botonGuardar);
        panel.add(botonCargar);
        panel.add(botonLimpiar);

        return panel;
    }

    private void agregarProducto() {
        try {
            Producto producto = leerProductoDesdeCampos();
            if (inventario.agregarProducto(producto)) {
                actualizarTabla();
                limpiarCampos();
                mostrarMensaje("Producto agregado correctamente.");
            } else {
                mostrarError("Ya existe un producto con ese codigo.");
            }
        } catch (IllegalArgumentException ex) {
            mostrarError(ex.getMessage());
        }
    }

    private void actualizarExistencias() {
        String codigo = campoCodigo.getText().trim();
        if (codigo.isEmpty()) {
            mostrarError("Ingrese el codigo del producto.");
            return;
        }

        try {
            int cantidad = Integer.parseInt(campoCantidad.getText().trim());
            if (cantidad < 0) {
                mostrarError("La cantidad no puede ser negativa.");
                return;
            }

            if (inventario.actualizarExistencias(codigo, cantidad)) {
                actualizarTabla();
                mostrarMensaje("Existencias actualizadas correctamente.");
            } else {
                mostrarError("No se encontro un producto con ese codigo.");
            }
        } catch (NumberFormatException ex) {
            mostrarError("La cantidad debe ser un numero entero.");
        }
    }

    private void buscarProducto() {
        String codigo = campoCodigo.getText().trim();
        if (codigo.isEmpty()) {
            mostrarError("Ingrese el codigo que desea buscar.");
            return;
        }

        Producto producto = inventario.buscarProducto(codigo);
        if (producto == null) {
            mostrarError("Producto no encontrado.");
            return;
        }

        mostrarProductoEnCampos(producto);
        seleccionarProductoEnTabla(producto.getCodigo());
        mostrarMensaje("Producto encontrado: " + producto.getNombre());
    }

    private void guardarInventario() {
        try {
            File carpeta = archivoDatos.getParentFile();
            if (carpeta != null && !carpeta.exists()) {
                carpeta.mkdirs();
            }

            archivoInventario.guardarInventario(inventario, archivoDatos);
            mostrarMensaje("Inventario guardado en: " + archivoDatos.getPath());
        } catch (IOException ex) {
            mostrarError("No se pudo guardar el inventario: " + ex.getMessage());
        }
    }

    private void cargarInventarioInicial() {
        if (archivoDatos.exists()) {
            cargarInventarioDesdeArchivo();
        }
    }

    private void cargarInventarioDesdeArchivo() {
        try {
            inventario.reemplazarProductos(archivoInventario.cargarInventario(archivoDatos));
            actualizarTabla();
            mostrarMensaje("Inventario cargado desde: " + archivoDatos.getPath());
        } catch (IOException | IllegalArgumentException ex) {
            mostrarError("No se pudo cargar el inventario: " + ex.getMessage());
        }
    }

    private Producto leerProductoDesdeCampos() {
        String codigo = campoCodigo.getText().trim();
        String nombre = campoNombre.getText().trim();
        String cantidadTexto = campoCantidad.getText().trim();
        String precioTexto = campoPrecio.getText().trim();

        if (codigo.isEmpty() || nombre.isEmpty() || cantidadTexto.isEmpty() || precioTexto.isEmpty()) {
            throw new IllegalArgumentException("Complete todos los campos.");
        }

        int cantidad;
        double precio;
        try {
            cantidad = Integer.parseInt(cantidadTexto);
            precio = Double.parseDouble(precioTexto);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Cantidad y precio deben ser numericos.");
        }

        if (cantidad < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa.");
        }
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }

        return new Producto(codigo, nombre, cantidad, precio);
    }

    private void actualizarTabla() {
        modeloTabla.setRowCount(0);
        for (Producto producto : inventario.getProductos()) {
            modeloTabla.addRow(new Object[]{
                producto.getCodigo(),
                producto.getNombre(),
                producto.getCantidad(),
                String.format("%.2f", producto.getPrecio()),
                String.format("%.2f", producto.getValorTotal())
            });
        }
    }

    private void cargarProductoSeleccionado() {
        if (tablaProductos.getSelectedRow() < 0) {
            return;
        }

        String codigo = modeloTabla.getValueAt(tablaProductos.getSelectedRow(), 0).toString();
        Producto producto = inventario.buscarProducto(codigo);
        if (producto != null) {
            mostrarProductoEnCampos(producto);
        }
    }

    private void mostrarProductoEnCampos(Producto producto) {
        campoCodigo.setText(producto.getCodigo());
        campoNombre.setText(producto.getNombre());
        campoCantidad.setText(String.valueOf(producto.getCantidad()));
        campoPrecio.setText(String.valueOf(producto.getPrecio()));
    }

    private void seleccionarProductoEnTabla(String codigo) {
        for (int fila = 0; fila < modeloTabla.getRowCount(); fila++) {
            if (modeloTabla.getValueAt(fila, 0).toString().equalsIgnoreCase(codigo)) {
                tablaProductos.setRowSelectionInterval(fila, fila);
                tablaProductos.scrollRectToVisible(tablaProductos.getCellRect(fila, 0, true));
                return;
            }
        }
    }

    private void limpiarCampos() {
        campoCodigo.setText("");
        campoNombre.setText("");
        campoCantidad.setText("");
        campoPrecio.setText("");
        tablaProductos.clearSelection();
        campoCodigo.requestFocus();
    }

    private void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Sistema de Inventario", JOptionPane.INFORMATION_MESSAGE);
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
