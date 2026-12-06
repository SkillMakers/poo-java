package poo.interfaces;

/** Un produit vendu a l'unite. */
public class Produit implements Facturable {

    private final String nom;
    private final double prixUnitaireHT;
    private final int quantite;

    public Produit(String nom, double prixUnitaireHT, int quantite) {
        if (prixUnitaireHT < 0 || quantite <= 0) {
            throw new IllegalArgumentException("prix negatif ou quantite nulle");
        }
        this.nom = nom;
        this.prixUnitaireHT = prixUnitaireHT;
        this.quantite = quantite;
    }

    @Override
    public String libelle() {
        return quantite + " x " + nom;
    }

    @Override
    public double prixHT() {
        return prixUnitaireHT * quantite;
    }
}
