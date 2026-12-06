public class Client extends Personne {
    private String ncompte;
    private double solde;

    public Client() { super(); }

    public Client(String ncin, String nom, String prenom, String ncompte, double solde) {
        super(ncin, nom, prenom);
        if(solde<0) throw new IllegalArgumentException("Le solde ne peut pas etre negatif.");
        this.ncompte=ncompte;
        this.solde=solde;
    }

    public double debiterCompte(double montant) {
        if(montant<=0 || montant>solde) throw new IllegalArgumentException("Debit impossible.");
        solde-=montant;
        return solde;
    }

    public double crediterCompte(double montant) {
        if(montant<=0) throw new IllegalArgumentException("Le montant doit etre positif.");
        solde+=montant;
        return solde;
    }

    public String getNcompte() { return ncompte; }
    public double getSolde() { return solde; }

    @Override public String toString() {
        return "Client{ncin='" + getNcin() + "', nom='" + getNom() + "', prenom='" + getPrenom()
                + "', ncompte='" + ncompte + "', solde=" + solde + " DT}";
    }
}
