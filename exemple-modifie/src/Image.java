public class Image extends Texte {

    private String fichier;

    private String legende;

    public Image(String titre, String preambule, String fichier, String legende) {
        super(titre, preambule);
        this.fichier = fichier;
        this.legende = legende;
    }

    public String getFichier() {
        return fichier;
    }

    public String getLegende() {
        return legende;
    }

    @Override
    public int longueur() {
        return legende.length();
    }

    @Override
    public void description(int niveau) {
        System.out.println("    ".repeat(niveau) + "- [Image] " + getTitre() + " [" + getPreambule() + "] "
                + fichier + " : \"" + legende + "\"");
    }

}
