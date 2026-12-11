import java.util.HashSet;
import java.util.Objects;

public class UniqueStudentRegistration {
    private static class Student {
        private final int registrationNumber;
        private final String name;

        Student(int registrationNumber, String name) {
            this.registrationNumber = registrationNumber;
            this.name = name;
        }

        @Override
        public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof Student)) return false;
            Student student = (Student) other;
            return registrationNumber == student.registrationNumber;
        }

        @Override
        public int hashCode() { return Objects.hash(registrationNumber); }

        @Override
        public String toString() { return registrationNumber + " - " + name; }
    }

    public static void main(String[] args) {
        HashSet<Student> registered = new HashSet<>();
        Student first = new Student(101, "Aamir");
        Student duplicate = new Student(101, "Aamir Khan");
        Student another = new Student(102, "Sara");

        System.out.println("Added first student: " + registered.add(first));
        System.out.println("Added duplicate registration: " + registered.add(duplicate));
        registered.add(another);
        System.out.println("Registered students:");
        for (Student student : registered) System.out.println(student);
        System.out.println("Registration 101 already exists: "
                + registered.contains(new Student(101, "Any name")));
    }
}