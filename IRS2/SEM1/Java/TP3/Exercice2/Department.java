public class Department {
    private final String name;
    private final String location;
    private double budget;

    public Department(String name, String location, double budget) {
        if(name==null || name.isBlank() || location==null || location.isBlank() || budget<0) {
            throw new IllegalArgumentException("Donnees de departement invalides.");
        }
        this.name=name;
        this.location=location;
        this.budget=budget;
    }

    public String name() { return name; }
    public String location() { return location; }
    public double budget() { return budget; }
    public void setBudget(double budget) {
        if(budget<0) throw new IllegalArgumentException("Le budget ne peut pas etre negatif.");
        this.budget=budget;
    }

    @Override public String toString() { return name + " (" + location + ", budget=" + budget + " DT)"; }
}
