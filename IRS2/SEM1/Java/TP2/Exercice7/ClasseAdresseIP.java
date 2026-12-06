public class ClasseAdresseIP {
    public static String determinerClasse(String adresse) {
        String[] octets=adresse.split("\\.");
        if(octets.length!=4) throw new IllegalArgumentException("Adresse IPv4 invalide.");
        int premier=-1;
        for(String octet : octets) {
            try {
                int valeur=Integer.parseInt(octet);
                if(valeur<0 || valeur>255 || octet.isEmpty()) throw new IllegalArgumentException("Adresse IPv4 invalide.");
                if(premier==-1) premier=valeur;
            } catch(NumberFormatException e) {
                throw new IllegalArgumentException("Adresse IPv4 invalide.");
            }
        }
        if(premier<=127) return "A";
        if(premier<=191) return "B";
        if(premier<=223) return "C";
        if(premier<=239) return "D";
        return "Non classee (E)";
    }

    public static void main(String[] args) {
        String adresse=args.length>0 ? args[0] : "192.168.1.1";
        System.out.println("Adresse " + adresse + " : classe " + determinerClasse(adresse));
    }
}
