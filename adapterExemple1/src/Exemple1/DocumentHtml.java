package Exemple1;

public class DocumentHtml implements Document {

    private String contenu;

    public int setContenu(String contenu) {
        System.out.println("Contenu HTML : " + contenu);
        return 0;
    }

    public int dessine() {
        System.out.println("Dessin du document HTML : " + contenu);
        return 0;
    }

    public int imprime() {
        System.out.println("Impression du document HTML : " + contenu);
        return 0;
    }

}
