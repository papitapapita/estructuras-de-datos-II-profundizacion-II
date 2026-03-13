import exercise1.NumberBST;
import exercise2.WordBST;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Clase principal del programa de demostración de Árboles Binarios de Búsqueda
 * (BST).
 *
 * Ofrece un menú interactivo con dos ejercicios:
 * 1. Inserción de números en un BST y visualización en orden descendente.
 * 2. Lectura de un archivo de texto, almacenamiento de palabras en un BST
 * con conteo de frecuencia, y visualización ordenada por frecuencia.
 */
public class Main {

    /** Ruta del archivo de texto para el ejercicio 2. */
    private static final String PHRASE_FILE = "resources/frase.txt";

    /**
     * Punto de entrada del programa. Muestra el menú principal en bucle
     * hasta que el usuario elija salir.
     *
     * @param args Argumentos de línea de comandos (no se utilizan).
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int option = -1;

        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║   ÁRBOLES BINARIOS DE BÚSQUEDA (BST)     ║");
        System.out.println("╚══════════════════════════════════════════╝");

        do {
            printMainMenu();
            option = readInt(scanner, "Seleccione una opción: ");

            switch (option) {
                case 1 -> runExercise1(scanner);
                case 2 -> runExercise2();
                case 0 -> System.out.println("\n¡Hasta luego!");
                default -> System.out.println("\n[!] Opción no válida. Intente de nuevo.");
            }
        } while (option != 0);

        scanner.close();
    }

    /**
     * Imprime en pantalla el menú principal de opciones.
     */
    private static void printMainMenu() {
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║              MENÚ PRINCIPAL              ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.println("║  1. Ejercicio 1 - Números en orden       ║");
        System.out.println("║     descendente                          ║");
        System.out.println("║  2. Ejercicio 2 - Frecuencia de palabras ║");
        System.out.println("║  0. Salir                                ║");
        System.out.println("╚══════════════════════════════════════════╝");
    }

    // =========================================================================
    // EJERCICIO 1: Números en orden descendente
    // =========================================================================

    /**
     * Ejecuta el ejercicio 1: permite al usuario ingresar números enteros,
     * los almacena en un BST y los muestra ordenados de mayor a menor.
     *
     * @param scanner El scanner para leer la entrada del usuario.
     */
    private static void runExercise1(Scanner scanner) {
        System.out.println("\n══════════════════════════════════════════");
        System.out.println("  EJERCICIO 1: Números en orden descendente");
        System.out.println("══════════════════════════════════════════");

        NumberBST bst = new NumberBST();
        int subOption;

        do {
            printExercise1Menu();
            subOption = readInt(scanner, "Seleccione una opción: ");

            switch (subOption) {
                case 1 -> insertNumbers(scanner, bst);
                case 2 -> showDescendingOrder(bst);
                case 3 -> showTree(bst);
                case 0 -> System.out.println("  Volviendo al menú principal...");
                default -> System.out.println("\n[!] Opción no válida.");
            }
        } while (subOption != 0);
    }

    /**
     * Imprime el submenú del ejercicio 1.
     */
    private static void printExercise1Menu() {
        System.out.println("\n  ┌──────────────────────────────────────┐");
        System.out.println("  │         EJERCICIO 1 - OPCIONES       │");
        System.out.println("  ├──────────────────────────────────────┤");
        System.out.println("  │  1. Insertar números al árbol        │");
        System.out.println("  │  2. Mostrar en orden descendente     │");
        System.out.println("  │  3. Visualizar estructura del árbol  │");
        System.out.println("  │  0. Volver al menú principal         │");
        System.out.println("  └──────────────────────────────────────┘");
    }

