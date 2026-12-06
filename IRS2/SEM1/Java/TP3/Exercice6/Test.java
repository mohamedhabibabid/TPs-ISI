public class Test {
    public static void main(String[] args) {
        PersonnelUniversitaire[] personnel={
                new Etudiant(),
                new Enseignant(),
                new Administrateur(),
                new Etudiant("111", "Amira", "Ben Ali", new Adresse("12", "rue des Jasmins", "1002", "Tunis"), "amira@isi.tn", "L2"),
                new Enseignant("222", "Sami", "Trabelsi", new Adresse("5", "avenue Habib Bourguiba", "1001", "Tunis"), "sami@isi.tn", "Maitre assistant", "Informatique"),
                new Administrateur("333", "Rim", "Khalfallah", new Adresse("8", "rue de la Liberte", "4000", "Sousse"), "rim@isi.tn", "Scolarite")
        };
        for(PersonnelUniversitaire personne : personnel) System.out.println(personne);
        System.out.println("Effectif total : " + PersonnelUniversitaire.getTotal());
        System.out.println("Etudiants : " + PersonnelUniversitaire.getNombreEtudiants());
        System.out.println("Enseignants : " + PersonnelUniversitaire.getNombreEnseignants());
        System.out.println("Administrateurs : " + PersonnelUniversitaire.getNombreAdministrateurs());
        System.out.println("Avantage : l'heritage factorise les attributs communs et le polymorphisme permet un tableau unique.");
    }
}
