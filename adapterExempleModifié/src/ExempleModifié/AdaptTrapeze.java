package ExempleModifié;

public class AdaptTrapeze  implements Icarre {
    Trapeze trap;

    public AdaptTrapeze(Trapeze trap) {
        this.trap = trap;
    }

    public float aire() {
        return trap.aire();
    }

    public float perimetre() {
        return trap.perimetre();
    }

}
