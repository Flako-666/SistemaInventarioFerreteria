package ferreteria.modelo;
import java.time.LocalDate;

public class ProductoPerecedero extends Producto {

    private LocalDate fechaVencimiento;

    public ProductoPerecedero(String codigo, String nombre, int cantidad, double precio,
                              int stockMinimo, LocalDate fechaVencimiento) {
        super(codigo, nombre, cantidad, precio, stockMinimo);
        setFechaVencimiento(fechaVencimiento);
    }

    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(LocalDate fechaVencimiento) {
        if (fechaVencimiento == null) {
            throw new IllegalArgumentException("La fecha de vencimiento es obligatoria.");
        }
        this.fechaVencimiento = fechaVencimiento;
    }

    /**
     * Verifica si el producto ya esta vencido.
     */
    public boolean estaVencido() {
        return LocalDate.now().isAfter(fechaVencimiento);
    }

    /**
     * Devuelve un texto con el estado del producto.
     */
    public String obtenerEstadoVencimiento() {
        LocalDate hoy = LocalDate.now();

        if (hoy.isAfter(fechaVencimiento)) {
            return "Vencido";
        } else if (hoy.isEqual(fechaVencimiento)) {
            return "Vence hoy";
        } else {
            return "Vigente";
        }
    }

    /**
     * Sobrescribe el metodo de la clase padre.
     * Esto demuestra polimorfismo.
     */
    @Override
    public String mostrarInformacion() {
        return "Tipo: Producto Perecedero" +
                "\n" + informacionBase() +
                "\nFecha de vencimiento: " + fechaVencimiento +
                "\nEstado: " + obtenerEstadoVencimiento();
    }
}