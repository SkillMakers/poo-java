package poo.piege;

/** Le piege : la meme fonction, un rectangle puis un carre. */
public class DemoPiege {

    public static void main(String[] args) {
        System.out.println("rectangle : surface " + Agrandir.surfaceApres(new Rectangle(2, 3)) + " (attendu 50.0)");
        System.out.println("carre     : surface " + Agrandir.surfaceApres(new Carre(2)) + " (attendu 50.0)");
    }
}
