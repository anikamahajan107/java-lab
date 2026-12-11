import java.util.Comparator;
import java.util.PriorityQueue;

public class HospitalPatientQueue {
    private static class Patient {
        private final int patientId;
        private final String name;
        private final int priority;
        private final long arrivalOrder;

        Patient(int patientId, String name, int priority, long arrivalOrder) {
            if (priority < 1 || priority > 3) {
                throw new IllegalArgumentException("Priority must be 1, 2, or 3.");
            }
            this.patientId = patientId;
            this.name = name;
            this.priority = priority;
            this.arrivalOrder = arrivalOrder;
        }

        @Override
        public String toString() {
            return "Patient " + name + " (ID " + patientId + ") - Priority " + priority;
        }
    }

    public static void main(String[] args) {
        Comparator<Patient> order = Comparator.comparingInt((Patient p) -> p.priority)
                .thenComparingLong(p -> p.arrivalOrder);
        PriorityQueue<Patient> queue = new PriorityQueue<>(order);

        queue.add(new Patient(1, "A", 1, 0));
        queue.add(new Patient(2, "B", 2, 1));
        queue.add(new Patient(3, "C", 1, 2));
        queue.add(new Patient(4, "D", 3, 3));

        System.out.println("Patients processed in order:");
        while (!queue.isEmpty()) System.out.println(queue.remove());
    }
}