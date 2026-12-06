package poo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import poo.piege.Agrandir;
import poo.piege.Carre;
import poo.piege.Rectangle;

class PiegeTest {

    @Test
    @DisplayName("Avec un rectangle, 5 sur 10 donne 50")
    void rectangle() {
        // GIVEN
        Rectangle rectangle = new Rectangle(2, 3);

        // WHEN
        double surface = Agrandir.surfaceApres(rectangle);

        // THEN
        assertEquals(50, surface, 1e-9);
    }

    @Test
    @DisplayName("Avec un carre qui herite du rectangle, la meme fonction donne 100")
    void carreCasseLaPromesse() {
        // GIVEN
        Rectangle vuCommeUnRectangle = new Carre(2);

        // WHEN
        double surface = Agrandir.surfaceApres(vuCommeUnRectangle);

        // THEN
        assertEquals(100, surface, 1e-9);
    }
}
