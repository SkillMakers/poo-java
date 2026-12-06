package poo.heritage;

import poo.encapsulation.Compte;

/** Exercice 1 : un compte epargne herite de Compte et ajoute les interets. */
public class DemoHeritage {

    public static void main(String[] args) {
        CompteEpargne livret = new CompteEpargne("Bob", 1000, 3);
        livret.ajouterInterets();
        System.out.println(livret);
        livret.retirer(500);
        System.out.println("apres retrait de 500 : " + livret.getSolde());
        try {
            livret.retirer(10_000);
        } catch (IllegalStateException e) {
            System.out.println("retirer(10000) : " + e.getMessage());
        }
        Compte vuCommeUnCompte = livret;
        System.out.println("vu comme un Compte : " + vuCommeUnCompte);
    }
}
