package poo.piege;

/**
 * Le rectangle du piege : modifiable. Sa promesse implicite : changer la largeur ne change pas la hauteur.
 */
public class Rectangle {

    protected double largeur;
    protected double hauteur;

    public Rectangle(double largeur, double hauteur) {
        this.largeur = largeur;
        this.hauteur = hauteur;
    }

    public void setLargeur(double largeur) {
        this.largeur = largeur;
    }

    public void setHauteur(double hauteur) {
        this.hauteur = hauteur;
    }

    public double surface() {
        return largeur * hauteur;
    }
}
