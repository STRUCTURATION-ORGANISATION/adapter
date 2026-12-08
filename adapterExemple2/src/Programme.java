import Exemple2.AdaptRectangle;
import Exemple2.Carre;
import Exemple2.Rectangle;
public class Programme {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        System.out.println("Carré");
        Carre carre = new Carre(10);
        System.out.println("Aire du carré : " + carre.aire());
        System.out.println("Périmètre du carré : " + carre.perimetre());

        System.out.println("Rectangle");
        AdaptRectangle adaptRectangle = new AdaptRectangle(new Rectangle(12, 2));
        System.out.println("Aire du rectangle : " + adaptRectangle.aire());
        System.out.println("Périmètre du rectangle : " + adaptRectangle.perimetre());
    }
}
