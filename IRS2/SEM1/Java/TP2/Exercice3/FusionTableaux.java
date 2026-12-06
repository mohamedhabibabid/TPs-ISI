import java.util.Arrays;

public class FusionTableaux {
    public static int[] merge(int[] premier, int[] second) {
        int[] resultat=new int[premier.length+second.length];
        int i=0, j=0, k=0;
        while(i<premier.length && j<second.length) {
            resultat[k++]=premier[i++];
            resultat[k++]=second[j++];
        }
        while(i<premier.length) resultat[k++]=premier[i++];
        while(j<second.length) resultat[k++]=second[j++];
        return resultat;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(merge(
                new int[]{1, 2, 3, 4}, new int[]{10, 20})));
    }
}
