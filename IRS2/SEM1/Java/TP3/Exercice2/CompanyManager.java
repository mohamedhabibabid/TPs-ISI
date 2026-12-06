import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class CompanyManager {
    private final Map<String, Employee> employees=new HashMap<>();
    private final Map<String, Department> departments=new HashMap<>();
    private final Map<String, Project> projects=new HashMap<>();
    private final Map<String, Set<String>> employeeDepartments=new HashMap<>();
    private final Map<String, Set<String>> employeeProjects=new HashMap<>();

    public void addDepartment(String code, Department department) { departments.putIfAbsent(code, department); }
    public void addProject(Project project) { projects.putIfAbsent(project.code(), project); }

    public void addEmployee(Employee employee) {
        employees.computeIfAbsent(employee.id(), id -> employee);
    }

    public void increaseSalaryForExperiencedEmployees(LocalDate today, double percentage) {
        employees.keySet().forEach(id -> employees.computeIfPresent(id, (key, employee) -> {
            if(employee.seniorityYears(today)>3) employee.increaseSalary(percentage);
            return employee;
        }));
    }

    public void updateDepartmentBudget(String code, double budget, double maximum) {
        departments.computeIfPresent(code, (key, department) -> {
            if(budget>=0 && budget<=maximum) department.setBudget(budget);
            return department;
        });
    }

    public void mergeAcquiredEmployees(List<Employee> acquired) {
        for(Employee employee : acquired) {
            employees.merge(employee.id(), employee,
                    (current, incoming) -> incoming.salary()>current.salary() ? incoming : current);
        }
    }

    public void assignToDepartment(String employeeId, String departmentCode) {
        if(!employees.containsKey(employeeId) || !departments.containsKey(departmentCode)) {
            throw new IllegalArgumentException("Employe ou departement inconnu.");
        }
        employeeDepartments.computeIfAbsent(employeeId, id -> new HashSet<>()).add(departmentCode);
    }

    public void assignToProject(String employeeId, String projectCode) {
        if(!employees.containsKey(employeeId) || !projects.containsKey(projectCode)) {
            throw new IllegalArgumentException("Employe ou projet inconnu.");
        }
        employeeProjects.merge(employeeId, new HashSet<>(Set.of(projectCode)), (current, incoming) -> {
            current.addAll(incoming);
            return current;
        });
    }

    public void mergeProjectAssignments(Map<String, Set<String>> acquisitionAssignments) {
        acquisitionAssignments.forEach((employeeId, codes) -> employeeProjects.merge(
                employeeId, new HashSet<>(codes), (current, incoming) -> {
                    current.addAll(incoming);
                    return current;
                }));
    }

    public Map<String, Double> averageSalaryByDepartment() {
        Map<String, List<Employee>> grouped=new HashMap<>();
        employeeDepartments.forEach((employeeId, departmentCodes) -> departmentCodes.forEach(code -> {
            Employee employee=employees.get(employeeId);
            if(employee!=null) grouped.computeIfAbsent(code, key -> new ArrayList<>()).add(employee);
        }));
        return grouped.entrySet().stream().collect(Collectors.toMap(Map.Entry::getKey,
                entry -> entry.getValue().stream().mapToDouble(Employee::salary).average().orElse(0)));
    }

    public Map<String, Long> seniorityDistribution(LocalDate today) {
        return employees.values().stream().collect(Collectors.groupingBy(employee -> {
            int years=employee.seniorityYears(today);
            return years<3 ? "Moins de 3 ans" : years<10 ? "3 a 9 ans" : "10 ans ou plus";
        }, Collectors.counting()));
    }

    public Map<String, Integer> projectWorkload() {
        return employees.keySet().stream().collect(Collectors.toMap(id -> id,
                id -> employeeProjects.getOrDefault(id, Set.of()).size()));
    }

    public double totalDepartmentBudget() { return departments.values().stream().mapToDouble(Department::budget).sum(); }
    public double averageSalary() { return employees.values().stream().mapToDouble(Employee::salary).average().orElse(0); }
    public List<Employee> employees() { return List.copyOf(employees.values()); }
    public List<Project> projects() { return List.copyOf(projects.values()); }

    public static String projectStatus(Object value, LocalDate today) {
        return switch(value) {
            case Project project when project.completed() -> "Termine";
            case Project project when project.isLate(today) -> "En retard";
            case Project project when project.isDueSoon(today) -> "Echeance proche";
            case Project project -> "En cours";
            default -> "Donnee inconnue";
        };
    }

    public static String seniorCategory(Object value) {
        return switch(value) {
            case Employee employee when employee.seniorityYears(LocalDate.now())>=10
                    && employee.position().toLowerCase().contains("manager") -> "Manager senior";
            case Employee employee when employee.seniorityYears(LocalDate.now())>=10 -> "Expert senior";
            case Employee employee -> "Collaborateur";
            default -> "Donnee inconnue";
        };
    }
}
