package poo.piege;

/**
 * « Un carre est un rectangle » : vrai en geometrie, faux ici. Pour rester carre, il doit
 * modifier les deux cotes a chaque appel, et casse la promesse de {@link Rectangle}.
 */
public class Carre extends Rectangle {

    public Carre(double cote) {
        super(cote, cote);
    }

    @Override
    public void setLargeur(double largeur) {
        this.largeur = largeur;
        this.hauteur = largeur;
    }

    @Override
    public void setHauteur(double hauteur) {
        this.largeur = hauteur;
        this.hauteur = hauteur;
    }
}
