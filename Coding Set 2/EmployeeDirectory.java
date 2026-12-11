import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class EmployeeDirectory {
    private static class Employee {
        private final int id;
        private final String name;
        private final String department;
        private final double salary;

        Employee(int id, String name, String department, double salary) {
            this.id = id;
            this.name = name;
            this.department = department;
            this.salary = salary;
        }

        @Override
        public String toString() {
            return id + " | " + name + " | " + department + " | "
                    + String.format(java.util.Locale.US, "%.2f", salary);
        }
    }

    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1, "Aamir", "Sales", 52000));
        employees.add(new Employee(2, "Sara", "Engineering", 78000));
        employees.add(new Employee(3, "Ravi", "Engineering", 65000));
        employees.add(new Employee(4, "Mina", "Sales", 90000));
        employees.add(new Employee(5, "Dev", "Support", 48000));

        employees.sort(Comparator.comparingDouble((Employee e) -> e.salary)
                .thenComparing(e -> e.name));
        System.out.println("Employees by salary (ascending):");
        employees.forEach(System.out::println);

        employees.sort(Comparator.comparing((Employee e) -> e.name, String.CASE_INSENSITIVE_ORDER));
        System.out.println("\nEmployees by name:");
        employees.forEach(System.out::println);

        System.out.println("\nEngineering employees:");
        employees.stream().filter(e -> e.department.equalsIgnoreCase("Engineering"))
                .forEach(System.out::println);

        List<Employee> topThree = new ArrayList<>(employees);
        topThree.sort(Comparator.comparingDouble((Employee e) -> e.salary).reversed());
        System.out.println("\nTop three highest-paid employees:");
        topThree.stream().limit(3).forEach(System.out::println);
    }
}