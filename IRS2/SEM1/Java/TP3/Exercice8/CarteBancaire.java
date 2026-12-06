public class CarteBancaire implements Paiement {
    private double soldeDisponible;
    public CarteBancaire(double soldeDisponible) { this.soldeDisponible=soldeDisponible; }
    @Override public boolean payer(double montant) {
        if(montant<=0 || montant>soldeDisponible) return false;
        soldeDisponible-=montant;
        return true;
    }
    @Override public String getMethode() { return "Carte bancaire"; }
}
