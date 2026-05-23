package ferreteria.interfaz;

import ferreteria.modelo.Producto;
import ferreteria.modelo.ProductoNoPerecedero;
import ferreteria.modelo.ProductoPerecedero;
import ferreteria.negocio.InventarioService;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;


public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final InventarioService inventario = new InventarioService();
    public static void main(String[] args) {
        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    registrarProductoPerecedero();
                    pausar();
                    break;

                case 2:
                    registrarProductoNoPerecedero();
                    pausar();
                    break;

                case 3:
                    listarProductos();
                    pausar();
                    break;

                case 4:
                    buscarProducto();
                    pausar();
                    break;

                case 5:
                    actualizarStock();
                    pausar();
                    break;

                case 6:
                    eliminarProducto();
                    pausar();
                    break;

                case 7:
                    mostrarProductosBajoStock();
                    pausar();
                    break;

                case 8:
                    calcularValorInventario();
                    pausar();
                    break;

                case 9:
                    System.out.println("\nSaliendo del sistema...");
                    break;

                default:
                    System.out.println("\nError: opcion no valida.");
                    pausar();
                    break;
            }

        } while (opcion != 9);

        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n======================================");
        System.out.println("     SISTEMA DE INVENTARIO");
        System.out.println("======================================");
        System.out.println("1. Registrar producto perecedero");
        System.out.println("2. Registrar producto no perecedero");
        System.out.println("3. Listar productos");
        System.out.println("4. Buscar producto");
        System.out.println("5. Actualizar stock");
        System.out.println("6. Eliminar producto");
        System.out.println("7. Mostrar productos con bajo stock");
        System.out.println("8. Calcular valor total del inventario");
        System.out.println("9. Salir");
        System.out.println("======================================");
    }

    private static void registrarProductoPerecedero() {
        System.out.println("\n--- REGISTRAR PRODUCTO PERECEDERO ---");

        try {
            String codigo = leerTextoObligatorio("Codigo: ");
            String nombre = leerTextoObligatorio("Nombre: ");
            int cantidad = leerEnteroNoNegativo("Cantidad: ");
            double precio = leerDoublePositivo("Precio unitario: ");
            int stockMinimo = leerEnteroNoNegativo("Stock minimo: ");
            LocalDate fechaVencimiento = leerFecha("Fecha de vencimiento (YYYY-MM-DD): ");

            ProductoPerecedero producto = new ProductoPerecedero(
                    codigo,
                    nombre,
                    cantidad,
                    precio,
                    stockMinimo,
                    fechaVencimiento
            );

            boolean registrado = inventario.registrarProducto(producto);

            if (registrado) {
                System.out.println("\nProducto perecedero registrado correctamente.");
            } else {
                System.out.println("\nError: ya existe un producto con ese codigo.");
            }

        } catch (IllegalArgumentException e) {
            System.out.println("\nError: " + e.getMessage());
        }
    }

    private static void registrarProductoNoPerecedero() {
        System.out.println("\n--- REGISTRAR PRODUCTO NO PERECEDERO ---");

        try {
            String codigo = leerTextoObligatorio("Codigo: ");
            String nombre = leerTextoObligatorio("Nombre: ");
            int cantidad = leerEnteroNoNegativo("Cantidad: ");
            double precio = leerDoublePositivo("Precio unitario: ");
            int stockMinimo = leerEnteroNoNegativo("Stock minimo: ");
            String categoria = leerTextoObligatorio("Categoria: ");

            ProductoNoPerecedero producto = new ProductoNoPerecedero(
                    codigo,
                    nombre,
                    cantidad,
                    precio,
                    stockMinimo,
                    categoria
            );

            boolean registrado = inventario.registrarProducto(producto);

            if (registrado) {
                System.out.println("\nProducto no perecedero registrado correctamente.");
            } else {
                System.out.println("\nError: ya existe un producto con ese codigo.");
            }

        } catch (IllegalArgumentException e) {
            System.out.println("\nError: " + e.getMessage());
        }
    }

    private static void listarProductos() {
        System.out.println("\n--- LISTADO DE PRODUCTOS ---");

        List<Producto> productos = inventario.listarProductos();

        if (productos.isEmpty()) {
            System.out.println("No existen productos registrados.");
            return;
        }

        for (Producto producto : productos) {
            System.out.println("--------------------------------------");
            System.out.println(producto.mostrarInformacion());
        }

        System.out.println("--------------------------------------");
        System.out.println("Total de productos registrados: " + inventario.contarProductos());
    }

    private static void buscarProducto() {
        System.out.println("\n--- BUSCAR PRODUCTO ---");
        System.out.println("1. Buscar por codigo");
        System.out.println("2. Buscar por nombre");

        int opcion = leerEntero("Seleccione una opcion: ");

        if (opcion == 1) {
            buscarProductoPorCodigo();
        } else if (opcion == 2) {
            buscarProductoPorNombre();
        } else {
            System.out.println("Error: opcion no valida.");
        }
    }

    private static void buscarProductoPorCodigo() {
        String codigo = leerTextoObligatorio("Ingrese el codigo: ");

        Producto producto = inventario.buscarPorCodigo(codigo);

        if (producto == null) {
            System.out.println("\nNo se encontro ningun producto con ese codigo.");
        } else {
            System.out.println("\nProducto encontrado:");
            System.out.println("--------------------------------------");
            System.out.println(producto.mostrarInformacion());
        }
    }

    private static void buscarProductoPorNombre() {
        String nombre = leerTextoObligatorio("Ingrese el nombre o parte del nombre: ");

        List<Producto> encontrados = inventario.buscarPorNombre(nombre);

        if (encontrados.isEmpty()) {
            System.out.println("\nNo se encontraron productos con ese nombre.");
            return;
        }

        System.out.println("\nProductos encontrados:");

        for (Producto producto : encontrados) {
            System.out.println("--------------------------------------");
            System.out.println(producto.mostrarInformacion());
        }
    }

    private static void actualizarStock() {
        System.out.println("\n--- ACTUALIZAR STOCK ---");

        String codigo = leerTextoObligatorio("Ingrese el codigo del producto: ");
        int nuevaCantidad = leerEnteroNoNegativo("Ingrese la nueva cantidad: ");

        boolean actualizado = inventario.actualizarStock(codigo, nuevaCantidad);

        if (actualizado) {
            System.out.println("\nStock actualizado correctamente.");
        } else {
            System.out.println("\nError: no se encontro el producto o la cantidad no es valida.");
        }
    }

    private static void eliminarProducto() {
        System.out.println("\n--- ELIMINAR PRODUCTO ---");

        String codigo = leerTextoObligatorio("Ingrese el codigo del producto: ");

        Producto producto = inventario.buscarPorCodigo(codigo);

        if (producto == null) {
            System.out.println("\nNo se encontro ningun producto con ese codigo.");
            return;
        }

        System.out.println("\nProducto encontrado:");
        System.out.println(producto.mostrarInformacion());

        String confirmacion = leerTextoObligatorio("\nDesea eliminarlo? (S/N): ");

        if (confirmacion.equalsIgnoreCase("S")) {
            boolean eliminado = inventario.eliminarProducto(codigo);

            if (eliminado) {
                System.out.println("\nProducto eliminado correctamente.");
            } else {
                System.out.println("\nError al eliminar el producto.");
            }
        } else {
            System.out.println("\nEliminacion cancelada.");
        }
    }

    private static void mostrarProductosBajoStock() {
        System.out.println("\n--- PRODUCTOS CON BAJO STOCK ---");

        List<Producto> bajoStock = inventario.obtenerProductosBajoStock();

        if (bajoStock.isEmpty()) {
            System.out.println("No existen productos con bajo stock.");
            return;
        }

        for (Producto producto : bajoStock) {
            System.out.println("--------------------------------------");
            System.out.println(producto.mostrarInformacion());
        }
    }

    private static void calcularValorInventario() {
        System.out.println("\n--- VALOR TOTAL DEL INVENTARIO ---");

        double total = inventario.calcularValorTotalInventario();

        System.out.println("Valor total del inventario: $" + String.format("%.2f", total));
    }

    private static String leerTextoObligatorio(String mensaje) {
        String texto;

        do {
            System.out.print(mensaje);
            texto = scanner.nextLine().trim();

            if (texto.isEmpty()) {
                System.out.println("Error: este campo es obligatorio.");
            }

        } while (texto.isEmpty());

        return texto;
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                String entrada = scanner.nextLine().trim();

                if (entrada.isEmpty()) {
                    System.out.println("Error: este campo es obligatorio.");
                    continue;
                }

                return Integer.parseInt(entrada);

            } catch (NumberFormatException e) {
                System.out.println("Error: debe ingresar un numero entero.");
            }
        }
    }

    private static int leerEnteroNoNegativo(String mensaje) {
        while (true) {
            int numero = leerEntero(mensaje);

            if (numero >= 0) {
                return numero;
            }

            System.out.println("Error: el numero no puede ser negativo.");
        }
    }

    private static double leerDoublePositivo(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                String entrada = scanner.nextLine().trim();

                if (entrada.isEmpty()) {
                    System.out.println("Error: este campo es obligatorio.");
                    continue;
                }

                entrada = entrada.replace(",", ".");
                double numero = Double.parseDouble(entrada);

                if (numero > 0) {
                    return numero;
                }

                System.out.println("Error: el numero debe ser mayor a cero.");

            } catch (NumberFormatException e) {
                System.out.println("Error: debe ingresar un numero decimal valido.");
            }
        }
    }

    private static LocalDate leerFecha(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                String entrada = scanner.nextLine().trim();

                if (entrada.isEmpty()) {
                    System.out.println("Error: la fecha es obligatoria.");
                    continue;
                }

                return LocalDate.parse(entrada);

            } catch (DateTimeParseException e) {
                System.out.println("Error: formato de fecha incorrecto. Use YYYY-MM-DD.");
            }
        }
    }

    private static void pausar() {
        System.out.println("\nPresione ENTER para continuar...");
        scanner.nextLine();
    }
}
