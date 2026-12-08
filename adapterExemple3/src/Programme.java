import Exemple3.AdaptRectangle;
import Exemple3.AdaptTrapeze;
import Exemple3.Carre;
import Exemple3.Rectangle;
import Exemple3.Trapeze;

public class Programme {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        Carre carre = new Carre(10);
        System.out.println("Aire du carré : " + carre.aire());
        System.out.println("Périmètre du carré : " + carre.perimetre());   

        // calculer l'aire et le périmètre d'un rectangle 
        AdaptRectangle adaptRectangle = new AdaptRectangle(new Rectangle(12, 2));
        System.out.println("Aire du rectangle : " + adaptRectangle.aire());
        System.out.println("Périmètre du rectangle : " + adaptRectangle.perimetre());

        // calculer l'aire et le périmètre d'un trapèze
        System.out.println("Trapèze");
        AdaptTrapeze adaptTrapeze = new AdaptTrapeze(new Trapeze(10, 6, 4, 5, 5));
        System.out.println("Aire du trapèze : " + adaptTrapeze.aire());
        System.out.println("Périmètre du trapèze : " + adaptTrapeze.perimetre());
    }
    
}
