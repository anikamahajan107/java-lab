import java.util.Scanner;

public class StudentResultManagement {
    private static class Student {
        private final int rollNumber;
        private final String name;
        private final int subject1;
        private final int subject2;
        private final int subject3;

        Student(int rollNumber, String name, int subject1, int subject2, int subject3) {
            if (!validMark(subject1) || !validMark(subject2) || !validMark(subject3)) {
                throw new IllegalArgumentException("Each mark must be between 0 and 100.");
            }
            this.rollNumber = rollNumber;
            this.name = name;
            this.subject1 = subject1;
            this.subject2 = subject2;
            this.subject3 = subject3;
        }

        private static boolean validMark(int mark) { return mark >= 0 && mark <= 100; }
        public int getRollNumber() { return rollNumber; }
        public String getName() { return name; }
        public int getTotalMarks() { return subject1 + subject2 + subject3; }
        public double getPercentage() { return getTotalMarks() / 3.0; }
        public String getGrade() {
            double percentage = getPercentage();
            if (percentage >= 90) return "A";
            if (percentage >= 75) return "B";
            if (percentage >= 60) return "C";
            return "D";
        }

        public void displayResult() {
            System.out.println("Roll Number: " + getRollNumber());
            System.out.println("Name: " + getName());
            System.out.println("Total Marks: " + getTotalMarks() + " / 300");
            System.out.printf("Percentage: %.1f%%\n", getPercentage());
            System.out.println("Grade: " + getGrade());
        }
    }

    public static void main(String[] args) {
        Student student = new Student(101, "Aamir", 80, 85, 90);
        student.displayResult();
    }
}