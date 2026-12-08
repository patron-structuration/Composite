public class App {
    public static void main(String[] args) throws Exception {
        Texte texte1 = new Paragraphe("Titre 1", "Preambule 1", "Ceci est le texte du paragraphe 1.");
        Texte texte2 = new Paragraphe("Titre 2", "Preambule 2", "Ceci est le texte du paragraphe 2.");
        Texte texte3 = new Paragraphe("Titre 3", "Preambule 3", "Ceci est le texte du paragraphe 3.");

        // Nouvelles feuilles : des images
        Texte image1 = new Image("Figure 1", "Schema du patron", "composite.png", "Diagramme UML du patron Composite");
        Texte image2 = new Image("Figure 2", "Exemple d'arbre", "arbre.png", "Arbre de sections");

        Section section1 = new Section("Section 1", "Preambule de la section 1");
        section1.ajout(texte1);
        section1.ajout(image1);
        section1.ajout(texte2);

        Section section2 = new Section("Section 2", "Preambule de la section 2");
        section2.ajout(section1);
        section2.ajout(texte3);
        section2.ajout(image2);

        System.out.println("Longueur totale de la section 2 : " + section2.longueur());
        System.out.println("Description de la section 2 :");
        section2.description(0);
        System.out.println("Longueur totale de la section 1 : " + section1.longueur());
        System.out.println("Description de la section 1 :");
        section1.description(0);

        System.out.println("Longueur de l'image 1 : " + image1.longueur());

        // Une feuille ne peut pas contenir d'autres éléments
        try {
            image1.ajout(texte3);
        } catch (UnsupportedOperationException e) {
            System.out.println("Erreur attendue : " + e.getMessage());
        }
    }
}
