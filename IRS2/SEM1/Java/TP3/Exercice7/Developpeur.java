public class Developpeur extends Employe {
    private final int nbProjets;
    public Developpeur(String nom, double salaireBase, int nbProjets) {
        super(nom, salaireBase);
        if(nbProjets<0) throw new IllegalArgumentException("Le nombre de projets ne peut pas etre negatif.");
        this.nbProjets=nbProjets;
    }
    @Override public double calculerSalaire() { return salaireBase+nbProjets*200; }
    @Override public String getPoste() { return "Developpeur"; }
}
