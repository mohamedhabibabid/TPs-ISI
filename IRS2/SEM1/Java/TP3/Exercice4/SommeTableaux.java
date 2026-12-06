import java.util.Arrays;

public class SommeTableaux {
    public static int[] calculerSomme(int[] premier, int[] second) {
        if(premier==null || second==null || premier.length!=second.length) {
            throw new IllegalArgumentException("Les deux tableaux doivent exister et avoir la meme taille.");
        }
        int[] somme=new int[premier.length];
        for(int i=0;i<somme.length;i++) somme[i]=premier[i]+second[i];
        return somme;
    }

    public static void main(String[] args) {
        int[] resultat=calculerSomme(new int[]{1, 2, 3}, new int[]{4, 5, 6});
        System.out.println(Arrays.toString(resultat));
    }
}
