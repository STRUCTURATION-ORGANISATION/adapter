package Exemple3;
public class AdaptTrapeze implements Icarre {
    private Trapeze trapeze;

    public AdaptTrapeze(Trapeze trapeze) {
        this.trapeze = trapeze;
    }

    public float aire() {
        return trapeze.aire();
    }

    public float perimetre() {
        return trapeze.perimetre();
    }
}
