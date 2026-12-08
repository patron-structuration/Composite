public abstract class Texte {
    private String titre;

    private String preambule;

    public Texte(String titre, String preambule) {
        this.titre = titre;
        this.preambule = preambule;
    }

    public String getPreambule() {
        return preambule;
    }

    public String getTitre() {
        return titre;
    }

    public abstract int longueur();

    public void description(int niveau) {
        System.out.println("    ".repeat(niveau) + "- " + getTitre() + " [" + getPreambule() + "]");
    }

    public void ajout(Texte texte) {
        throw new UnsupportedOperationException(
            "Impossible d'ajouter du texte à un texte simple"
        );
    }

    public void retrait(int index) {
        throw new UnsupportedOperationException(
            "Impossible de retirer du texte à un texte simple"
        );
    }
}
