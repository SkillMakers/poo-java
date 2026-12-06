package poo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import poo.interfaces.Abonnement;
import poo.interfaces.Facturable;
import poo.interfaces.Facture;
import poo.interfaces.Produit;

class FactureTest {

    @Test
    @DisplayName("La facture additionne des produits et un abonnement, TVA comprise")
    void factureMelangee() {
        // GIVEN
        List<Facturable> lignes = List.of(
                new Produit("clavier", 40, 2),
                new Produit("souris", 15, 1),
                new Abonnement("hebergement web", 10, 12));

        // WHEN
        double total = Facture.totalTTC(lignes);

        // THEN
        assertEquals(96, lignes.get(0).prixTTC(), 1e-9);
        assertEquals(144, lignes.get(2).prixTTC(), 1e-9);
        assertEquals(258, total, 1e-9);
    }
}
