#!/usr/bin/env bash
# Compila todas as classes para a pasta out/
set -e
cd "$(dirname "$0")/.."
mkdir -p out
javac -encoding UTF-8 -d out $(find src -name "*.java")
echo "Compilação concluída em out/"
