public class OverloadOverridePrediction {
    static class A {
        void show(Object value) { System.out.println("A-Object"); }
    }
    static class B extends A {
        @Override void show(Object value) { System.out.println("B-Object"); }
        void show(String value) { System.out.println("B-String"); }
    }
    public static void main(String[] args) {
        A a = new B();
        String text = "hello";
        Object object = text;
        a.show(text);       // A exposes only show(Object); runtime dispatch calls B.show(Object).
        a.show(object);     // Same signature, overridden implementation in B.
        a.show(null);       // Through A, only show(Object) is considered.
        B b = new B();
        b.show(text);       // B.show(String) is the more specific overload.
        b.show(null);       // Also selects B.show(String).
    }
}
