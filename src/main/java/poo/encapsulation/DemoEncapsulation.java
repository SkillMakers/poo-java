package poo.encapsulation;

/** Bloc encapsulation de la video : le solde public, puis le compte encapsule, puis deux references. */
public class DemoEncapsulation {

    public static void main(String[] args) {
        System.out.println("1. Attribut public");
        CompteOuvert ouvert = new CompteOuvert("Alice", 100);
        ouvert.solde = -1_000_000;
        System.out.println("   solde d'Alice : " + ouvert.solde);

        System.out.println("2. Attribut prive");
        Compte compte = new Compte("Alice", 100);
        try {
            compte.retirer(1_000_000);
        } catch (IllegalStateException e) {
            System.out.println("   retirer(1000000) : " + e.getMessage());
        }
        System.out.println("   solde d'Alice : " + compte.getSolde());

        System.out.println("3. Deux variables, un seul objet");
        Compte a = new Compte("Alice", 100);
        Compte b = a;
        b.deposer(50);
        System.out.println("   a : " + a.getSolde() + " ; b : " + b.getSolde() + " ; a == b : " + (a == b));
    }
}
