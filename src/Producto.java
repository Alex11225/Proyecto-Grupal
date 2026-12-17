public class Producto {
    private String codigo;
    private String nombre;
    private double precio;
    private int stock;

    public Producto(String codigo, String nombre, double precio, int stock) {
        this.codigo = codigo;
        if (nombre.isBlank() || nombre == null) {
            nombre = "Sin nombre";
        }
        this.nombre = nombre;
        if (precio < 0) {
            precio = 0.0;
        }
        setPrecio(precio);
        if (stock < 0) {
            stock = 0;
        }
        this.stock = stock;

    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public boolean setPrecio(double precio) {
        if (precio >= 0) {
            this.precio = precio;
            return true;
        }
        return false;
    }

    public boolean reponer(int cantidad) {
        if (cantidad > 0) {
            this.stock += cantidad;
            return true;
        }
        return false;
    }

    public boolean vender(int cantidad) {
        if (cantidad > 0 && cantidad <= this.stock) {
            this.stock -= cantidad;
            return true;
        }

        return false;
    }

    public boolean aplicarDescuento(double porcentaje) {
        if (porcentaje <= 100 && porcentaje >= 0) {
            double descuento = (this.precio * porcentaje) / 100;

            this.precio -= descuento;

            return true;
        }

        return false;
    }

    public boolean hayStock() {
        if (this.stock > 0) {
            return true;
        }
        return false;
    }

    public double calcularValorStock() {
        double precioStock;

        precioStock = this.precio * this.stock;
        return precioStock;
    }

    @Override
    public String toString() {
        return this.codigo + " - " + this.precio + "€ - " + this.stock + "uds.";
    }

}
