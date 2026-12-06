import java.time.LocalDate;
import java.time.Period;

public class Employee {
    private final String id;
    private final String name;
    private final LocalDate hireDate;
    private double salary;
    private final String position;

    public Employee(String id, String name, LocalDate hireDate, double salary, String position) {
        if(id==null || id.isBlank() || name==null || name.isBlank() || hireDate==null
                || !Double.isFinite(salary) || salary<0 || position==null || position.isBlank()) {
            throw new IllegalArgumentException("Donnees d'employe invalides.");
        }
        this.id=id;
        this.name=name;
        this.hireDate=hireDate;
        this.salary=salary;
        this.position=position;
    }

    public String id() { return id; }
    public String name() { return name; }
    public LocalDate hireDate() { return hireDate; }
    public double salary() { return salary; }
    public String position() { return position; }
    public int seniorityYears(LocalDate today) { return Period.between(hireDate, today).getYears(); }
    public void increaseSalary(double percentage) { salary*=1+percentage/100.0; }

    @Override public String toString() { return name + " (" + id + ", " + position + ", " + salary + " DT)"; }
}
