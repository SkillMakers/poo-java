package poo.encapsulation;

/**
 * Le compte « avant » : son solde est public, n'importe quel code peut l'ecrire.
 * Sert a montrer pourquoi on encapsule ; ne pas copier.
 */
public class CompteOuvert {

    public String titulaire;
    public int solde;

    public CompteOuvert(String titulaire, int solde) {
        this.titulaire = titulaire;
        this.solde = solde;
    }
}
