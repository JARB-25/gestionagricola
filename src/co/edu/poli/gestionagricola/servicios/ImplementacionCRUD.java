package co.edu.poli.gestionagricola.servicios;

import co.edu.poli.gestionagricola.modelo.Producto;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class ImplementacionCRUD implements OperacionCRUD, OperacionArchivo {
    private final Producto[] lista = new Producto[50];

    public ImplementacionCRUD() {
        cargarDatosIniciales();
    }

    @Override
    public String crear(Producto producto) {
        if (producto == null) {
            return "Error: objeto vacio";
        }
        if (producto.getId() == null || producto.getId().trim().isEmpty()) {
            return "Error: el ID es obligatorio";
        }
        if (leer(producto.getId()) != null) {
            return "Error: ya existe un producto con ese ID";
        }

        for (int i = 0; i < lista.length; i++) {
            if (lista[i] == null) {
                lista[i] = producto;
                return "Producto creado correctamente";
            }
        }
        return "Error: inventario lleno";
    }

    @Override
    public Producto leer(String id) {
        for (Producto producto : lista) {
            if (producto != null && producto.getId().equalsIgnoreCase(id)) {
                return producto;
            }
        }
        return null;
    }

    @Override
    public String actualizar(String id, Producto productoActualizado) {
        for (int i = 0; i < lista.length; i++) {
            if (lista[i] != null && lista[i].getId().equalsIgnoreCase(id)) {
                lista[i] = productoActualizado;
                return "Producto actualizado correctamente";
            }
        }
        return "Producto no encontrado";
    }

    @Override
    public String eliminar(String id) {
        for (int i = 0; i < lista.length; i++) {
            if (lista[i] != null && lista[i].getId().equalsIgnoreCase(id)) {
                lista[i] = null;
                return "Producto eliminado correctamente";
            }
        }
        return "Producto no encontrado";
    }

    @Override
    public String serializar(Producto[] productos, String path, String name) {
        try {
            FileOutputStream archivo = new FileOutputStream(path + name);
            ObjectOutputStream salida = new ObjectOutputStream(archivo);
            salida.writeObject(productos);
            salida.close();
            archivo.close();
            return "Archivo guardado exitosamente";
        } catch (IOException e) {
            return "Error al serializar: " + e.getMessage();
        }
    }

    @Override
    public Producto[] deserializar(String path, String name) {
        Producto[] productosRecuperados = null;
        try {
            FileInputStream archivo = new FileInputStream(path + name);
            ObjectInputStream entrada = new ObjectInputStream(archivo);
            productosRecuperados = (Producto[]) entrada.readObject();
            entrada.close();
            archivo.close();

            limpiarMemoria();
            if (productosRecuperados != null) {
                for (int i = 0; i < lista.length && i < productosRecuperados.length; i++) {
                    lista[i] = productosRecuperados[i];
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error al deserializar: " + e.getMessage());
        }
        return productosRecuperados;
    }

    public Producto[] getLista() {
        return lista;
    }

    public int contarProductosActivos() {
        int contador = 0;
        for (Producto producto : lista) {
            if (producto != null) {
                contador++;
            }
        }
        return contador;
    }

    private void limpiarMemoria() {
        for (int i = 0; i < lista.length; i++) {
            lista[i] = null;
        }
    }

    private void cargarDatosIniciales() {
        lista[0] = new Producto("PROD-001", "Nitrato de amonio", "Fertilizante", 25.0, 35000, "2026-04-16");
        lista[1] = new Producto("PROD-002", "Abono organico", "Abono", 80.0, 18000, "2026-04-18");
        lista[2] = new Producto("PROD-003", "Control plagas X", "Insecticida", 12.5, 52000, "2026-04-19");
    }
}
