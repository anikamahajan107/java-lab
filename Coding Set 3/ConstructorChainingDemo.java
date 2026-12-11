public class ConstructorChainingDemo {
    static class Person {
        private final String name;
        private final int age;
        Person(String name, int age) {
            this.name = name; this.age = age;
            System.out.println("Person constructor");
        }
        void displayPerson() { System.out.println("Name: " + name + ", Age: " + age); }
    }
    static class Employee extends Person {
        private final int employeeId;
        Employee(String name, int age, int employeeId) {
            super(name, age); // super(...) must be the first constructor statement.
            this.employeeId = employeeId;
            System.out.println("Employee constructor");
        }
        void displayEmployee() {
            displayPerson();
            System.out.println("Employee ID: " + employeeId);
        }
    }
    static class Developer extends Employee {
        private final String language;
        private final String project;
        Developer(String name, int age, int employeeId, String language, String project) {
            super(name, age, employeeId);
            this.language = language; this.project = project;
            System.out.println("Developer constructor");
        }
        void displayAll() {
            displayEmployee();
            System.out.println("Language: " + language + ", Project: " + project);
        }
    }
    public static void main(String[] args) {
        Developer developer = new Developer("Aamir", 25, 1001, "Java", "Library App");
        System.out.println("\nDeveloper details:");
        developer.displayAll();
    }
}
