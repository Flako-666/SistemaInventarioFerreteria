package ferreteria.modelo;

    public abstract class Producto {

        private String codigo;
        private String nombre;
        private int cantidad;
        private double precio;
        private int stockMinimo;

        public Producto(String codigo, String nombre, int cantidad, double precio, int stockMinimo) {
            setCodigo(codigo);
            setNombre(nombre);
            setCantidad(cantidad);
            setPrecio(precio);
            setStockMinimo(stockMinimo);
        }

        public String getCodigo() {
            return codigo;
        }

        public void setCodigo(String codigo) {
            validarTexto(codigo, "codigo");
            this.codigo = codigo.trim().toUpperCase();
        }

        public String getNombre() {
            return nombre;
        }

        public void setNombre(String nombre) {
            validarTexto(nombre, "nombre");
            this.nombre = nombre.trim();
        }

        public int getCantidad() {
            return cantidad;
        }

        public void setCantidad(int cantidad) {
            if (cantidad < 0) {
                throw new IllegalArgumentException("La cantidad no puede ser negativa.");
            }
            this.cantidad = cantidad;
        }

        public double getPrecio() {
            return precio;
        }

        public void setPrecio(double precio) {
            if (precio <= 0) {
                throw new IllegalArgumentException("El precio debe ser mayor a cero.");
            }
            this.precio = precio;
        }

        public int getStockMinimo() {
            return stockMinimo;
        }

        public void setStockMinimo(int stockMinimo) {
            if (stockMinimo < 0) {
                throw new IllegalArgumentException("El stock minimo no puede ser negativo.");
            }
            this.stockMinimo = stockMinimo;
        }

        /**
         * Calcula el valor total del producto en inventario.
         * Formula: cantidad * precio
         */
        public double calcularValorTotal() {
            return cantidad * precio;
        }

        /**
         * Verifica si el producto esta en bajo stock.
         */
        public boolean tieneBajoStock() {
            return cantidad <= stockMinimo;
        }

        /**
         * Metodo protegido que contiene la informacion comun de cualquier producto.
         * Las clases hijas lo reutilizan.
         */
        protected String informacionBase() {
            return "Codigo: " + codigo +
                    "\nNombre: " + nombre +
                    "\nCantidad: " + cantidad +
                    "\nPrecio unitario: $" + String.format("%.2f", precio) +
                    "\nStock minimo: " + stockMinimo +
                    "\nValor total: $" + String.format("%.2f", calcularValorTotal()) +
                    "\nBajo stock: " + (tieneBajoStock() ? "Si" : "No");
        }

        /**
         * Metodo abstracto para aplicar polimorfismo.
         * Cada tipo de producto mostrara su informacion de manera diferente.
         */
        public abstract String mostrarInformacion();

        private void validarTexto(String texto, String campo) {
            if (texto == null || texto.trim().isEmpty()) {
                throw new IllegalArgumentException("El campo " + campo + " es obligatorio.");
            }
        }
    }