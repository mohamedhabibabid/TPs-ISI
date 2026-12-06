public class Main {
    public static void main(String[] args) {
        InventoryManager inventory=new InventoryManager();
        inventory.addProduct(new Product("P001", "Clavier", 89.9, 10));
        inventory.addProduct(new Product("P002", "Souris", 35.0, 4));
        inventory.addProduct(new Product("P003", "Ecran", 520.0, 3));
        inventory.addProduct(new Product("P004", "Casque", 120.0, 2));
        inventory.addProduct(new Product("P002", "Souris", 35.0, 3));

        try {
            inventory.sellProduct("P001", 2);
            System.out.println("Vente effectuee.");
            inventory.sellProduct("P004", 20);
        } catch(InsufficientStockException e) {
            System.out.println("Vente refusee : " + e.getMessage());
        }

        System.out.printf("Valeur totale du stock : %.2f DT%n", inventory.getTotalInventoryValue());
        System.out.println("Produits sous le seuil de 4 unites : " + inventory.getLowStockProducts(4));
    }
}
