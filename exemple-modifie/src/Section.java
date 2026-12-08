import java.util.ArrayList;
import java.util.List;

public class Section extends Texte {

    private List<Texte> textes;

    public Section(String titre, String preambule) {
        super(titre, preambule);
        this.textes = new ArrayList<>();
    }

    @Override
    public void ajout(Texte texte) {
        if (texte == this) {
            throw new IllegalArgumentException("Impossible d'ajouter une section à elle-même");
        }
        textes.add(texte);
    }

    @Override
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

    @Override
    public void description(int niveau) {
        super.description(niveau);
        for (Texte texte : textes) {
            texte.description(niveau + 1);
        }
    }

}
