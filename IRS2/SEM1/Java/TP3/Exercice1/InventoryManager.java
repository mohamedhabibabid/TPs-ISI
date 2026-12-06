import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class InventoryManager {
    private final Map<String, Product> products=new LinkedHashMap<>();

    public void addProduct(Product product) {
        products.merge(product.id(), product, (ancien, nouveau) -> {
            return ancien.withQuantity(Math.addExact(ancien.quantity(), nouveau.quantity()));
        });
    }

    public void sellProduct(String id, int quantityRequested) throws InsufficientStockException {
        if(quantityRequested<=0) throw new IllegalArgumentException("La quantite vendue doit etre positive.");
        Product product=products.get(id);
        if(product==null) throw new InsufficientStockException("Produit introuvable : " + id);
        if(product.quantity()<quantityRequested) {
            throw new InsufficientStockException("Stock insuffisant pour " + product.name()
                    + " (disponible : " + product.quantity() + ").");
        }
        products.put(id, product.withQuantity(product.quantity()-quantityRequested));
    }

    public double getTotalInventoryValue() {
        return products.values().stream().mapToDouble(p -> p.price()*p.quantity()).sum();
    }

    public List<Product> getLowStockProducts(int threshold) {
        if(threshold<0) throw new IllegalArgumentException("Le seuil ne peut pas etre negatif.");
        return products.values().stream().filter(p -> p.quantity()<threshold).toList();
    }

    public List<Product> getProducts() {
        return new ArrayList<>(products.values());
    }
}
