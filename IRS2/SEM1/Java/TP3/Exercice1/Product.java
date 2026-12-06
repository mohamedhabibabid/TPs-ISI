public record Product(String id, String name, double price, int quantity) {
    public Product {
        if(id == null || id.isBlank() || name == null || name.isBlank()) {
            throw new IllegalArgumentException("L'identifiant et le nom sont obligatoires.");
        }
        if(!Double.isFinite(price) || price < 0 || quantity < 0) {
            throw new IllegalArgumentException("Le prix et la quantite doivent etre positifs ou nuls.");
        }
    }

    public Product withQuantity(int nouvelleQuantite) {
        return new Product(id, name, price, nouvelleQuantite);
    }
}
