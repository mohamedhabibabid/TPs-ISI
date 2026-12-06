public class PayPal implements Paiement {
    private final String email;
    private double soldeCompte;
    public PayPal(String email, double soldeCompte) {
        if(email==null || email.isBlank() || soldeCompte<0) throw new IllegalArgumentException("Compte PayPal invalide.");
        this.email=email;
        this.soldeCompte=soldeCompte;
    }
    @Override public boolean payer(double montant) {
        double montantAvecFrais=montant*1.02;
        if(montant<=0 || montantAvecFrais>soldeCompte) return false;
        soldeCompte-=montantAvecFrais;
        return true;
    }
    @Override public String getMethode() { return "PayPal (" + email + ")"; }
}
