package exercise2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Árbol Binario de Búsqueda (BST) para almacenar palabras con su frecuencia de aparición.
 * Las palabras se organizan alfabéticamente dentro del árbol.
 * Al mostrar los resultados, se ordenan por frecuencia de aparición (de mayor a menor).
 */
public class WordBST {

    /** Nodo raíz del árbol. */
    private WordNode root;

    /**
     * Constructor que inicializa el árbol vacío.
     */
    public WordBST() {
        this.root = null;
    }

    /**
     * Inserta una palabra en el árbol. Si la palabra ya existe,
     * incrementa su contador de frecuencia en lugar de crear un nuevo nodo.
     * La comparación es insensible a mayúsculas/minúsculas.
     *
     * @param word La palabra a insertar o actualizar.
     */
    public void insert(String word) {
        root = insertRecursive(root, word.toLowerCase());
    }

    /**
     * Método auxiliar recursivo para insertar o actualizar una palabra en el subárbol dado.
     *
     * @param node El nodo raíz del subárbol actual.
     * @param word La palabra en minúsculas a insertar.
     * @return El nodo raíz del subárbol actualizado.
     */
    private WordNode insertRecursive(WordNode node, String word) {
        if (node == null) {
            return new WordNode(word);
        }
        int cmp = word.compareTo(node.word);
        if (cmp < 0) {
            node.left = insertRecursive(node.left, word);
        } else if (cmp > 0) {
            node.right = insertRecursive(node.right, word);
        } else {
            // La palabra ya existe: incrementar frecuencia
            node.frequency++;
        }
        return node;
    }

    /**
     * Lee un archivo de texto, extrae todas las palabras (ignorando signos de puntuación)
     * y las inserta en el árbol con su frecuencia de aparición.
     *
     * @param filePath La ruta absoluta o relativa del archivo de texto.
     * @throws IOException Si el archivo no puede ser leído.
     */
    public void loadFromFile(String filePath) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(filePath));
        String line;
        while ((line = reader.readLine()) != null) {
            // Dividir por espacios y eliminar signos de puntuación
            String[] tokens = line.split("\\s+");
            for (String token : tokens) {
                // Eliminar caracteres no alfabéticos al inicio y al final
                String cleaned = token.replaceAll("^[^a-zA-ZáéíóúüñÁÉÍÓÚÜÑ]+|[^a-zA-ZáéíóúüñÁÉÍÓÚÜÑ]+$", "");
                if (!cleaned.isEmpty()) {
                    insert(cleaned);
                }
            }
        }
        reader.close();
    }

    /**
     * Retorna una lista con todos los nodos del árbol,
     * obtenida mediante un recorrido en-orden (orden alfabético).
     *
     * @return Lista de nodos con palabras y frecuencias.
     */
    public List<WordNode> getAllNodes() {
        List<WordNode> nodes = new ArrayList<>();
        inOrder(root, nodes);
        return nodes;
    }

    /**
     * Recorre el árbol en orden (izquierda → raíz → derecha)
     * y agrega cada nodo a la lista.
     *
     * @param node  El nodo actual del recorrido.
     * @param nodes La lista donde se acumulan los nodos.
     */
    private void inOrder(WordNode node, List<WordNode> nodes) {
        if (node == null) {
            return;
        }
        inOrder(node.left, nodes);
        nodes.add(node);
        inOrder(node.right, nodes);
    }

    /**
     * Muestra en pantalla todas las palabras ordenadas por frecuencia de aparición,
     * de mayor a menor. En caso de igual frecuencia, se ordenan alfabéticamente.
     */
    public void printByFrequency() {
        List<WordNode> nodes = getAllNodes();

        // Ordenar: primero por frecuencia descendente, luego alfabéticamente
        nodes.sort(Comparator
                .comparingInt((WordNode n) -> n.frequency)
                .reversed()
                .thenComparing(n -> n.word));

        System.out.println("\n┌─────────────────────────────────────┐");
        System.out.println("│  Palabra              │  Frecuencia  │");
        System.out.println("├─────────────────────────────────────┤");
        for (WordNode node : nodes) {
            System.out.printf("│  %-21s│  %-12d│%n", node.word, node.frequency);
        }
        System.out.println("└─────────────────────────────────────┘");
    }

    /**
     * Muestra en pantalla todas las palabras en orden alfabético
     * junto con su frecuencia (recorrido en-orden del BST).
     */
    public void printAlphabetical() {
        List<WordNode> nodes = getAllNodes();
        System.out.println("\n┌─────────────────────────────────────┐");
        System.out.println("│  Palabra              │  Frecuencia  │");
        System.out.println("├─────────────────────────────────────┤");
        for (WordNode node : nodes) {
            System.out.printf("│  %-21s│  %-12d│%n", node.word, node.frequency);
        }
        System.out.println("└─────────────────────────────────────┘");
    }

    /**
     * Verifica si el árbol está vacío.
     *
     * @return true si el árbol no contiene palabras, false en caso contrario.
     */
    public boolean isEmpty() {
        return root == null;
    }

    /**
     * Retorna el total de palabras únicas almacenadas en el árbol.
     *
     * @return Número de nodos (palabras distintas) en el árbol.
     */
    public int uniqueWordCount() {
        return getAllNodes().size();
    }

    /**
     * Retorna el total de palabras procesadas (suma de todas las frecuencias).
     *
     * @return Suma total de frecuencias de todas las palabras.
     */
    public int totalWordCount() {
        return getAllNodes().stream().mapToInt(n -> n.frequency).sum();
    }
}
