import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        int opc = 0, stock = 0;
        String nom = "";
        Producto productos[] = new Producto[10];
        productos[0] = new Producto("P123", "Teclado", 20, 10);
        productos[1] = new Producto("P234", "Raton", 30, 5);
        productos[2] = new Producto("P345", "Monitor", 40, 10);

        do {

            System.out.println("========Menu========" + "\n1. Listar productos\r\n" + //
                    "2. Añadir producto\r\n" + //
                    "3. Vender unidades\r\n" + //
                    "4. Reponer stock\r\n" + //
                    "5. Aplicar descuento\r\n" + //
                    "6. Valor total del inventario\r\n" + //
                    "0. Salir");
            opc = sc.nextInt();

            switch (opc) {
                case 0:
                    System.out.println("Adios :(");
                    break;
                case 1:
                    for (int i = 0; i < productos.length; i++) {
                        if (productos[i] != null) {
                            System.out.println(productos[i]);
                        }

                    }
                    break;
                case 2:
                    System.out.println("Cual es el codigo del producto ");
                    String cod = sc.next();
                    System.out.println("Cual es el nombre del producto ");
                    nom = sc.next();
                    System.out.println("Cual es el precio del producto ");
                    double preu = sc.nextInt();
                    System.out.println("Cual es el stock del producto ");
                    stock = sc.nextInt();
                    for (int i = 0; i < productos.length; i++) {

                        if (productos[i] == null) {
                            productos[i] = new Producto(cod, nom, preu, stock);
                            break;
                        }

                    }
                    break;
                case 3:
                    System.out.println("Cual es el nombre del producto ");
                    nom = sc.next();
                    System.out.println("Cual es la cantidad");
                    int cant = sc.nextInt();
                    for (int i = 0; i < productos.length; i++) {
                        if (productos[i].hayStock() == true) {
                            productos[i].vender(cant);
                        } else {
                            System.out.println("Producto no encontrado");
                        }
                    }

                    break;
                case 4:

                    break;
                case 5:

                    break;
                case 6:

                    break;

                default:
                    System.out.println("Error:Opcion Incorrecta");
                    break;
            }

        } while (opc != 0);
        // Producto producto = new Producto("P123", "Teclado", 20, 10);

        // System.out.println(producto);

        // producto.vender(3);

        // System.out.println(producto);
        // System.out.println(producto.calcularValorStock());

        // producto.vender(50);

        // System.out.println(producto);

        // producto.aplicarDescuento(25);

        // System.out.println(producto);
    }
}
