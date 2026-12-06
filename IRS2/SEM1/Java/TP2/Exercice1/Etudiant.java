import java.util.Arrays;

public class Etudiant {
    private final String ncin;
    private final String nom;
    private final String prenom;
    private final String numero;
    private final String rue;
    private final String ville;
    private final String login;
    private final String niveauScolaire;
    private final double[] notes;
    private final double moyenne;

    public Etudiant(String ncin, String nom, String prenom, String numero,
                    String rue, String ville, String niveauScolaire, double[] notes) {
        if(ncin == null || ncin.isBlank() || nom == null || nom.isBlank()
                || prenom == null || prenom.isBlank()) {
            throw new IllegalArgumentException("Le NCIN, le nom et le prenom sont obligatoires.");
        }
        if(notes == null || notes.length != 5) {
            throw new IllegalArgumentException("Un etudiant doit avoir exactement cinq notes.");
        }
        this.ncin=ncin;
        this.nom=nom;
        this.prenom=prenom;
        this.numero=numero;
        this.rue=rue;
        this.ville=ville;
        this.niveauScolaire=niveauScolaire;
        this.login=nom.substring(0, Math.min(2, nom.length())).toLowerCase()
                + prenom.substring(Math.max(0, prenom.length()-2)).toLowerCase();
        this.notes=notes.clone();
        double somme=0;
        for(double note : this.notes) {
            if(note < 0 || note > 20) {
                throw new IllegalArgumentException("Chaque note doit etre comprise entre 0 et 20.");
            }
            somme+=note;
        }
        this.moyenne=somme/this.notes.length;
    }

    @Override
    public String toString() {
        return "NCIN : " + ncin + "\nNom : " + nom.toUpperCase()
                + "\nPrenom : " + prenom + "\nAdresse : " + numero + ", " + rue + ", " + ville
                + "\nLogin : " + login + "\nNiveau scolaire : " + niveauScolaire
                + "\nNotes : " + Arrays.toString(notes)
                + String.format("%nMoyenne : %.2f/20", moyenne);
    }
}
