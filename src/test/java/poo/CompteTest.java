package poo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import poo.encapsulation.Compte;
import poo.heritage.CompteEpargne;

class CompteTest {

    @Test
    @DisplayName("Le compte encapsule refuse le retrait et garde son solde")
    void retraitRefuse() {
        // GIVEN
        Compte compte = new Compte("Alice", 100);

        // WHEN / THEN
        IllegalStateException e = assertThrows(IllegalStateException.class, () -> compte.retirer(1_000_000));
        assertEquals("solde insuffisant", e.getMessage());
        assertEquals(100, compte.getSolde());
    }

    @Test
    @DisplayName("Deux variables peuvent designer le meme objet")
    void deuxReferences() {
        // GIVEN
        Compte a = new Compte("Alice", 100);
        Compte b = a;

        // WHEN
        b.deposer(50);

        // THEN
        assertSame(a, b);
        assertEquals(150, a.getSolde());
    }

    @Test
    @DisplayName("Le compte epargne herite des regles du compte et ajoute les interets")
    void compteEpargne() {
        // GIVEN
        CompteEpargne livret = new CompteEpargne("Bob", 1000, 3);

        // WHEN
        livret.ajouterInterets();
        livret.retirer(500);

        // THEN
        assertEquals(530, livret.getSolde());
        assertThrows(IllegalStateException.class, () -> livret.retirer(10_000));
        assertEquals("Bob : 530 euros (epargne a 3 %)", livret.toString());
    }

    @Test
    @DisplayName("Un depot qui ferait deborder le solde est refuse")
    void depotGeant() {
        // GIVEN
        Compte compte = new Compte("Alice", 100);

        // WHEN / THEN
        assertThrows(ArithmeticException.class, () -> compte.deposer(Integer.MAX_VALUE));
        assertEquals(100, compte.getSolde());
    }

    @Test
    @DisplayName("Les interets d'un gros livret sont calcules sans debordement")
    void interetsGrosLivret() {
        // GIVEN
        CompteEpargne livret = new CompteEpargne("Bob", 1_000_000_000, 3);

        // WHEN
        livret.ajouterInterets();

        // THEN
        assertEquals(1_030_000_000, livret.getSolde());
    }
}
