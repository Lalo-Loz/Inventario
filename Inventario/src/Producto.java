public class Producto {
    String nombre;
    int stock;
    double precio;

    public Producto(String nombre, int stock, double precio) {
        this.nombre = nombre;
        this.stock = stock;
        this.precio = precio;
    }

    @Override
    public String toString() {
        return String.format("Producto: %-15s | Stock: %-4d | Precio: $%.2f", nombre, stock, precio);
    }
}
