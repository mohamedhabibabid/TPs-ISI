import java.util.Scanner;

public class Calculatrice {
    public static void main(String[] args) {
        try(Scanner scanner=new Scanner(System.in)) {
            boolean continuer=true;
            while(continuer) {
                System.out.print("Entrez le 1er chiffre : ");
                double a=scanner.nextDouble();
                System.out.print("Entrez le 2eme chiffre : ");
                double b=scanner.nextDouble();
                System.out.print("Entrez l'operateur (+, -, *, /) : ");
                char operateur=scanner.next().charAt(0);
                switch(operateur) {
                    case '+' -> System.out.println("Le resultat est : " + (a+b));
                    case '-' -> System.out.println("Le resultat est : " + (a-b));
                    case '*' -> System.out.println("Le resultat est : " + (a*b));
                    case '/' -> {
                        if(b==0) System.out.println("Division par zero impossible.");
                        else System.out.println("Le resultat est : " + (a/b));
                    }
                    default -> System.out.println("Operateur invalide.");
                }
                System.out.print("Voulez-vous effectuer une autre operation ? (o/n) : ");
                continuer=scanner.next().equalsIgnoreCase("o");
            }
        }
    }
}
