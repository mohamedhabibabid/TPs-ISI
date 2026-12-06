import java.time.LocalDate;

public record Project(String code, String name, LocalDate dueDate, double budget, boolean completed) {
    public Project {
        if(code==null || code.isBlank() || name==null || name.isBlank() || dueDate==null || budget<0) {
            throw new IllegalArgumentException("Donnees de projet invalides.");
        }
    }

    public boolean isLate(LocalDate today) { return !completed && dueDate.isBefore(today); }
    public boolean isDueSoon(LocalDate today) {
        return !completed && !dueDate.isBefore(today) && !dueDate.isAfter(today.plusDays(7));
    }
}
