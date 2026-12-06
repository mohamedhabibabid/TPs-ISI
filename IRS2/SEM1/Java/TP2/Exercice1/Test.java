public class Test {
    public static void main(String[] args) {
        Etudiant etudiant1=new Etudiant("12345678", "Ben Ali", "Amira", "12",
                "rue des Jasmins", "Tunis", "1ere annee", new double[]{14, 16, 12, 15, 13});
        Etudiant etudiant2=new Etudiant("87654321", "Trabelsi", "Youssef", "8",
                "avenue de la Liberte", "Sousse", "2eme annee", new double[]{10, 11, 9, 13, 15});
        System.out.println(etudiant1);
        System.out.println("\n" + etudiant2);
    }
}
