import java.util.InputMismatchException;
import java.util.Scanner;

public class Set4MultipleExceptionHandling {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Enter the numerator: ");
            double numerator = scanner.nextDouble();
            System.out.print("Enter the denominator: ");
            double denominator = scanner.nextDouble();
            if (denominator == 0.0) throw new ArithmeticException("Cannot divide by zero.");
            System.out.println("Result: " + (numerator / denominator));
        } catch (InputMismatchException exception) {
            System.out.println("Please enter numeric values.");
        } catch (ArithmeticException exception) {
            System.out.println(exception.getMessage());
        } finally {
            System.out.println("Program Execution Completed");
        }
    }
}