package poo.piege;

/** Du code ecrit pour un Rectangle, et teste avec un Rectangle. */
public final class Agrandir {

    private Agrandir() {
    }

    /** Met le rectangle a 5 sur 10 : la surface attendue est 50. */
    public static double surfaceApres(Rectangle r) {
        r.setLargeur(5);
        r.setHauteur(10);
        return r.surface();
    }
}
