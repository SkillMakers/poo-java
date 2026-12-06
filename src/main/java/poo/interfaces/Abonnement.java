package poo.interfaces;

/** Un abonnement paye au mois : aucun lien avec Produit, sauf le contrat Facturable. */
public class Abonnement implements Facturable {

    private final String nom;
    private final double mensualiteHT;
    private final int mois;

    public Abonnement(String nom, double mensualiteHT, int mois) {
        if (mensualiteHT < 0 || mois <= 0) {
            throw new IllegalArgumentException("prix negatif ou mois nul");
        }
        this.nom = nom;
        this.mensualiteHT = mensualiteHT;
        this.mois = mois;
    }

    @Override
    public String libelle() {
        return nom + " (" + mois + " mois)";
    }

    @Override
    public double prixHT() {
        return mensualiteHT * mois;
    }
}
