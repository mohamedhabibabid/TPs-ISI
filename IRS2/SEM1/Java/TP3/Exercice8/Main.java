public class Main {
    public static void main(String[] args) {
        Paiement[] moyens={
                new CarteBancaire(300),
                new PayPal("client@example.com", 200),
                new Especes(40)
        };
        double totalPaye=0;
        for(Paiement paiement : moyens) {
            if(paiement.payer(50)) {
                paiement.afficherRecu(50);
                totalPaye+=50;
            } else {
                System.out.println("Paiement refuse par " + paiement.getMethode() + ".");
            }
        }
        System.out.printf("Total paye : %.2f DT%n", totalPaye);
    }
}
