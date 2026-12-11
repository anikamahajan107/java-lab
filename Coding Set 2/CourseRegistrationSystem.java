import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class CourseRegistrationSystem {
    private static class Course {
        private final String code;
        private final String name;
        private final int capacity;

        Course(String code, String name, int capacity) {
            this.code = code;
            this.name = name;
            this.capacity = capacity;
        }
    }

    private static class Student {
        private final String id;
        private final String name;

        Student(String id, String name) { this.id = id; this.name = name; }
        @Override
        public String toString() { return id + " - " + name; }
    }

    private final HashMap<String, Course> courses = new HashMap<>();
    private final HashMap<String, ArrayList<Student>> registrations = new HashMap<>();

    public boolean addCourse(Course course) {
        if (course.capacity < 0 || courses.containsKey(course.code)) return false;
        courses.put(course.code, course);
        registrations.put(course.code, new ArrayList<>());
        return true;
    }

    public boolean registerStudent(String courseCode, Student student) {
        Course course = courses.get(courseCode);
        ArrayList<Student> enrolled = registrations.get(courseCode);
        if (course == null || enrolled == null) {
            System.out.println("Course not found: " + courseCode);
            return false;
        }
        for (Student current : enrolled) {
            if (current.id.equals(student.id)) {
                System.out.println(student.name + " is already registered in " + courseCode + ".");
                return false;
            }
        }
        if (enrolled.size() >= course.capacity) {
            System.out.println("Course is full: " + courseCode);
            return false;
        }
        enrolled.add(student);
        return true;
    }

    public void displayStudents(String courseCode) {
        Course course = courses.get(courseCode);
        if (course == null) {
            System.out.println("Course not found: " + courseCode);
            return;
        }
        System.out.println(course.code + " - " + course.name + " students:");
        for (Student student : registrations.get(courseCode)) System.out.println(student);
    }

    public static void main(String[] args) {
        CourseRegistrationSystem system = new CourseRegistrationSystem();
        system.addCourse(new Course("CS101", "Java Programming", 2));
        system.addCourse(new Course("MA101", "Mathematics", 3));

        Student aamir = new Student("S101", "Aamir");
        system.registerStudent("CS101", aamir);
        system.registerStudent("CS101", new Student("S102", "Sara"));
        system.registerStudent("CS101", new Student("S101", "Aamir Khan"));
        system.registerStudent("CS101", new Student("S103", "Ravi"));
        system.registerStudent("MA101", aamir);
        system.displayStudents("CS101");
        system.displayStudents("MA101");
    }
}