    /**
     * Solicita al usuario que ingrese números enteros separados por espacios
     * y los inserta uno a uno en el BST.
     *
     * @param scanner El scanner para leer la entrada del usuario.
     * @param bst     El árbol binario de búsqueda donde se insertarán los números.
     */
    private static void insertNumbers(Scanner scanner, NumberBST bst) {
        System.out.println("\n  Ingrese los números enteros separados por espacios.");
        System.out.println("  Ejemplo: 15 3 8 42 1 27");
        System.out.print("  > ");
        String input = scanner.nextLine().trim();

        if (input.isEmpty()) {
            System.out.println("  [!] No se ingresaron números.");
            return;
        }

        String[] parts = input.split("\\s+");
        int inserted = 0;
        for (String part : parts) {
            try {
                int num = Integer.parseInt(part);
                bst.insert(num);
                inserted++;
            } catch (NumberFormatException e) {
                System.out.println("  [!] '" + part + "' no es un número válido, se omite.");
            }
        }
        System.out.println("  [✓] Se insertaron " + inserted + " número(s) en el árbol.");
    }

    /**
     * Muestra en pantalla la lista de números almacenados en el BST,
     * ordenados de mayor a menor.
     *
     * @param bst El árbol binario de búsqueda del cual se obtienen los números.
     */
    private static void showDescendingOrder(NumberBST bst) {
        if (bst.isEmpty()) {
            System.out.println("\n  [!] El árbol está vacío. Inserte números primero.");
            return;
        }
        System.out.println("\n  Números en orden DESCENDENTE (mayor a menor):");
        System.out.print("  ");
        bst.printDescendingOrder();
    }

    /**
     * Imprime en pantalla la representación visual (jerárquica) del árbol.
     *
     * @param bst El árbol binario de búsqueda a visualizar.
     */
    private static void showTree(NumberBST bst) {
        if (bst.isEmpty()) {
            System.out.println("\n  [!] El árbol está vacío.");
            return;
        }
        System.out.println("\n  Estructura del árbol (raíz arriba):");
        bst.printTree();
    }

    // =========================================================================
    // EJERCICIO 2: Frecuencia de palabras desde archivo
    // =========================================================================

    /**
     * Ejecuta el ejercicio 2: lee el archivo de texto, construye el BST de palabras
     * y muestra las estadísticas de frecuencia.
     */
    private static void runExercise2() {
        System.out.println("\n══════════════════════════════════════════");
        System.out.println("  EJERCICIO 2: Frecuencia de palabras");
        System.out.println("══════════════════════════════════════════");
        System.out.println("  Archivo: " + PHRASE_FILE);

        WordBST wordBST = new WordBST();

        try {
            wordBST.loadFromFile(PHRASE_FILE);
        } catch (IOException e) {
            System.out.println("\n  [!] Error al leer el archivo: " + e.getMessage());
            System.out.println("  Verifique que el archivo '" + PHRASE_FILE + "' exista.");
            return;
        }

        if (wordBST.isEmpty()) {
            System.out.println("\n  [!] El archivo está vacío o no contiene palabras válidas.");
            return;
        }

        System.out.println("\n  [✓] Archivo leído correctamente.");
        System.out.println("  Total de palabras procesadas : " + wordBST.totalWordCount());
        System.out.println("  Palabras únicas encontradas  : " + wordBST.uniqueWordCount());

        System.out.println("\n  ── Palabras ordenadas por FRECUENCIA (mayor a menor) ──");
        wordBST.printByFrequency();

        System.out.println("\n  ── Palabras en orden ALFABÉTICO (recorrido en-orden BST) ──");
        wordBST.printAlphabetical();
    }

    // =========================================================================
    // Utilidades
    // =========================================================================

    /**
     * Lee un número entero de la entrada estándar con manejo de errores.
     * Si el usuario ingresa un valor no numérico, solicita el ingreso nuevamente.
     *
     * @param scanner El scanner para leer la entrada.
     * @param prompt  El mensaje que se muestra antes de leer.
     * @return El entero ingresado por el usuario.
     */
    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = scanner.nextInt();
                scanner.nextLine(); // Limpiar salto de línea residual
                return value;
            } catch (InputMismatchException e) {
                System.out.println("[!] Entrada inválida. Por favor ingrese un número entero.");
                scanner.nextLine(); // Limpiar entrada inválida
            }
        }
    }
}
