#!/usr/bin/env bash
# Executa o programa compilado
cd "$(dirname "$0")/.."
java -cp out postogasolina.Main
