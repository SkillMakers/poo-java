package poo.interfaces;

import java.util.List;

/** La facture ne connait que le contrat : elle additionne n'importe quoi de Facturable. */
public final class Facture {

    private Facture() {
    }

    public static double totalTTC(List<? extends Facturable> lignes) {
        double total = 0;
        for (Facturable f : lignes) {
            total += f.prixTTC();
        }
        return total;
    }
}
