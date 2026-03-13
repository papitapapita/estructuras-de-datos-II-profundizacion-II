package exercise2;

/**
 * Nodo del árbol binario de búsqueda para almacenar palabras y su frecuencia.
 * Las palabras se almacenan en minúsculas para evitar duplicados por capitalización.
 * La clave de comparación en el BST es la palabra en orden alfabético.
 */
public class WordNode {

    /** Palabra almacenada en el nodo (en minúsculas). */
    String word;

    /** Número de veces que la palabra aparece en la frase. */
    int frequency;

    /** Referencia al hijo izquierdo (palabras menores alfabéticamente). */
    WordNode left;

    /** Referencia al hijo derecho (palabras mayores alfabéticamente). */
    WordNode right;

    /**
     * Constructor que crea un nodo con la palabra dada y frecuencia inicial de 1.
     *
     * @param word La palabra a almacenar (se convierte a minúsculas).
     */
    public WordNode(String word) {
        this.word = word.toLowerCase();
        this.frequency = 1;
        this.left = null;
        this.right = null;
    }
}
