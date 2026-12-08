package ExempleModifié;

public class Trapeze {
    private float Gbase;
    private float Pbase;
    private float hauteur;
    private float cote1;
    private float cote2;

    public Trapeze(float Gbase, float Pbase, float hauteur, float cote1, float cote2) {
        this.Gbase = Gbase;
        this.Pbase = Pbase;
        this.hauteur = hauteur;
        this.cote1 = cote1;
        this.cote2 = cote2;
    }

    public float aire() {
        return ((Gbase + Pbase) * hauteur) / 2;
    }

    public float perimetre() {
        return Gbase + Pbase + cote1 + cote2;
    }
}
