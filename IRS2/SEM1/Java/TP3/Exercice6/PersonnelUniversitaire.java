public abstract class PersonnelUniversitaire {
    private static int total;
    private static int nombreEtudiants;
    private static int nombreEnseignants;
    private static int nombreAdministrateurs;
    private final String ncin;
    private final String nom;
    private final String prenom;
    private final Adresse adresse;
    private final String email;

    protected PersonnelUniversitaire(String ncin, String nom, String prenom, Adresse adresse, String email) {
        this.ncin=ncin;
        this.nom=nom;
        this.prenom=prenom;
        this.adresse=adresse;
        this.email=email;
        total++;
    }

    protected static void incrementerEtudiant() { nombreEtudiants++; }
    protected static void incrementerEnseignant() { nombreEnseignants++; }
    protected static void incrementerAdministrateur() { nombreAdministrateurs++; }
    public static int getTotal() { return total; }
    public static int getNombreEtudiants() { return nombreEtudiants; }
    public static int getNombreEnseignants() { return nombreEnseignants; }
    public static int getNombreAdministrateurs() { return nombreAdministrateurs; }

    protected String informationsCommunes() {
        return "ncin='" + ncin + "', nom='" + nom + "', prenom='" + prenom
                + "', adresse=" + adresse + ", email='" + email + "'";
    }
}
