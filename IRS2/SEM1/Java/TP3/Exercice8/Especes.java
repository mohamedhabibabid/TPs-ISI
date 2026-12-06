public class Especes implements Paiement {
    private double montantEnPoche;
    public Especes(double montantEnPoche) { this.montantEnPoche=montantEnPoche; }
    @Override public boolean payer(double montant) {
        if(montant<=0 || montant>montantEnPoche) return false;
        montantEnPoche-=montant;
        return true;
    }
    @Override public String getMethode() { return "Especes"; }
}
