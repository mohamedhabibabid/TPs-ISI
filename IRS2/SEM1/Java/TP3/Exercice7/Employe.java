public abstract class Employe {
    protected final String nom;
    protected final double salaireBase;

    protected Employe(String nom, double salaireBase) {
        if(nom==null || nom.isBlank() || !Double.isFinite(salaireBase) || salaireBase<=0) {
            throw new IllegalArgumentException("Le nom est obligatoire et le salaire doit etre positif.");
        }
        this.nom=nom;
        this.salaireBase=salaireBase;
    }

    public abstract double calculerSalaire();
    public abstract String getPoste();

    public void afficherFiche() {
        System.out.printf("%s - %s - Salaire : %.2f DT%n", nom, getPoste(), calculerSalaire());
    }
}
