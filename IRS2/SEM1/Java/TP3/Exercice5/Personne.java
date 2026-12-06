public class Personne {
    private final String ncin;
    private final String nom;
    private final String prenom;

    public Personne() { this("", "", ""); }

    public Personne(String ncin, String nom, String prenom) {
        this.ncin=ncin;
        this.nom=nom;
        this.prenom=prenom;
    }

    public void afficher() { System.out.println(nom + " " + prenom); }
    public String getNcin() { return ncin; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
}
