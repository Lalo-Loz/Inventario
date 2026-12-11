public class ArbolBinarioBusqueda {
    private Nodo raiz;

    public ArbolBinarioBusqueda() {
        this.raiz = null;
    }

    public void insertar(Producto nuevoProducto) {
        raiz = insertarRec(raiz, nuevoProducto);
    }

    private Nodo insertarRec(Nodo actual, Producto nuevoProducto) {
        if (actual == null) {
            System.out.println("Producto '" + nuevoProducto.nombre + "' registrado con éxito.");
            return new Nodo(nuevoProducto);
        }

        int comparacion = nuevoProducto.nombre.compareToIgnoreCase(actual.producto.nombre);

        if (comparacion < 0) {
            actual.izq = insertarRec(actual.izq, nuevoProducto);
        } else if (comparacion > 0) {
            actual.der = insertarRec(actual.der, nuevoProducto);
        } else {
            System.out.println("Error: El producto '" + nuevoProducto.nombre + "' ya existe en el inventario.");
        }

        return actual;
    }

    public Producto buscar(String nombreBuscado) {
        return buscarRec(raiz, nombreBuscado);
    }

    private Producto buscarRec(Nodo actual, String nombreBuscado) {
        if (actual == null) {
            return null;
        }

        int comparacion = nombreBuscado.compareToIgnoreCase(actual.producto.nombre);

        if (comparacion == 0) {
            return actual.producto;
        } else if (comparacion < 0) {
            return buscarRec(actual.izq, nombreBuscado);
        } else {
            return buscarRec(actual.der, nombreBuscado);
        }
    }

    public boolean eliminar(String nombreEliminar) {
        if (buscar(nombreEliminar) == null) {
            return false;
        }
        raiz = eliminarRec(raiz, nombreEliminar);
        return true;
    }

    private Nodo eliminarRec(Nodo actual, String nombreEliminar) {
        if (actual == null) {
            return null;
        }

        int comparacion = nombreEliminar.compareToIgnoreCase(actual.producto.nombre);

        if (comparacion < 0) {
            actual.izq = eliminarRec(actual.izq, nombreEliminar);
        } else if (comparacion > 0) {
            actual.der = eliminarRec(actual.der, nombreEliminar);
        } else {
            if (actual.izq == null && actual.der == null) {
                return null;
            }
            if (actual.izq == null) {
                return actual.der;
            }
            if (actual.der == null) {
                return actual.izq;
            }
            Nodo sucesor = obtenerMinimo(actual.der);
            actual.producto = sucesor.producto;
            actual.der = eliminarRec(actual.der, sucesor.producto.nombre);
        }
        return actual;
    }

    private Nodo obtenerMinimo(Nodo actual) {
        while (actual.izq != null) {
            actual = actual.izq;
        }
        return actual;
    }

    public void mostrarInOrder() {
        if (raiz == null) {
            System.out.println("El inventario está vacío.");
            return;
        }
        System.out.println("\n--- INVENTARIO ORDENADO (A - Z) ---");
        inOrderRec(raiz);
        System.out.println("-----------------------------------");
    }

    private void inOrderRec(Nodo actual) {
        if (actual != null) {
            inOrderRec(actual.izq);
            System.out.println(actual.producto);
            inOrderRec(actual.der);
        }
    }
}
