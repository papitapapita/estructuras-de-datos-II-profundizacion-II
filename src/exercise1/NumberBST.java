package exercise1;

/**
 * Árbol Binario de Búsqueda (BST) para almacenar y recuperar números enteros.
 * Permite insertar valores y recorrerlos en orden descendente (de mayor a
 * menor)
 * mediante un recorrido inverso (derecha → raíz → izquierda).
 */
public class NumberBST {

    /** Nodo raíz del árbol. */
    private NumberNode root;

    /**
     * Constructor que inicializa el árbol vacío.
     */
    public NumberBST() {
        this.root = null;
    }

    /**
     * Inserta un nuevo valor en el árbol binario de búsqueda.
     * Si el valor ya existe, no se inserta de nuevo.
     *
     * @param value El valor entero a insertar.
     */
    public void insert(int value) {
        root = insertRecursive(root, value);
    }

    /**
     * Método auxiliar recursivo para insertar un valor en el subárbol dado.
     *
     * @param node  El nodo raíz del subárbol actual.
     * @param value El valor a insertar.
     * @return El nodo raíz del subárbol actualizado.
     */
    private NumberNode insertRecursive(NumberNode node, int value) {
        if (node == null) {
            return new NumberNode(value);
        }
        if (value < node.value) {
            node.left = insertRecursive(node.left, value);
        } else if (value > node.value) {
            node.right = insertRecursive(node.right, value);
        }
        // Si value == node.value, no se inserta (no se permiten duplicados)
        return node;
    }

    /**
     * Imprime en pantalla todos los valores del árbol ordenados de mayor a menor,
     */
    public void printDescendingOrder() {
        reverseInOrder(root, true);
        System.out.println();
    }

    /**
     * Método auxiliar recursivo que recorre el árbol en orden inverso
     * e imprime cada valor directamente en pantalla.
     *
     * @param node    El nodo actual del recorrido.
     * @param isFirst true si aún no se ha impreso ningún valor.
     * @return false una vez que el primer valor ya fue impreso.
     */
    private boolean reverseInOrder(NumberNode node, boolean isFirst) {
        if (node == null) {
            return isFirst;
        }
        isFirst = reverseInOrder(node.right, isFirst);
        if (!isFirst) {
            System.out.print(" → ");
        }
        System.out.print(node.value);
        return reverseInOrder(node.left, false);
    }

    /**
     * Verifica si el árbol está vacío.
     *
     * @return true si el árbol no tiene nodos, false en caso contrario.
     */
    public boolean isEmpty() {
        return root == null;
    }

    /**
     * Imprime en pantalla la representación visual del árbol
     * (estructura jerárquica con indentación).
     */
    public void printTree() {
        printTreeRecursive(root, "", true);
    }

    /**
     * Método auxiliar recursivo para imprimir el árbol con indentación.
     *
     * @param node    El nodo actual.
     * @param indent  La cadena de indentación acumulada.
     * @param isRight Indica si el nodo es hijo derecho (para el prefijo visual).
     */
    private void printTreeRecursive(NumberNode node, String indent, boolean isRight) {
        if (node == null) {
            return;
        }
        System.out.println(indent + (isRight ? "└── " : "├── ") + node.value);
        String childIndent = indent + (isRight ? "    " : "│   ");
        printTreeRecursive(node.right, childIndent, false);
        printTreeRecursive(node.left, childIndent, true);
    }
}
