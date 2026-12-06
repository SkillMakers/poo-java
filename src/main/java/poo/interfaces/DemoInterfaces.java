package poo.interfaces;

import java.util.List;
import java.util.Locale;

/** Exercice 3 : une facture qui melange des produits et un abonnement. */
public class DemoInterfaces {

    public static void main(String[] args) {
        List<Facturable> lignes = List.of(
                new Produit("clavier", 40, 2),
                new Produit("souris", 15, 1),
                new Abonnement("hebergement web", 10, 12));
        for (Facturable f : lignes) {
            System.out.println(f.ligne());
        }
        System.out.println(String.format(Locale.FRANCE, "total TTC : %.2f", Facture.totalTTC(lignes)));
    }
}
