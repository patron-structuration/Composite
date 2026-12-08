public class App {
    public static void main(String[] args) {
        ElementSysteme racine = new Dossier("racine");
        ElementSysteme cours = new Dossier("cours");
        ElementSysteme patrons = new Dossier("patrons");

        ElementSysteme notes = new FichierTxt("notes.txt");
        ElementSysteme composite = new FichierPdf("composite.pdf");
        ElementSysteme decorateur = new FichierPdf("decorateur.pdf");
        ElementSysteme todo = new FichierTxt("todo.txt");

        // Construction de l'arborescence
        patrons.ajouter(composite);
        patrons.ajouter(decorateur);
        cours.ajouter(notes);
        cours.ajouter(patrons);
        racine.ajouter(cours);
        racine.ajouter(todo);

        System.out.println("=== Description de la racine ===");
        racine.decrire();

        System.out.println("\n=== 2e élément de 'cours' ===");
        cours.getElement(1).decrire();

        System.out.println("\n=== Après suppression de decorateur.pdf ===");
        patrons.supprimer(decorateur);
        racine.decrire();

        System.out.println("\n=== Description d'une feuille ===");
        notes.decrire();

        System.out.println("\n=== Ajout dans un fichier (interdit) ===");
        try {
            notes.ajouter(new FichierTxt("x.txt"));
        } catch (UnsupportedOperationException ex) {
            System.out.println("Erreur : " + ex.getMessage());
        }
    }
}
