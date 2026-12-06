# Programmation orientée objet (POO) : cours et exercices corrigés en Java

Code de la vidéo **« Programmation orientée objet (POO) : cours et exercices corrigés »** de la chaîne
[IT Skills Maker](https://www.youtube.com/@ItSkillsMaker), playlist
[Java pour développeurs](https://www.youtube.com/playlist?list=PLFmYDsjERZrU).

Les concepts de la POO, chacun avec du code qui tourne, en **Java 21** :

| Concept | Paquet | Ce que montre le code |
|---|---|---|
| Classe, objet, référence | [`poo.encapsulation`](src/main/java/poo/encapsulation/) | `Compte b = a` ne copie pas le compte : deux variables, un seul objet |
| Encapsulation | [`poo.encapsulation`](src/main/java/poo/encapsulation/) | `CompteOuvert` (attribut public, solde à −1 000 000) contre `Compte` (attribut privé, `retirer` garde la règle) |
| Héritage | [`poo.heritage`](src/main/java/poo/heritage/) | `CompteEpargne extends Compte`, `super`, redéfinition de `toString` |
| Polymorphisme | [`poo.formes`](src/main/java/poo/formes/) | `SurfaceSansPolymorphisme` (un `switch` sur le type) contre `f.surface()` dans une boucle |
| Classe abstraite | [`poo.formes`](src/main/java/poo/formes/) | `Forme` : méthodes abstraites, `decrire()` concrète, `new Forme(...)` refusé à la compilation |
| Interface | [`poo.interfaces`](src/main/java/poo/interfaces/) | `Comparable<Forme>` pour trier, `Facturable` avec une méthode `default` |
| Le piège (Liskov) | [`poo.piege`](src/main/java/poo/piege/) | `Carre extends Rectangle` : la surface vaut 100 au lieu de 50 |

## Les 3 exercices

1. **Le compte épargne** : écrire `CompteEpargne`, un compte avec un taux d'intérêt et une méthode qui ajoute un an
   d'intérêts. Bob a 1 000 € à 3 %. Correction : [`CompteEpargne.java`](src/main/java/poo/heritage/CompteEpargne.java).
2. **Les formes** : calculer la surface totale d'une liste de rectangles, cercles et triangles, puis ajouter le carré
   sans toucher à la boucle. Correction : [`poo.formes`](src/main/java/poo/formes/).
3. **La facture** : 2 claviers à 40 € HT, 1 souris à 15 € HT, un hébergement web à 10 € HT par mois pendant 12 mois ;
   calculer le total TTC (TVA 20 %). Correction : [`poo.interfaces`](src/main/java/poo/interfaces/) (258,00 €).

La correction du piège : [`poo.formes.Carre`](src/main/java/poo/formes/Carre.java), une forme immuable qui
n'hérite plus du rectangle.

## Lancer

Avec un JDK 21 ou plus et Maven : `sh executer.sh`. Ou sans rien installer, avec Docker : `sh demo.sh`.

Le script lance les 15 tests JUnit (compilation avec `-Xlint:all -Werror`), les 5 démos, et la compilation de
`new Forme("forme")`, qui doit échouer. Les sorties réelles sont dans [`preuves/`](preuves/).

## Licence

MIT, voir [`LICENSE`](LICENSE).
