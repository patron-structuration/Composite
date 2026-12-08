public abstract class Fichier extends ElementSysteme {

    protected Fichier(String nom, TypeElement type) {
        super(nom, type);
    }

    @Override
    protected void decrire(int niveau) {
        System.out.println(indentation(niveau) + "- " + nom + " [" + type + "]");
    }
}
