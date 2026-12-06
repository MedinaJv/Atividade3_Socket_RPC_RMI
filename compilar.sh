#!/usr/bin/env bash
set -e
cd "$(dirname "$0")"
mkdir -p out
find src -name '*.java' -print > fontes.txt
javac -encoding UTF-8 -d out @fontes.txt
rm fontes.txt
echo "Compilacao concluida. Arquivos .class gerados em out/"
