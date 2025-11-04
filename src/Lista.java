public class Lista {
    private Nodo cabeza;

    public Lista() {
        cabeza = null;
    }
    public void agregar(int valor) {
        Nodo nuevo = new Nodo(valor);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
    }
    public void dividirParesImpares(Lista listaPares, Lista listaImpares) {
        Nodo actual = cabeza;

        while (actual != null) {
            if (actual.valor % 2 == 0) {
                listaPares.agregar(actual.valor);
            } else {
                listaImpares.agregar(actual.valor);
            }
            actual = actual.siguiente;
        }
    }
    public void imprimir() {
        Nodo actual = cabeza;
        while (actual != null) {
            System.out.print(actual.valor + " -> ");
            actual = actual.siguiente;
        }
        System.out.println("null");
    }
}
