package Exemple1;

public class DocumentPdf implements Document {

    private String contenu;

    public int setContenu(String contenu) {
        System.out.println("Contenu PDF : " + contenu);
        return 0;
    }

    public int dessine() {
        System.out.println("Dessin du document PDF : " + contenu);
        return 0;
    }

    public int imprime() {
        System.out.println("Impression du document PDF : " + contenu);
        return 0;
    }

}
