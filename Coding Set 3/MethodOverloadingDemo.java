public class MethodOverloadingDemo {
    static class Calculator {
        String calculate(int a, int b) { return "calculate(int, int): " + (a + b); }
        String calculate(double a, double b) { return "calculate(double, double): " + (a + b); }
        String calculate(long a, long b) { return "calculate(long, long): " + (a + b); }
        String calculate(int a, double b) { return "calculate(int, double): " + (a + b); }
    }
    public static void main(String[] args) {
        Calculator c = new Calculator();
        int i = 10; long l = 20L; float f = 20.5f; double d = 4.5;
        System.out.println(c.calculate(i, 20));        // exact int,int
        System.out.println(c.calculate(i, l));         // long,long
        System.out.println(c.calculate(i, f));         // int,double
        System.out.println(c.calculate(l, 2L));        // long,long
        System.out.println(c.calculate(d, 3.0));       // double,double
        System.out.println(c.calculate(10, 20.5f));    // int,double
        
    }
}