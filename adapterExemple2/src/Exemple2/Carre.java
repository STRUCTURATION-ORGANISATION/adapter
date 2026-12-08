package Exemple2;
public class Carre implements Icarre {
    private float cote;

    public Carre(float cote) {
        this.cote = cote;
    }

    public float aire() {
        return cote * cote;
    }

    public float perimetre() {
        return cote*4;
    }
    
}
