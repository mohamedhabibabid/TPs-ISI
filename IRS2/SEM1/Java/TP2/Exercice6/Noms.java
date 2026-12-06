import java.util.Arrays;
import java.util.Comparator;

public class Noms {
    public static void main(String[] args) {
        String[] noms={"Amira", "Youssef", "Sana", "Mohamed", "Rim"};
        String plusLong="";
        int total=0;
        for(String nom : noms) {
            System.out.println(nom + " : " + nom.length() + " caracteres");
            if(nom.length()>plusLong.length()) plusLong=nom;
            total+=nom.length();
        }
        System.out.println("Nom le plus long : " + plusLong);
        System.out.printf("Longueur moyenne : %.2f%n", (double)total/noms.length);
        Arrays.sort(noms, Comparator.comparingInt(String::length).reversed());
        System.out.println("Tri descendant par longueur : " + Arrays.toString(noms));
    }
}
