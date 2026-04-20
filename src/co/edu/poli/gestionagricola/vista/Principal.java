package co.edu.poli.gestionagricola.vista;

import co.edu.poli.gestionagricola.modelo.Producto;
import co.edu.poli.gestionagricola.servicios.ImplementacionCRUD;
import java.io.File;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        ImplementacionCRUD crud = new ImplementacionCRUD();
        Scanner sc = new Scanner(System.in);
        String path = "./data/";
        String name = "persistencia_productos.dat";
        File carpetaData = new File(path);
        if (!carpetaData.exists()) {
            carpetaData.mkdirs();
        }
        int opcion = 0;

        do {
            System.out.println("\n********** GESTION AGRICOLA **********");
            System.out.println("1. Crear producto");
            System.out.println("2. Leer producto por ID");
            System.out.println("3. Actualizar producto por ID");
            System.out.println("4. Eliminar producto por ID");
            System.out.println("5. Listar inventario actual");
            System.out.println("6. Serializar inventario");
            System.out.println("7. Deserializar inventario");
            System.out.println("8. Salir");
            System.out.print("Seleccione una opcion: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());
                switch (opcion) {
                    case 1:
                        Producto nuevo = capturarProducto(sc, null);
                        System.out.println(crud.crear(nuevo));
                        break;
                    case 2:
                        System.out.print("ID a buscar: ");
                        String idBuscar = sc.nextLine().trim();
                        Producto encontrado = crud.leer(idBuscar);
                        System.out.println(encontrado != null ? encontrado : "Producto no encontrado.");
                        break;
                    case 3:
                        System.out.print("ID a actualizar: ");
                        String idActualizar = sc.nextLine().trim();
                        Producto actual = crud.leer(idActualizar);
                        if (actual == null) {
                            System.out.println("Producto no encontrado.");
                            break;
                        }
                        Producto actualizado = capturarProducto(sc, idActualizar);
                        System.out.println(crud.actualizar(idActualizar, actualizado));
                        break;
                    case 4:
                        System.out.print("ID a eliminar: ");
                        String idEliminar = sc.nextLine().trim();
                        System.out.println(crud.eliminar(idEliminar));
                        break;
                    case 5:
                        listarProductos(crud.getLista(), crud.contarProductosActivos());
                        break;
                    case 6:
                        System.out.println(crud.serializar(crud.getLista(), path, name));
                        break;
                    case 7:
                        Producto[] recuperados = crud.deserializar(path, name);
                        if (recuperados != null) {
                            System.out.println("Datos cargados exitosamente.");
                            listarProductos(crud.getLista(), crud.contarProductosActivos());
                        }
                        break;
                    case 8:
                        System.out.println("Saliendo...");
                        break;
                    default:
                        System.out.println("Opcion invalida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: ingrese un numero valido.");
            }
        } while (opcion != 8);

        sc.close();
    }

    private static Producto capturarProducto(Scanner sc, String idFijo) {
        String id = idFijo;
        if (id == null) {
            System.out.print("ID: ");
            id = sc.nextLine().trim();
        } else {
            System.out.println("Actualizando producto con ID: " + id);
        }

        System.out.print("Nombre: ");
        String nombre = sc.nextLine().trim();

        System.out.print("Tipo: ");
        String tipo = sc.nextLine().trim();

        double cantidad = leerDouble(sc, "Cantidad: ");
        double precio = leerDouble(sc, "Precio: ");

        System.out.print("Fecha de registro (YYYY-MM-DD): ");
        String fecha = sc.nextLine().trim();

        return new Producto(id, nombre, tipo, cantidad, precio, fecha);
    }

    private static double leerDouble(Scanner sc, String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Valor invalido. Intente de nuevo.");
            }
        }
    }

    private static void listarProductos(Producto[] productos, int totalActivos) {
        System.out.println("--- Inventario actual (" + totalActivos + " productos) ---");
        boolean hayDatos = false;
        for (Producto producto : productos) {
            if (producto != null) {
                System.out.println(producto);
                hayDatos = true;
            }
        }
        if (!hayDatos) {
            System.out.println("No hay productos registrados.");
        }
    }
}
