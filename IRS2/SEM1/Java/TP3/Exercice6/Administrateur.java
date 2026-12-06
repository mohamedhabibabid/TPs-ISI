public class Administrateur extends PersonnelUniversitaire {
    private final String service;
    public Administrateur() { this("", "", "", new Adresse("", "", "", ""), "", ""); }
    public Administrateur(String ncin, String nom, String prenom, Adresse adresse, String email, String service) {
        super(ncin, nom, prenom, adresse, email);
        this.service=service;
        incrementerAdministrateur();
    }
    @Override public String toString() { return "Administrateur{" + informationsCommunes() + ", service='" + service + "'}"; }
}
