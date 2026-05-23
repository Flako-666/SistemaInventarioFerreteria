package ferreteria.modelo;

public class ProductoNoPerecedero extends Producto {

    private String categoria;

    public ProductoNoPerecedero(String codigo, String nombre, int cantidad, double precio,
                                int stockMinimo, String categoria) {
        super(codigo, nombre, cantidad, precio, stockMinimo);
        setCategoria(categoria);
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        if (categoria == null || categoria.trim().isEmpty()) {
            throw new IllegalArgumentException("La categoria es obligatoria.");
        }
        this.categoria = categoria.trim();
    }

    /**
     * Sobrescribe el metodo de la clase padre.
     * Esto demuestra polimorfismo.
     */
    @Override
    public String mostrarInformacion() {
        return "Tipo: Producto No Perecedero" +
                "\n" + informacionBase() +
                "\nCategoria: " + categoria;
    }
}