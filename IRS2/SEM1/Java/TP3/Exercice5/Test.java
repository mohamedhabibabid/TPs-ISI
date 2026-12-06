public class Test {
    public static void main(String[] args) {
        Client clientParDefaut=new Client();
        System.out.println("Client cree par defaut : " + clientParDefaut);

        Client client=new Client("12345678", "Ben Ali", "Amira", "C001", 500);
        client.afficher();
        System.out.printf("Apres credit : %.2f DT%n", client.crediterCompte(100));
        System.out.printf("Apres debit : %.2f DT%n", client.debiterCompte(50));
        System.out.println("Toutes les donnees du client : " + client);
        System.out.println("La methode afficher() heritee ne montre que nom et prenom.");
    }
}
