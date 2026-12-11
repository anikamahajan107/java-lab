import java.util.ArrayList;
public class Set4WrapperAutoboxing {
    public static void main(String[] args) {
        int primitive = 25;
        Integer boxed = primitive;          // Autoboxing
        int unboxed = boxed;                // Unboxing
        System.out.println("Primitive: " + primitive);
        System.out.println("Integer object: " + boxed);
        System.out.println("Unboxed value: " + unboxed);

        ArrayList<Integer> values = new ArrayList<>();
        values.add(10); values.add(20); values.add(30); values.add(40); values.add(50);
        int sum = 0;
        for (Integer value : values) sum += value;
        System.out.println("Values: " + values);
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + (sum / (double) values.size()));

        int parsedInteger = Integer.parseInt("123");
        double parsedDouble = Double.parseDouble("45.67");
        String text = Integer.toString(parsedInteger);
        System.out.println("Parsed int: " + parsedInteger);
        System.out.println("Parsed double: " + parsedDouble);
        System.out.println("Integer as text: " + text);
    }
}