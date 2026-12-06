public interface Paiement {
    boolean payer(double montant);
    String getMethode();

    default void afficherRecu(double montant) {
        System.out.printf("Recu : %.2f DT payes par %s.%n", montant, getMethode());
    }
}
