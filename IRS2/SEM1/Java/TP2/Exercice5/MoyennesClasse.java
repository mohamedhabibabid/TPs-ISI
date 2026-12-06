import java.util.Scanner;

public class MoyennesClasse {
    public static void main(String[] args) {
        try(Scanner scanner=new Scanner(System.in)) {
            System.out.print("Nombre d'etudiants : ");
            int etudiants=scanner.nextInt();
            System.out.print("Nombre de matieres : ");
            int matieres=scanner.nextInt();
            if(etudiants<=0 || matieres<=0) throw new IllegalArgumentException("Les dimensions doivent etre positives.");
            double[][] notes=new double[etudiants][matieres];
            for(int i=0;i<etudiants;i++) {
                for(int j=0;j<matieres;j++) {
                    do {
                        System.out.printf("Note etudiant %d, matiere %d (0-20) : ", i+1, j+1);
                        notes[i][j]=scanner.nextDouble();
                    } while(notes[i][j]<0 || notes[i][j]>20);
                }
            }
            for(int i=0;i<etudiants;i++) {
                double somme=0;
                for(int j=0;j<matieres;j++) somme+=notes[i][j];
                System.out.printf("Moyenne etudiant %d : %.2f%n", i+1, somme/matieres);
            }
            for(int j=0;j<matieres;j++) {
                double somme=0;
                for(int i=0;i<etudiants;i++) somme+=notes[i][j];
                System.out.printf("Moyenne matiere %d : %.2f%n", j+1, somme/etudiants);
            }
        }
    }
}
