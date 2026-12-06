import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class GestionBibliotheque {
    public static void main(String[] args) {
        List<Livre> catalogue=new ArrayList<>(List.of(
                new Livre("1984", "George Orwell", 1949),
                new Livre("Dune", "Frank Herbert", 1965),
                new Livre("Fondation", "Isaac Asimov", 1951),
                new Livre("La Ferme des animaux", "George Orwell", 1945),
                new Livre("Le Meilleur des mondes", "Aldous Huxley", 1932),
                new Livre("Homage to Catalonia", "George Orwell", 1938)));

        catalogue.remove(2);
        System.out.println("Taille apres suppression : " + catalogue.size());
        catalogue.sort(Comparator.comparingInt(Livre::getAnneePublication));
        System.out.println("Catalogue trie :");
        catalogue.forEach(System.out::println);

        List<String> titresOrwell=catalogue.stream()
                .filter(livre -> livre.getAuteur().equalsIgnoreCase("George Orwell"))
                .map(Livre::getTitre)
                .toList();
        System.out.println("Titres de George Orwell : " + titresOrwell);

        double moyenne=catalogue.stream().mapToInt(Livre::getAnneePublication).average().orElse(0);
        System.out.printf("Annee moyenne : %.2f%n", moyenne);
        System.out.println("Nombre final de livres : " + catalogue.size());
    }
}
