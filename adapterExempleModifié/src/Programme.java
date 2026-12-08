import ExempleModifié.AdaptRectangle;
import ExempleModifié.AdaptTrapeze;
import ExempleModifié.AdaptTriangle;
import ExempleModifié.Carre;
import ExempleModifié.Rectangle;
import ExempleModifié.Trapeze;
import ExempleModifié.Triangle;

public class Programme {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        Carre carre = new Carre(10);
        System.out.println("Aire du carré: " + carre.aire());
        System.out.println("Périmètre du carré: " + carre.perimetre());

        AdaptRectangle adaptRectangle = new AdaptRectangle(new Rectangle(12, 2));
        System.out.println("Aire du rectangle: " + adaptRectangle.aire());
        System.out.println("Périmètre du rectangle: " + adaptRectangle.perimetre());

        AdaptTrapeze adaptTrapeze = new AdaptTrapeze(new Trapeze(10, 5, 4, 6, 3));
        System.out.println("Aire du trapèze: " + adaptTrapeze.aire());
        System.out.println("Périmètre du trapèze: " + adaptTrapeze.perimetre());    

        AdaptTriangle adaptTriangle = new AdaptTriangle(new Triangle(10, 5, 4, 6));
        System.out.println("Aire du triangle: " + adaptTriangle.aire());
        System.out.println("Périmètre du triangle: " + adaptTriangle.perimetre());
    }
}
