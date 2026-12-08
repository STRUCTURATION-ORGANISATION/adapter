package ExempleModifié;

public class AdaptRectangle implements Icarre {
    Rectangle rect;

    public AdaptRectangle(Rectangle rect) {
        this.rect = rect;
    }

    public float aire() {
        return rect.aire();
    }

    public float perimetre() {
        return rect.perimetre();
    }

}
