import Exemple1.DocumentHtml;

public class ServeurWeb {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        DocumentHtml documentHtml = new DocumentHtml();

        System.out.println(documentHtml.setContenu("Ceci est un document HTML"));
        System.out.println(documentHtml.dessine());
        System.out.println(documentHtml.imprime());
    }
}
