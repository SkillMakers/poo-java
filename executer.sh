#!/bin/sh
# Compile, teste et execute tout ; sorties dans preuves/.
# Lance avec un JDK 21 ou plus et Maven (ou dans Docker par demo.sh).
# -Xlint:all -Werror dans le pom : un seul avertissement fait echouer la compilation.
set -eu
cd "$(dirname "$0")"
P=preuves
mkdir -p "$P"

{
  echo "\$ java -version"; java -version 2>&1
  echo "\$ mvn -version | head -1"; mvn -version | head -1
} > "$P/versions.txt"

mvn -q -B clean test > "$P/tests.txt" 2>&1 || { cat "$P/tests.txt"; exit 1; }
grep -h "Tests run" target/surefire-reports/*.txt >> "$P/tests.txt"

for d in encapsulation.DemoEncapsulation heritage.DemoHeritage formes.DemoFormes \
         interfaces.DemoInterfaces piege.DemoPiege; do
  nom=$(echo "$d" | cut -d. -f2)
  echo "\$ java poo.$d" > "$P/$nom.txt"
  java -cp target/classes "poo.$d" >> "$P/$nom.txt"
done

# Une classe abstraite ne s'instancie pas : on ajoute new Forme("forme") et on compile
T=$(mktemp -d)
cp -r src/main/java/. "$T/"
cat > "$T/poo/formes/EssaiAbstraite.java" <<'JAVA'
package poo.formes;

public class EssaiAbstraite {
    Forme f = new Forme("forme");
}
JAVA
{
  echo "\$ javac poo/formes/*.java   (avec new Forme(\"forme\"))"
  (cd "$T" && javac -J-Duser.language=en -J-Duser.country=US -d "$T/out" poo/formes/*.java 2>&1) || echo "(compilation refusee, code $?)"
} > "$P/forme-abstraite-compilation.txt"
rm -rf "$T"
grep -q 'is abstract; cannot be instantiated' "$P/forme-abstraite-compilation.txt" \
  || { echo "Erreur attendue absente"; cat "$P/forme-abstraite-compilation.txt"; exit 1; }

echo "OK : preuves dans $P"
