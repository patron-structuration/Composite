import java.util.ArrayList;
import java.util.List;

public class Section extends Texte {
   
    private List<Texte> textes;

    public Section(String titre, String preambule) {
        super(titre, preambule);
        this.textes = new ArrayList<>();
    }

    public void ajout(Texte texte) {
        if(texte == this) {
            throw new IllegalArgumentException("Impossible d'ajouter une section à elle-même");
        }
        textes.add(texte);
    }

    public void retrait(int index) {
        textes.remove(index);
    }

    @Override
    public int longueur() {
        int longueurTotale = 0;
        for (Texte texte : textes) {
            longueurTotale += texte.longueur();
        }
        return longueurTotale;
    }
    
    public void description(int niveau) {
        System.out.println("    ".repeat(niveau) + "- " + getTitre() + " [" + getPreambule() + "]");
        for (Texte texte : textes) {
            if (texte instanceof Section) {
                ((Section) texte).description(niveau + 1);
            } else if (texte instanceof Paragraphe) {
                System.out.println("    ".repeat(niveau + 1) + "- " + texte.getTitre() + " [" + texte.getPreambule() + "]");
            }
        }
    }

}