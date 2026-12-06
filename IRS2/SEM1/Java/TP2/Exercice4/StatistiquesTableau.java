import java.util.Arrays;
import java.util.Scanner;

public class StatistiquesTableau {
    public static void main(String[] args) {
        try(Scanner scanner=new Scanner(System.in)) {
            int n;
            do {
                System.out.print("Nombre de chiffres (entre 4 et 8) : ");
                n=scanner.nextInt();
            } while(n<4 || n>8);
            int[] chiffres=new int[n];
            for(int i=0;i<n;i++) {
                System.out.print("Chiffre " + (i+1) + " : ");
                chiffres[i]=scanner.nextInt();
            }
            afficherSansStreams(chiffres);
            afficherAvecStreams(chiffres);
        }
    }

    private static void afficherSansStreams(int[] valeurs) {
        int min=valeurs[0], max=valeurs[0], somme=0;
        for(int valeur : valeurs) {
            min=Math.min(min, valeur);
            max=Math.max(max, valeur);
            somme+=valeur;
        }
        afficher("Sans Streams", min, max, somme, valeurs.length);
    }

    private static void afficherAvecStreams(int[] valeurs) {
        int min=Arrays.stream(valeurs).min().orElseThrow();
        int max=Arrays.stream(valeurs).max().orElseThrow();
        int somme=Arrays.stream(valeurs).sum();
        afficher("Avec Streams", min, max, somme, valeurs.length);
    }

    private static void afficher(String titre, int min, int max, int somme, int taille) {
        System.out.println("--- " + titre + " ---");
        System.out.println("Maximum : " + max + "\nMinimum : " + min + "\nSomme : " + somme);
        System.out.printf("Moyenne : %.2f%n", (double)somme/taille);
    }
}
