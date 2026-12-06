#!/bin/sh
# Lance executer.sh dans un conteneur jetable : seul Docker est necessaire.
set -eu
# Git Bash (Windows) reecrit sinon /code en chemin Windows
export MSYS_NO_PATHCONV=1
cd "$(dirname "$0")"
docker pull -q maven:3.9-eclipse-temurin-21 > /dev/null
docker run --rm -v "$(pwd)":/code -v poo-m2:/root/.m2 -w /code maven:3.9-eclipse-temurin-21 sh executer.sh
