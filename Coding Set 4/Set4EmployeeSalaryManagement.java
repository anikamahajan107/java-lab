public class Set4EmployeeSalaryManagement {
    static abstract class Employee {
        private final String name;
        private final int employeeId;
        Employee(String name, int employeeId) { this.name = name; this.employeeId = employeeId; }
        public abstract double calculateSalary();
        public void displayDetails() {
            System.out.println("Name: " + name + ", Employee ID: " + employeeId);
            System.out.printf("Salary: %.2f%n", calculateSalary());
        }
    }
    static class PermanentEmployee extends Employee {
        private final double basic, hra, da;
        PermanentEmployee(String name, int id, double basic, double hra, double da) {
            super(name, id); this.basic = basic; this.hra = hra; this.da = da;
        }
        @Override public double calculateSalary() { return basic + hra + da; }
    }
    static class ContractEmployee extends Employee {
        private final double hours, hourlyRate;
        ContractEmployee(String name, int id, double hours, double hourlyRate) {
            super(name, id); this.hours = hours; this.hourlyRate = hourlyRate;
        }
        @Override public double calculateSalary() { return hours * hourlyRate; }
    }
    public static void main(String[] args) {
        Employee[] employees = {
            new PermanentEmployee("Aamir", 1, 40000, 8000, 4000),
            new ContractEmployee("Sara", 2, 120, 500)
        };
        for (Employee employee : employees) employee.displayDetails();
    }
}