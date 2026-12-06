package poo.interfaces;

import java.util.Locale;

/**
 * Une interface est un contrat : « je sais donner mon prix TTC ». Des classes sans aucun lien
 * de parente (un produit, un abonnement) peuvent toutes la signer.
 */
public interface Facturable {

    double TVA = 0.20;

    String libelle();

    double prixHT();

    /** Methode par defaut : ecrite une fois dans l'interface, heritee par toutes les classes qui la signent. */
    default double prixTTC() {
        return prixHT() * (1 + TVA);
    }

    default String ligne() {
        return String.format(Locale.FRANCE, "%-26s HT %7.2f   TTC %7.2f", libelle(), prixHT(), prixTTC());
    }
}
