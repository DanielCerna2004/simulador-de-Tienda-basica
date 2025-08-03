//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class Tienda {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Productos disponibles
        String[] productos = {"Manzana", "Pan", "Leche", "Huevos", "Café"};
        double[] precios = {0.50, 1.00, 1.20, 0.80, 2.50};
        int[] carrito = new int[productos.length];

        int opcion;

        do {
            System.out.println("\n--- MENÚ DE LA TIENDA ---");
            System.out.println("1. Ver productos");
            System.out.println("2. Agregar al carrito");
            System.out.println("3. Ver total a pagar");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("\nProductos disponibles:");
                    for (int i = 0; i < productos.length; i++) {
                        System.out.println(i + 1 + ". " + productos[i] + " - L " + precios[i]);
                    }
                    break;

                case 2:
                    System.out.println("\nIngrese el número del producto a agregar:");
                    int productoSeleccionado = scanner.nextInt();

                    if (productoSeleccionado >= 1 && productoSeleccionado <= productos.length) {
                        carrito[productoSeleccionado - 1]++;
                        System.out.println(productos[productoSeleccionado - 1] + " agregado al carrito.");
                    } else {
                        System.out.println("Producto no válido.");
                    }
                    break;

                case 3:
                    double total = 0;
                    System.out.println("\n--- CARRITO ---");
                    for (int i = 0; i < productos.length; i++) {
                        if (carrito[i] > 0) {
                            System.out.println(productos[i] + " x" + carrito[i] + " = L " + (carrito[i] * precios[i]));
                            total += carrito[i] * precios[i];
                        }
                    }
                    System.out.println("Total a pagar: L " + total);
                    break;

                case 4:
                    System.out.println("Gracias por visitar la tienda. ¡Hasta luego!");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 4);

        scanner.close();
    }
}