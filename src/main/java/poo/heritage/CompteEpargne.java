package poo.heritage;

import poo.encapsulation.Compte;

/**
 * Un compte epargne EST UN compte : il herite du solde et des regles de {@link Compte},
 * et ajoute un taux d'interet. Il n'a pas acces au solde prive : il passe par {@link #deposer(int)}.
 */
public class CompteEpargne extends Compte {

    private final int tauxPourcent;

    public CompteEpargne(String titulaire, int soldeInitial, int tauxPourcent) {
        super(titulaire, soldeInitial);
        if (tauxPourcent < 0) {
            throw new IllegalArgumentException("taux negatif");
        }
        this.tauxPourcent = tauxPourcent;
    }

    /** Ajoute un an d'interets, arrondis a l'euro inferieur. */
    public void ajouterInterets() {
        // calcul en long : solde x taux deborde d'un int des un milliard d'euros
        int interets = Math.toIntExact((long) getSolde() * tauxPourcent / 100);
        if (interets > 0) {
            deposer(interets);
        }
    }

    @Override
    public String toString() {
        return super.toString() + " (epargne a " + tauxPourcent + " %)";
    }
}
