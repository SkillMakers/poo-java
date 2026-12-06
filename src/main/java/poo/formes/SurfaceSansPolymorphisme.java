package poo.formes;

/**
 * La version « avant », sans objets : une seule fonction qui teste le type de la forme.
 * Chaque nouvelle forme oblige a revenir ici, et dans toutes les fonctions ecrites sur ce modele.
 */
public final class SurfaceSansPolymorphisme {

    private SurfaceSansPolymorphisme() {
    }

    /** {@code dimensions} : le rayon, ou largeur et hauteur, ou les trois cotes. */
    public static double surface(String type, double... dimensions) {
        double[] d = dimensions;
        return switch (type) {
            case "cercle" -> Math.PI * d[0] * d[0];
            case "rectangle" -> d[0] * d[1];
            case "triangle" -> {
                double p = (d[0] + d[1] + d[2]) / 2;
                yield Math.sqrt(p * (p - d[0]) * (p - d[1]) * (p - d[2]));
            }
            default -> throw new IllegalArgumentException(
                    "forme inconnue : " + type);
        };
    }
}
