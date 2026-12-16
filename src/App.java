public class App {
    public static void main(String[] args) throws Exception {
        Producto producto = new Producto("P123", "Teclado", 20, 10);

        System.out.println(producto);

        producto.vender(3);

        System.out.println(producto);
        System.out.println(producto.calcularValorStock());

        producto.vender(50);

        System.out.println(producto);

        producto.aplicarDescuento(25);

        System.out.println(producto);
    }
}
