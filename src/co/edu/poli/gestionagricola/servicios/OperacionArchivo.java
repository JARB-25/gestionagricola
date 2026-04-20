package co.edu.poli.gestionagricola.servicios;

import co.edu.poli.gestionagricola.modelo.Producto;

public interface OperacionArchivo {
    String serializar(Producto[] productos, String path, String name);

    Producto[] deserializar(String path, String name);
}
