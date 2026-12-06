import java.security.SecureRandom;

public class GenerateurMotDePasse {
    private static final SecureRandom ALEATOIRE=new SecureRandom();
    private static final String MAJUSCULES="ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String MINUSCULES="abcdefghijklmnopqrstuvwxyz";
    private static final String CHIFFRES="0123456789";
    private static final String SYMBOLES="!@#$%^&*()-_=+?";
    private static final String TOUS=MAJUSCULES+MINUSCULES+CHIFFRES+SYMBOLES;

    public static String generer(int longueur) {
        if(longueur<8) throw new IllegalArgumentException("La longueur minimale est 8.");
        StringBuilder motDePasse=new StringBuilder(longueur);
        motDePasse.append(caractere(MAJUSCULES));
        motDePasse.append(caractere(CHIFFRES));
        motDePasse.append(caractere(SYMBOLES));
        while(motDePasse.length()<longueur) motDePasse.append(caractere(TOUS));
        for(int i=motDePasse.length()-1;i>0;i--) {
            int j=ALEATOIRE.nextInt(i+1);
            char temporaire=motDePasse.charAt(i);
            motDePasse.setCharAt(i, motDePasse.charAt(j));
            motDePasse.setCharAt(j, temporaire);
        }
        return motDePasse.toString();
    }

    private static char caractere(String alphabet) {
        return alphabet.charAt(ALEATOIRE.nextInt(alphabet.length()));
    }

    public static String evaluerForce(String motDePasse) {
        boolean majuscule=motDePasse.chars().anyMatch(Character::isUpperCase);
        boolean minuscule=motDePasse.chars().anyMatch(Character::isLowerCase);
        boolean chiffre=motDePasse.chars().anyMatch(Character::isDigit);
        boolean symbole=motDePasse.chars().anyMatch(c -> !Character.isLetterOrDigit(c));
        int criteres=(majuscule?1:0)+(minuscule?1:0)+(chiffre?1:0)+(symbole?1:0);
        if(motDePasse.length()>=12 && criteres==4) return "Tres fort";
        if(motDePasse.length()>=10 && criteres>=3) return "Fort";
        if(motDePasse.length()>=8 && criteres>=2) return "Moyen";
        return "Faible";
    }

    public static void main(String[] args) {
        String motDePasse=generer(10);
        System.out.println("Mot de passe genere : " + motDePasse);
        System.out.println("Force du mot de passe : " + evaluerForce(motDePasse));
    }
}
