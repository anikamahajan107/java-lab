import java.math.BigDecimal;
import java.math.RoundingMode;

public class EmployeeSalaryManagement {
    private static class Employee {
        private final int employeeId;
        private final String name;
        private final BigDecimal basicSalary;

        Employee(int employeeId, String name, BigDecimal basicSalary) {
            if (basicSalary == null || basicSalary.signum() < 0) {
                throw new IllegalArgumentException("Basic salary cannot be negative.");
            }
            this.employeeId = employeeId;
            this.name = name;
            this.basicSalary = basicSalary;
        }

        private BigDecimal grossSalary() {
            BigDecimal hra = basicSalary.multiply(new BigDecimal("0.20"));
            BigDecimal da = basicSalary.multiply(new BigDecimal("0.10"));
            BigDecimal bonus = basicSalary.compareTo(new BigDecimal("50000")) > 0
                    ? basicSalary.multiply(new BigDecimal("0.05")) : BigDecimal.ZERO;
            return basicSalary.add(hra).add(da).add(bonus);
        }

        public void displaySalary() {
            System.out.println("Employee ID: " + employeeId + ", Name: " + name
                    + ", Basic: " + format(basicSalary) + ", Gross: " + format(grossSalary()));
        }

        private static String format(BigDecimal amount) {
            return amount.setScale(2, RoundingMode.HALF_UP).toPlainString();
        }
    }

    private static Employee higherPaid(Employee first, Employee second) {
        return first.grossSalary().compareTo(second.grossSalary()) >= 0 ? first : second;
    }

    public static void main(String[] args) {
        Employee first = new Employee(1, "Aamir", new BigDecimal("45000"));
        Employee second = new Employee(2, "Sara", new BigDecimal("60000"));
        Employee third = new Employee(3, "Ravi", new BigDecimal("52000"));

        first.displaySalary();
        second.displaySalary();
        third.displaySalary();
        System.out.println("Higher gross salary between Aamir and Sara:");
        higherPaid(first, second).displaySalary();
    }
}