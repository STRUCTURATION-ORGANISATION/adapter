package ExempleModifié;

public class AdaptTriangle implements Icarre {
    Triangle tri;

    public AdaptTriangle(Triangle tri) {
        this.tri = tri;
    }

    public float aire() {
        return tri.aire();
    }

    public float perimetre() {
        return tri.perimetre();
    }

}
