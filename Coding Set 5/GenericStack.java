
import java.util.ArrayList;

class Stack<T> {

    ArrayList<T> list = new ArrayList<>();

    void push(T value) {
        list.add(value);
    }

    T pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return null;
        }

        return list.remove(list.size() - 1);
    }

    T peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return null;
        }

        return list.get(list.size() - 1);
    }

    boolean isEmpty() {
        return list.isEmpty();
    }
}

public class GenericStack {
    public static void main(String[] args) {

        Stack<Integer> s1 = new Stack<>();

        s1.push(10);
        s1.push(20);
        s1.push(30);

        System.out.println("Integer Stack:");
        System.out.println("Top: " + s1.peek());
        System.out.println("Removed: " + s1.pop());

        Stack<String> s2 = new Stack<>();

        s2.push("Java");
        s2.push("Python");

        System.out.println("\nString Stack:");
        System.out.println("Top: " + s2.peek());
        System.out.println("Removed: " + s2.pop());
    }
}
