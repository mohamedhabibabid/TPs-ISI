public class Manager extends Employe {
    private final int nbEmployes;
    public Manager(String nom, double salaireBase, int nbEmployes) {
        super(nom, salaireBase);
        if(nbEmployes<0) throw new IllegalArgumentException("Le nombre d'employes ne peut pas etre negatif.");
        this.nbEmployes=nbEmployes;
    }
    @Override public double calculerSalaire() { return salaireBase+nbEmployes*150; }
    @Override public String getPoste() { return "Manager"; }
}
