class Calculator<T extends Number> {

    T num1;
    T num2;

    Calculator(T num1, T num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    void calculate() {

        double a = num1.doubleValue();
        double b = num2.doubleValue();

        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));

        if (b != 0) {
            System.out.println("Division: " + (a / b));
        } else {
            System.out.println("Division not possible (Divide by zero)");
        }
    }
}

public class GenericCalculator {

    public static void main(String[] args) {

        Calculator<Integer> c1 = new Calculator<>(20, 10);

        System.out.println("Integer Calculation:");
        c1.calculate();

        System.out.println();

        Calculator<Double> c2 = new Calculator<>(20.5, 5.0);

        System.out.println("Double Calculation:");
        c2.calculate();
    }
}
