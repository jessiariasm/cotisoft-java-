package view;

import dao.ProductoDAO;
import model.Producto;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final ProductoDAO productoDAO = new ProductoDAO();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        mostrarMenuPrincipal();
    }

    private static void mostrarMenuPrincipal() {
        int opcion;
        do {
            System.out.println("\n--- GESTIÓN DE PRODUCTOS ---");
            System.out.println("1. Crear producto");
            System.out.println("2. Listar productos");
            System.out.println("3. Buscar producto por ID");
            System.out.println("4. Actualizar producto");
            System.out.println("5. Eliminar producto");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            
            opcion = scanner.nextInt();
            scanner.nextLine();
            
            switch (opcion) {
                case 1 -> crearProducto();
                case 2 -> listarProductos();
                case 3 -> buscarProducto();
                case 4 -> actualizarProducto();
                case 5 -> eliminarProducto();
                case 0 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción inválida");
            }
        } while (opcion != 0);
    }

    private static void crearProducto() {
        System.out.println("\n--- NUEVO PRODUCTO ---");
        Producto producto = new Producto();
        
        System.out.print("Nombre: ");
        producto.setNombre(scanner.nextLine());
        
        System.out.print("Descripción: ");
        producto.setDescripcion(scanner.nextLine());
        
        System.out.print("Precio: ");
        producto.setPrecio(scanner.nextDouble());
        
        System.out.print("Stock: ");
        producto.setStock(scanner.nextInt());
        scanner.nextLine();
        
        System.out.print("Categoría: ");
        producto.setCategoria(scanner.nextLine());
        
        try {
            productoDAO.crearProducto(producto);
            System.out.println("Producto creado exitosamente!");
        } catch (Exception e) {
            System.err.println("Error al crear producto: " + e.getMessage());
        }
    }

    private static void listarProductos() {
        System.out.println("\n--- LISTADO DE PRODUCTOS ---");
        try {
            List<Producto> productos = productoDAO.listarProductos();
            if (productos.isEmpty()) {
                System.out.println("No hay productos registrados");
            } else {
                productos.forEach(System.out::println);
            }
        } catch (Exception e) {
            System.err.println("Error al listar productos: " + e.getMessage());
        }
    }

    private static void buscarProducto() {
        System.out.println("\n--- BUSCAR PRODUCTO ---");
        System.out.print("Ingrese ID del producto: ");
        int id = scanner.nextInt();
        
        try {
            Producto producto = productoDAO.buscarPorId(id);
            if (producto != null) {
                System.out.println(producto);
            } else {
                System.out.println("Producto no encontrado");
            }
        } catch (Exception e) {
            System.err.println("Error en la búsqueda: " + e.getMessage());
        }
    }

    private static void actualizarProducto() {
        System.out.println("\n--- ACTUALIZAR PRODUCTO ---");
        System.out.print("Ingrese ID del producto a actualizar: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        
        try {
            Producto producto = productoDAO.buscarPorId(id);
            if (producto == null) {
                System.out.println("Producto no encontrado");
                return;
            }
            
            System.out.println("Datos actuales:");
            System.out.println(producto);
            
            System.out.println("\nIngrese nuevos datos (deje vacío para mantener valor actual):");
            
            System.out.print("Nombre [" + producto.getNombre() + "]: ");
            String nombre = scanner.nextLine();
            if (!nombre.isEmpty()) producto.setNombre(nombre);
            
            System.out.print("Descripción [" + producto.getDescripcion() + "]: ");
            String descripcion = scanner.nextLine();
            if (!descripcion.isEmpty()) producto.setDescripcion(descripcion);
            
            System.out.print("Precio [" + producto.getPrecio() + "]: ");
            String precioStr = scanner.nextLine();
            if (!precioStr.isEmpty()) producto.setPrecio(Double.parseDouble(precioStr));
            
            System.out.print("Stock [" + producto.getStock() + "]: ");
            String stockStr = scanner.nextLine();
            if (!stockStr.isEmpty()) producto.setStock(Integer.parseInt(stockStr));
            
            System.out.print("Categoría [" + producto.getCategoria() + "]: ");
            String categoria = scanner.nextLine();
            if (!categoria.isEmpty()) producto.setCategoria(categoria);
            
            productoDAO.actualizarProducto(producto);
            System.out.println("Producto actualizado exitosamente!");
            
        } catch (Exception e) {
            System.err.println("Error al actualizar: " + e.getMessage());
        }
    }

    private static void eliminarProducto() {
        System.out.println("\n--- ELIMINAR PRODUCTO ---");
        System.out.print("Ingrese ID del producto a eliminar: ");
        int id = scanner.nextInt();
        
        try {
            Producto producto = productoDAO.buscarPorId(id);
            if (producto == null) {
                System.out.println("Producto no encontrado");
                return;
            }
            
            System.out.println("¿Está seguro de eliminar este producto? (s/n)");
            System.out.println(producto);
            
            if (scanner.next().equalsIgnoreCase("s")) {
                productoDAO.eliminarProducto(id);
                System.out.println("Producto eliminado exitosamente!");
            } else {
                System.out.println("Eliminación cancelada");
            }
        } catch (Exception e) {
            System.err.println("Error al eliminar: " + e.getMessage());
        }
    }
}