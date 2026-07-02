# Grupo 5 - Sistema de Inventario

Proyecto Java con Maven e interfaz grafica `JFrame` para administrar productos de inventario usando archivos.

## Clases principales

- `Producto`: representa un producto con codigo, nombre, cantidad y precio.
- `Inventario`: administra la lista de productos, agrega, busca y actualiza existencias.
- `ArchivoInventario`: guarda y carga el inventario desde un archivo de texto.
- `Principal`: inicia la aplicacion grafica.
- `InventarioFrame`: contiene la ventana `JFrame`, formulario, tabla y botones.

## Como usar en NetBeans

1. Abrir Apache NetBeans.
2. Seleccionar `File > Open Project`.
3. Elegir la carpeta `SistemaInventarioMaven`.
4. Ejecutar el proyecto.

## Explicacion solicitada

### Como se agregan productos

El usuario escribe el codigo, nombre, cantidad y precio en los campos del formulario. Al presionar `Agregar producto`, la ventana crea un objeto `Producto` y lo envia a la clase `Inventario`. Antes de agregarlo, `Inventario` verifica que no exista otro producto con el mismo codigo.

### Como se actualizan existencias

El usuario escribe o selecciona el codigo del producto y coloca la nueva cantidad. Al presionar `Actualizar existencias`, el metodo `actualizarExistencias` de `Inventario` busca el producto por codigo y cambia su cantidad.

### Como se busca un producto

El usuario escribe el codigo y presiona `Buscar producto`. La clase `Inventario` recorre la lista de productos y compara los codigos. Si lo encuentra, sus datos aparecen en los campos y se selecciona en la tabla.

### Como se guarda el inventario en archivo

Al presionar `Guardar inventario`, la clase `ArchivoInventario` recorre todos los productos y escribe cada uno en `data/inventario.txt` usando el formato:

```text
codigo;nombre;cantidad;precio
```

Cuando se abre la aplicacion, si ese archivo ya existe, el sistema puede cargar los productos guardados anteriormente.
