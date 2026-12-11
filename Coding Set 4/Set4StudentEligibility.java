public class Set4StudentEligibility {
    static class InvalidAgeException extends Exception {
        InvalidAgeException(String message) { super(message); }
    }
    static class Student {
        private final String name;
        private final int age;
        Student(String name, int age) { this.name = name; this.age = age; }
        public void checkEligibility() throws InvalidAgeException {
            if (age < 18) throw new InvalidAgeException(name + " is under 18.");
            System.out.println("Student is Eligible: " + name);
        }
    }
    public static void main(String[] args) {
        Student[] students = { new Student("Aamir", 17), new Student("Sara", 19) };
        for (Student student : students) {
            try {
                student.checkEligibility();
            } catch (InvalidAgeException exception) {
                System.out.println("Not eligible: " + exception.getMessage());
            }
        }
    }
}