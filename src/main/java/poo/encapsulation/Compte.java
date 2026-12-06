package poo.encapsulation;

/**
 * Un compte bancaire encapsule : le solde est prive et ne change que par
 * {@link #deposer(int)} et {@link #retirer(int)}, qui gardent la regle « jamais de solde negatif ».
 * Les montants sont en euros entiers pour que les exemples restent lisibles.
 */
public class Compte {

    private final String titulaire;
    private int solde;

    public Compte(String titulaire, int soldeInitial) {
        if (titulaire == null || soldeInitial < 0) {
            throw new IllegalArgumentException("compte invalide");
        }
        this.titulaire = titulaire;
        this.solde = soldeInitial;
    }

    public void deposer(int montant) {
        if (montant <= 0) {
            throw new IllegalArgumentException("montant invalide");
        }
        // addExact : un depot geant ne doit pas faire deborder le solde vers le negatif
        solde = Math.addExact(solde, montant);
    }

    public void retirer(int montant) {
        if (montant <= 0) {
            throw new IllegalArgumentException("montant invalide");
        }
        if (montant > solde) {
            throw new IllegalStateException("solde insuffisant");
        }
        solde -= montant;
    }

    public int getSolde() {
        return solde;
    }

    public String getTitulaire() {
        return titulaire;
    }

    @Override
    public String toString() {
        return titulaire + " : " + solde + " euros";
    }
}
