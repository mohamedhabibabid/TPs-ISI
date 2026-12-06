public class Stagiaire extends Employe {
    public Stagiaire(String nom, double salaireBase) { super(nom, salaireBase); }
    @Override public double calculerSalaire() { return salaireBase*0.5; }
    @Override public String getPoste() { return "Stagiaire"; }
}
