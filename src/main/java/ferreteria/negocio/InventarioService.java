package ferreteria.negocio;


import ferreteria.modelo.Producto;
import java.util.ArrayList;
import java.util.List;


public class InventarioService {

    private final ArrayList<Producto> productos;

    public InventarioService() {
        productos = new ArrayList<>();
    }

    /**
     * Registra un producto si no existe otro con el mismo codigo.
     */
    public boolean registrarProducto(Producto producto) {
        if (producto == null) {
            return false;
        }

        if (buscarPorCodigo(producto.getCodigo()) != null) {
            return false;
        }

        productos.add(producto);
        return true;
    }

    /**
     * Busca un producto por codigo.
     */
    public Producto buscarPorCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            return null;
        }

        for (Producto producto : productos) {
            if (producto.getCodigo().equalsIgnoreCase(codigo.trim())) {
                return producto;
            }
        }

        return null;
    }

    /**
     * Busca productos por nombre o parte del nombre.
     */
    public List<Producto> buscarPorNombre(String nombre) {
        ArrayList<Producto> encontrados = new ArrayList<>();

        if (nombre == null || nombre.trim().isEmpty()) {
            return encontrados;
        }

        String nombreBuscado = nombre.trim().toLowerCase();

        for (Producto producto : productos) {
            if (producto.getNombre().toLowerCase().contains(nombreBuscado)) {
                encontrados.add(producto);
            }
        }

        return encontrados;
    }

    /**
     * Devuelve una copia de la lista de productos.
     */
    public List<Producto> listarProductos() {
        return new ArrayList<>(productos);
    }

    /**
     * Actualiza la cantidad de un producto.
     */
    public boolean actualizarStock(String codigo, int nuevaCantidad) {
        if (nuevaCantidad < 0) {
            return false;
        }

        Producto producto = buscarPorCodigo(codigo);

        if (producto == null) {
            return false;
        }

        producto.setCantidad(nuevaCantidad);
        return true;
    }

    /**
     * Elimina un producto por codigo.
     */
    public boolean eliminarProducto(String codigo) {
        Producto producto = buscarPorCodigo(codigo);

        if (producto == null) {
            return false;
        }

        productos.remove(producto);
        return true;
    }

    /**
     * Devuelve los productos que tienen cantidad menor o igual al stock minimo.
     */
    public List<Producto> obtenerProductosBajoStock() {
        ArrayList<Producto> bajoStock = new ArrayList<>();

        for (Producto producto : productos) {
            if (producto.tieneBajoStock()) {
                bajoStock.add(producto);
            }
        }

        return bajoStock;
    }

    /**
     * Calcula el valor total de todos los productos del inventario.
     */
    public double calcularValorTotalInventario() {
        double total = 0;

        for (Producto producto : productos) {
            total += producto.calcularValorTotal();
        }

        return total;
    }

    /**
     * Verifica si el inventario esta vacio.
     */
    public boolean estaVacio() {
        return productos.isEmpty();
    }

    /**
     * Devuelve la cantidad de productos registrados.
     */
    public int contarProductos() {
        return productos.size();
    }
}
