import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        LocalDate today=LocalDate.now();
        CompanyManager company=new CompanyManager();
        company.addDepartment("IT", new Department("Informatique", "Tunis", 100_000));
        company.addDepartment("RH", new Department("Ressources humaines", "Tunis", 60_000));
        Employee a=new Employee("E01", "Amira Ben Ali", today.minusYears(6), 3_200, "Developpeuse");
        Employee b=new Employee("E02", "Youssef Trabelsi", today.minusYears(2), 2_500, "Manager");
        company.addEmployee(a);
        company.addEmployee(b);
        company.addProject(new Project("PR1", "Portail", today.plusDays(4), 15_000, false));
        company.addProject(new Project("PR2", "Migration", today.minusDays(2), 8_000, false));
        company.assignToDepartment("E01", "IT");
        company.assignToDepartment("E02", "IT");
        company.assignToProject("E01", "PR1");
        company.mergeProjectAssignments(Map.of("E01", Set.of("PR2"), "E02", Set.of("PR1")));
        company.increaseSalaryForExperiencedEmployees(today, 5);
        company.updateDepartmentBudget("IT", 110_000, 150_000);
        company.mergeAcquiredEmployees(List.of(new Employee("E03", "Sana Khelifi", today.minusYears(12), 4_100, "Manager")));

        System.out.println("Employes : " + company.employees());
        System.out.println("Salaire moyen par departement : " + company.averageSalaryByDepartment());
        System.out.println("Repartition par anciennete : " + company.seniorityDistribution(today));
        System.out.println("Charge de projets : " + company.projectWorkload());
        System.out.printf("Salaire moyen : %.2f DT | Budget total : %.2f DT%n",
                company.averageSalary(), company.totalDepartmentBudget());
        for(Project project : company.projects()) {
            System.out.println(project.name() + " : " + CompanyManager.projectStatus(project, today));
        }
        for(Employee employee : company.employees()) {
            System.out.println(employee.name() + " : " + CompanyManager.seniorCategory(employee));
        }
    }
}
