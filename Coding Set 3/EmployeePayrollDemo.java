import java.util.Arrays;
import java.util.List;

public class EmployeePayrollDemo {
    static abstract class Employee {
        private final int id;
        private final String name;
        Employee(int id, String name) { this.id = id; this.name = name; }
        public abstract double calculateSalary();
        public void printPayroll() {
            System.out.printf("%d %-12s salary: %.2f%n", id, name, calculateSalary());
        }
    }
    static class PermanentEmployee extends Employee {
        private final double monthlySalary;
        PermanentEmployee(int id, String name, double monthlySalary) {
            super(id, name); this.monthlySalary = monthlySalary;
        }
        @Override public double calculateSalary() { return monthlySalary; }
    }
    static class ContractEmployee extends Employee {
        private final double hours;
        private final double hourlyRate;
        ContractEmployee(int id, String name, double hours, double hourlyRate) {
            super(id, name); this.hours = hours; this.hourlyRate = hourlyRate;
        }
        @Override public double calculateSalary() { return hours * hourlyRate; }
    }
    static class CommissionEmployee extends Employee {
        private final double sales;
        private final double commissionRate;
        CommissionEmployee(int id, String name, double sales, double commissionRate) {
            super(id, name); this.sales = sales; this.commissionRate = commissionRate;
        }
        @Override public double calculateSalary() { return sales * commissionRate; }
        public double calculateSalary(double incentive) { return calculateSalary() + incentive; }
    }
    public static void main(String[] args) {
        List<Employee> payroll = Arrays.asList(
            new PermanentEmployee(1, "Aamir", 50000),
            new ContractEmployee(2, "Sara", 160, 400),
            new CommissionEmployee(3, "Ravi", 100000, 0.08)
        );
        System.out.println("Payroll report:");
        for (Employee employee : payroll) employee.printPayroll();
        CommissionEmployee salesEmployee = (CommissionEmployee) payroll.get(2);
        System.out.printf("Ravi with incentive: %.2f%n", salesEmployee.calculateSalary(5000));
    }
}
