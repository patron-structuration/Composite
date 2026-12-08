import java.util.ArrayList;
import java.util.List;


public class Dossier extends ElementSysteme {

    private final List<ElementSysteme> elements = new ArrayList<>();

    public Dossier(String nom) {
        super(nom, TypeElement.DOSSIER);
    }

    @Override
    protected void decrire(int niveau) {
        System.out.println(indentation(niveau) + "+ " + nom + " [" + type + "]");
        for (ElementSysteme e : elements) {
            e.decrire(niveau + 1); 
        }
    }

    @Override
    public void ajouter(ElementSysteme e) {
        if (e == this) {
            throw new IllegalArgumentException("Un dossier ne peut pas se contenir lui-même");
        }
        elements.add(e);
    }

    @Override
    public void supprimer(ElementSysteme e) {
        elements.remove(e);
    }

    @Override
    public ElementSysteme getElement(int i) {
        return elements.get(i);
    }

    public int getNombreElements() {
        return elements.size();
    }
}
