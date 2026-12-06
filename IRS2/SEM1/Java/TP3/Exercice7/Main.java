public class Main {
    public static void main(String[] args) {
        Employe[] equipe={
                new Developpeur("Amira", 3_000, 4),
                new Manager("Sami", 4_500, 6),
                new Stagiaire("Youssef", 1_200)
        };
        double masseSalariale=0;
        for(Employe employe : equipe) {
            employe.afficherFiche();
            masseSalariale+=employe.calculerSalaire();
        }
        System.out.printf("Masse salariale totale : %.2f DT%n", masseSalariale);
    }
}
