public class Etudiant extends PersonnelUniversitaire {
    private final String niveauScolaire;
    public Etudiant() { this("", "", "", new Adresse("", "", "", ""), "", ""); }
    public Etudiant(String ncin, String nom, String prenom, Adresse adresse, String email, String niveauScolaire) {
        super(ncin, nom, prenom, adresse, email);
        this.niveauScolaire=niveauScolaire;
        incrementerEtudiant();
    }
    @Override public String toString() { return "Etudiant{" + informationsCommunes() + ", niveau='" + niveauScolaire + "'}"; }
}
