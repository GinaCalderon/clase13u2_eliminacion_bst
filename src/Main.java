/**
 * Plantilla base para probar los 3 casos de eliminación y el análisis de
 * balanceo en ArbolBST.
 */
public class Main {
    public static void main(String[] args) {
        ArbolBST arbol = new ArbolBST();
        int[] secuencia = { 50, 30, 70, 20, 40, 60, 80 };

        for (int numero : secuencia) {
            arbol.insertar(numero);
        }

        System.out.println("Inorden inicial: " + String.join(" -> ", arbol.recorridoInorden()));

        // TODO A: Eliminar el nodo hoja 20 y mostrar el recorrido Inorden resultante.
        arbol.eliminar(20);
        System.out.println("Despues de eliminar 20: " + String.join(" -> ", arbol.recorridoInorden()));

        // TODO B: Eliminar el nodo 30 (que ahora tiene un solo hijo) y luego el nodo 50
        // (dos hijos),
        // imprimiendo el recorrido Inorden tras cada operación y la nueva raíz.
        arbol.eliminar(30);
        System.out.println("Despues de eliminar 30: " + String.join(" -> ", arbol.recorridoInorden()));

        arbol.eliminar(50);
        System.out.println("Despues de eliminar 50: " + String.join(" -> ", arbol.recorridoInorden()));
        System.out.println("Nueva raiz: " + arbol.getRaiz().dato);

        // TODO C: Crear un segundo ArbolBST con la secuencia ordenada {10, 20, 30, 40,
        // 50},
        // imprimir su altura, factor de equilibrio de la raíz y el resultado de
        // estaBalanceado().
        ArbolBST degenerado = new ArbolBST();
        int[] ordenados = { 10, 20, 30, 40, 50 };

        for (int numero : ordenados) {
            degenerado.insertar(numero);
        }

        System.out.println("\nArbol degenerado:");
        System.out.println("Altura: " + degenerado.calcularAltura());
        System.out.println("Factor de equilibrio de la raiz: "
                + degenerado.calcularFactorEquilibrio(degenerado.getRaiz()));
        System.out.println("Esta balanceado: " + degenerado.estaBalanceado());

        System.out.println("\nArbol principal:");
        System.out.println("Altura: " + arbol.calcularAltura());
        System.out.println("Esta balanceado: " + arbol.estaBalanceado());
    }
}
