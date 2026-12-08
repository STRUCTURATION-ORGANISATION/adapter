package ExempleModifié;

public class Triangle {
    private float cote1;
    private float cote2;
    private float cote3;
    private float hauteur;

    public Triangle(float cote1, float cote2, float cote3, float hauteur) {
        this.cote1 = cote1;
        this.cote2 = cote2;
        this.cote3 = cote3;
        this.hauteur = hauteur;
    }

    public float aire() {
        return (cote1 * hauteur) / 2;
    }

    public float perimetre() {
        return cote1 + cote2 + cote3;
    }
}
