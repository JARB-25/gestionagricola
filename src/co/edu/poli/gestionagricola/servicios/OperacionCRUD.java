package co.edu.poli.gestionagricola.servicios;

import co.edu.poli.gestionagricola.modelo.Producto;

public interface OperacionCRUD {
    String crear(Producto producto);

    Producto leer(String id);

    String actualizar(String id, Producto productoActualizado);

    String eliminar(String id);
}
