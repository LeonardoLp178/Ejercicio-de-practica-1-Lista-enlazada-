public class App {
    public static void main(String[] args) throws Exception {
   Lista listaOriginal = new Lista();
        listaOriginal.agregar(1);
        listaOriginal.agregar(2);
        listaOriginal.agregar(3);
        listaOriginal.agregar(4);
        listaOriginal.agregar(5);

        Lista listaPares = new Lista();
        Lista listaImpares = new Lista();

        listaOriginal.dividirParesImpares(listaPares, listaImpares);
        System.out.println("Lista original:");
        listaOriginal.imprimir();
        System.out.println("Lista de pares:");
        listaPares.imprimir();
        System.out.println("Lista de impares:");
        listaImpares.imprimir();
    }
}