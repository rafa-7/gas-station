#!/usr/bin/env bash
# Remove os binários compilados
cd "$(dirname "$0")/.."
rm -rf out/postogasolina
echo "Binários removidos de out/"
