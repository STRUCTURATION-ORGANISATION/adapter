package Exemple3;
public class AdaptRectangle implements Icarre {
    private Rectangle rect;

    public AdaptRectangle(Rectangle rectangle) {
        this.rect = rectangle;
    }

    public float aire() {
        return rect.aire();
    }

    public float perimetre() {
        return rect.perimetre();
    }

}
