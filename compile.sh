#!/bin/bash
# Script para compilar y ejecutar el proyecto de Árboles Binarios de Búsqueda

BASE_DIR="$(cd "$(dirname "$0")" && pwd)"
SRC="$BASE_DIR/src"
OUT="$BASE_DIR/out"

echo "Compilando proyecto..."
mkdir -p "$OUT"

javac -encoding UTF-8 -sourcepath "$SRC" -d "$OUT" \
    "$SRC/exercise1/NumberNode.java" \
    "$SRC/exercise1/NumberBST.java" \
    "$SRC/exercise2/WordNode.java" \
    "$SRC/exercise2/WordBST.java" \
    "$SRC/Main.java"

if [ $? -eq 0 ]; then
    echo "Compilación exitosa."
    echo "Ejecutando..."
    cd "$BASE_DIR"
    java -cp "$OUT" Main
else
    echo "Error de compilación."
    exit 1
fi
