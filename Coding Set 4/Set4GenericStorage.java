public class Set4GenericStorage {
    static class Box<T> {
        private T value;
        Box(T value) { this.value = value; }
        public void setValue(T value) { this.value = value; }
        public T getValue() { return value; }
    }
    public static void main(String[] args) {
        Box<Integer> integerBox = new Box<>(42);
        Box<String> stringBox = new Box<>("Hello, Java");
        Box<Double> doubleBox = new Box<>(3.14);
        integerBox.setValue(100);
        System.out.println("Integer: " + integerBox.getValue());
        System.out.println("String: " + stringBox.getValue());
        System.out.println("Double: " + doubleBox.getValue());
    }
}