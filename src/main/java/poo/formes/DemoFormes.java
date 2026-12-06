package poo.formes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/** Exercice 2 : une liste de formes, un seul appel, trois calculs differents. */
public class DemoFormes {

    public static void main(String[] args) {
        List<Forme> formes = new ArrayList<>(List.of(
                new Rectangle(3, 4), new Cercle(2), new Triangle(3, 4, 5)));

        double total = 0;
        for (Forme f : formes) {
            System.out.println(f.decrire());
            total += f.surface();
        }
        System.out.println(String.format(Locale.FRANCE, "surface totale : %.2f", total));

        Collections.sort(formes);
        List<String> noms = formes.stream().map(Forme::getNom).toList();
        System.out.println("triees par surface : " + noms);

        System.out.println("sans polymorphisme, un carre : ");
        try {
            SurfaceSansPolymorphisme.surface("carre", 2);
        } catch (IllegalArgumentException e) {
            System.out.println("   " + e.getMessage());
        }
        Forme carre = new Carre(2);
        System.out.println(String.format(Locale.FRANCE, "avec polymorphisme, un carre : %.2f", carre.surface()));
    }
}
