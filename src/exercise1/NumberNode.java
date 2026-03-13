package exercise1;

/**
 * Nodo del árbol binario de búsqueda para almacenar números enteros.
 * Cada nodo contiene un valor y referencias a sus hijos izquierdo y derecho.
 */
public class NumberNode {

    /** Valor entero almacenado en el nodo. */
    int value;

    /** Referencia al hijo izquierdo (valores menores). */
    NumberNode left;

    /** Referencia al hijo derecho (valores mayores). */
    NumberNode right;

    /**
     * Constructor que crea un nodo con el valor especificado.
     * Los hijos se inicializan en null.
     *
     * @param value El valor entero a almacenar en el nodo.
     */
    public NumberNode(int value) {
        this.value = value;
        this.left = null;
        this.right = null;
    }
}
