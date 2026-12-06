package poo.formes;

/** Un triangle donne par ses trois cotes ; la surface vient de la formule de Heron. */
public class Triangle extends Forme {

    private final double a;
    private final double b;
    private final double c;

    public Triangle(double a, double b, double c) {
        super("triangle");
        if (a <= 0 || b <= 0 || c <= 0 || a + b <= c || a + c <= b || b + c <= a) {
            throw new IllegalArgumentException("ces trois cotes ne forment pas un triangle");
        }
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public double surface() {
        double p = perimetre() / 2;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    @Override
    public double perimetre() {
        return a + b + c;
    }
}
