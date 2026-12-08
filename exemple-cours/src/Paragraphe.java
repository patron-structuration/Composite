public class Paragraphe extends Texte {
   
    private String texte;

    public Paragraphe(String titre, String preambule, String texte) {
        super(titre, preambule);
        this.texte = texte;
    }
    
    @Override
    public int longueur() {
        return texte.length();
    }

}
