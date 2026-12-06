public class Livre {
    private final String titre;
    private final String auteur;
    private final int anneePublication;

    public Livre(String titre, String auteur, int anneePublication) {
        if(titre==null || titre.isBlank() || auteur==null || auteur.isBlank() || anneePublication<0) {
            throw new IllegalArgumentException("Informations de livre invalides.");
        }
        this.titre=titre;
        this.auteur=auteur;
        this.anneePublication=anneePublication;
    }

    public String getTitre() { return titre; }
    public String getAuteur() { return auteur; }
    public int getAnneePublication() { return anneePublication; }

    @Override public String toString() { return titre + " (" + anneePublication + ") par " + auteur; }
}
