package poo.formes;

import java.util.Locale;

/**
 * Classe abstraite : on ne peut pas ecrire {@code new Forme(...)}. Elle donne a toutes les formes
 * un nom et une methode {@link #decrire()} toute faite, et oblige chaque sous-classe a savoir
 * calculer sa {@link #surface()} et son {@link #perimetre()}.
 * Elle implemente {@link Comparable} : une liste de formes se trie par surface.
 */
public abstract class Forme implements Comparable<Forme> {

    private final String nom;

    protected Forme(String nom) {
        this.nom = nom;
    }

    public abstract double surface();

    public abstract double perimetre();

    public String getNom() {
        return nom;
    }

    /** Ecrite une seule fois, ici : elle appelle la surface de la VRAIE classe de l'objet. */
    public String decrire() {
        return String.format(Locale.FRANCE, "%-10s surface %6.2f   perimetre %6.2f",
                nom, surface(), perimetre());
    }

    /**
     * Ordre par surface, puis par nom en cas d'egalite (sinon un TreeSet confondrait
     * un carre de 2 et un rectangle de 1 sur 4, tous deux de surface 4).
     */
    @Override
    public int compareTo(Forme autre) {
        int parSurface = Double.compare(surface(), autre.surface());
        return parSurface != 0 ? parSurface : nom.compareTo(autre.nom);
    }
}
