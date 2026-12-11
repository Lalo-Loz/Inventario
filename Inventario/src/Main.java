import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArbolBinarioBusqueda inventario = new ArbolBinarioBusqueda();
        char opcion;

        do {
            System.out.println("\n=== CONTROL DE INVENTARIO (ABB) ===");
            System.out.println("a) Registrar / Insertar nuevo producto");
            System.out.println("b) Buscar producto por nombre");
            System.out.println("c) Dar de baja / Eliminar producto");
            System.out.println("d) Mostrar inventario completo (InOrder)");
            System.out.println("e) Salir");
            System.out.print("Elige una opción: ");

            String entrada = sc.nextLine().trim().toLowerCase();
            opcion = entrada.isEmpty() ? ' ' : entrada.charAt(0);

            switch (opcion) {
                case 'a':
                    System.out.print("Nombre del producto: ");
                    String nombre = sc.nextLine().trim();
                    System.out.print("Cantidad en stock: ");
                    int stock = Integer.parseInt(sc.nextLine().trim());
                    System.out.print("Precio unitario: ");
                    double precio = Double.parseDouble(sc.nextLine().trim());

                    inventario.insertar(new Producto(nombre, stock, precio));
                    break;

                case 'b':
                    System.out.print("Nombre del producto a buscar: ");
                    String buscarNombre = sc.nextLine().trim();
                    Producto encontrado = inventario.buscar(buscarNombre);
                    if (encontrado != null) {
                        System.out.println("Encontrado -> " + encontrado);
                    } else {
                        System.out.println("El producto '" + buscarNombre + "' no está en el inventario.");
                    }
                    break;

                case 'c':
                    System.out.print("Nombre del producto a eliminar: ");
                    String eliminarNombre = sc.nextLine().trim();
                    if (inventario.eliminar(eliminarNombre)) {
                        System.out.println("Producto '" + eliminarNombre + "' eliminado correctamente.");
                    } else {
                        System.out.println("No se encontró el producto '" + eliminarNombre + "'.");
                    }
                    break;

                case 'd':
                    inventario.mostrarInOrder();
                    break;

                case 'e':
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción no válida. Intenta de nuevo (a - e).");
            }
        } while (opcion != 'e');

        sc.close();
    }
}
