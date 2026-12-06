package poo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import poo.formes.Carre;
import poo.formes.Cercle;
import poo.formes.Forme;
import poo.formes.Rectangle;
import poo.formes.SurfaceSansPolymorphisme;
import poo.formes.Triangle;

class FormesTest {

    @Test
    @DisplayName("Chaque forme calcule sa propre surface")
    void polymorphisme() {
        // GIVEN
        List<Forme> formes = List.of(new Rectangle(3, 4), new Cercle(2), new Triangle(3, 4, 5));

        // WHEN
        double total = 0;
        for (Forme f : formes) {
            total += f.surface();
        }

        // THEN
        assertEquals(12, formes.get(0).surface(), 1e-9);
        assertEquals(4 * Math.PI, formes.get(1).surface(), 1e-9);
        assertEquals(6, formes.get(2).surface(), 1e-9);
        assertEquals(30.57, total, 0.005);
    }

    @Test
    @DisplayName("Comparable : les formes se trient par surface")
    void tri() {
        // GIVEN
        List<Forme> formes = new ArrayList<>(List.of(new Rectangle(3, 4), new Cercle(2), new Triangle(3, 4, 5)));

        // WHEN
        Collections.sort(formes);

        // THEN
        assertEquals(List.of("triangle", "rectangle", "cercle"), formes.stream().map(Forme::getNom).toList());
    }

    @Test
    @DisplayName("Sans polymorphisme, les formes connues sont calculees")
    void sansPolymorphismeFormesConnues() {
        // WHEN
        double rectangle = SurfaceSansPolymorphisme.surface("rectangle", 3, 4);
        double triangle = SurfaceSansPolymorphisme.surface("triangle", 3, 4, 5);

        // THEN
        assertEquals(12, rectangle, 1e-9);
        assertEquals(6, triangle, 1e-9);
    }

    @Test
    @DisplayName("Sans polymorphisme, une nouvelle forme est refusee")
    void sansPolymorphismeCarreRefuse() {
        // WHEN / THEN
        assertThrows(IllegalArgumentException.class, () -> SurfaceSansPolymorphisme.surface("carre", 2));
    }

    @Test
    @DisplayName("Avec polymorphisme, le carre calcule sa surface sans rien modifier")
    void avecPolymorphismeCarre() {
        // GIVEN
        Forme carre = new Carre(2);

        // WHEN
        double surface = carre.surface();

        // THEN
        assertEquals(4, surface, 1e-9);
    }

    @Test
    @DisplayName("Deux formes de meme surface restent distinctes dans un TreeSet")
    void memeSurface() {
        // WHEN
        java.util.Set<Forme> formes = new java.util.TreeSet<>(List.of(new Carre(2), new Rectangle(1, 4)));

        // THEN
        assertEquals(2, formes.size());
    }

    @Test
    @DisplayName("Trois cotes impossibles ne font pas un triangle")
    void triangleImpossible() {
        // WHEN / THEN
        assertThrows(IllegalArgumentException.class, () -> new Triangle(1, 2, 10));
    }
}
