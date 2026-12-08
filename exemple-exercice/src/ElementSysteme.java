public abstract class ElementSysteme {

    protected String nom;
    protected TypeElement type;

    protected ElementSysteme(String nom, TypeElement type) {
        this.nom = nom;
        this.type = type;
    }

    public String getNom() {
        return nom;
    }

    public TypeElement getType() {
        return type;
    }

    public void decrire() {
        decrire(0);
    }

    protected abstract void decrire(int niveau);

    
    public void ajouter(ElementSysteme e) {
        throw new UnsupportedOperationException(
                "Impossible d'ajouter un élément à un fichier (" + nom + ")");
    }

    public void supprimer(ElementSysteme e) {
        throw new UnsupportedOperationException(
                "Impossible de supprimer un élément d'un fichier (" + nom + ")");
    }

    public ElementSysteme getElement(int i) {
        throw new UnsupportedOperationException(
                "Un fichier (" + nom + ") ne contient pas d'éléments");
    }

    protected static String indentation(int niveau) {
        return "    ".repeat(niveau);
    }
}
