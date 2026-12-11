public class Nodo {
    Producto producto;
    Nodo izq;
    Nodo der;

    public Nodo(Producto producto) {
        this.producto = producto;
        this.izq = null;
        this.der = null;
    }
}
