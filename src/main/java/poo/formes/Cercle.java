package poo.formes;

/** Un cercle de rayon donne. */
public class Cercle extends Forme {

    private final double rayon;

    public Cercle(double rayon) {
        super("cercle");
        if (rayon <= 0) {
            throw new IllegalArgumentException("dimension negative ou nulle");
        }
        this.rayon = rayon;
    }

    @Override
    public double surface() {
        return Math.PI * rayon * rayon;
    }

    @Override
    public double perimetre() {
        return 2 * Math.PI * rayon;
    }
}
