# Árboles Binarios de Búsqueda (BST)

Proyecto desarrollado para la asignatura **Estructuras de Datos 2** en la Universidad Compensar.
Implementa dos casos de aplicación usando árboles binarios de búsqueda en Java.

## Ejercicios

**Ejercicio 1 — Números en orden descendente**
Permite insertar números enteros en un BST y los devuelve ordenados de mayor a menor mediante un recorrido inverso (derecha → raíz → izquierda), sin usar colecciones externas.

**Ejercicio 2 — Frecuencia de palabras**
Lee una frase desde un archivo de texto, almacena cada palabra en un BST con su frecuencia de aparición y muestra los resultados ordenados por frecuencia.

## Requisitos

- **Java 17** o superior
- Descarga: https://adoptium.net

Para verificar que Java está instalado, abre una terminal y ejecuta:
```
java -version
```

## Cómo ejecutar

### Windows
Doble click en `run.bat`

> Si aparece una advertencia de Windows Defender, haz click en **"Más información" → "Ejecutar de todas formas"**.

### Linux / Mac
```bash
chmod +x compile.sh
./compile.sh
```

## Estructura del proyecto

```
profundizacion-2/
├── src/
│   ├── Main.java                    # Menú principal
│   ├── exercise1/
│   │   ├── NumberNode.java          # Nodo del BST numérico
│   │   └── NumberBST.java           # BST con recorrido descendente
│   └── exercise2/
│       ├── WordNode.java            # Nodo del BST de palabras
│       └── WordBST.java             # BST con conteo de frecuencia
├── resources/
│   └── frase.txt                    # Texto de entrada para el ejercicio 2
├── run.bat                          # Script de ejecución para Windows
└── compile.sh                       # Script de ejecución para Linux/Mac
```
