public class Enseignant extends PersonnelUniversitaire {
    private final String grade;
    private final String departement;
    public Enseignant() { this("", "", "", new Adresse("", "", "", ""), "", "", ""); }
    public Enseignant(String ncin, String nom, String prenom, Adresse adresse, String email, String grade, String departement) {
        super(ncin, nom, prenom, adresse, email);
        this.grade=grade;
        this.departement=departement;
        incrementerEnseignant();
    }
    @Override public String toString() { return "Enseignant{" + informationsCommunes() + ", grade='" + grade + "', departement='" + departement + "'}"; }
}
