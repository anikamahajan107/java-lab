public class Set4GenericMaximum {
    public static <T extends Comparable<T>> T findMaximum(T first, T second, T third) {
        T maximum = first;
        if (second.compareTo(maximum) > 0) maximum = second;
        if (third.compareTo(maximum) > 0) maximum = third;
        return maximum;
    }
    public static void main(String[] args) {
        System.out.println("Maximum integer: " + findMaximum(12, 7, 30));
        System.out.println("Maximum double: " + findMaximum(2.5, 9.75, 4.0));
        System.out.println("Maximum string: " + findMaximum("pear", "apple", "orange"));
    }
}