package Exemple1;

public class ComposantPdf {
    public void pdfFixeContenu(String contenu) {
        System.out.println("Contenu PDF fixe : " + contenu);
    }
    
    public void pdfPrepareAffichage() {
        System.out.println("Préparation de l'affichage du PDF");
    }

    public void pdfRafraichir() {
        System.out.println("Rafraîchissement du PDF");
    }

    public void pdftermineAffichage() {
        System.out.println("Terminaison de l'affichage du PDF");
    }

    public void pdfEnvoieImprimante() {
        System.out.println("Envoi du PDF à l'imprimante");
    }
}
