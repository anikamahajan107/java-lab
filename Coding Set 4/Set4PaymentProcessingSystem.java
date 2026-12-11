public class Set4PaymentProcessingSystem {
    interface Payment {
        void makePayment(double amount);
        void generateReceipt();
    }
    static class CreditCardPayment implements Payment {
        private double lastAmount;
        @Override public void makePayment(double amount) {
            lastAmount = amount;
            System.out.printf("Charged %.2f to the credit card.%n", amount);
        }
        @Override public void generateReceipt() {
            System.out.printf("Credit card receipt: %.2f%n", lastAmount);
        }
    }
    static class UPIPayment implements Payment {
        private double lastAmount;
        @Override public void makePayment(double amount) {
            lastAmount = amount;
            System.out.printf("Sent UPI payment of %.2f.%n", amount);
        }
        @Override public void generateReceipt() {
            System.out.printf("UPI receipt: %.2f%n", lastAmount);
        }
    }
    static class CashPayment implements Payment {
        private double lastAmount;
        @Override public void makePayment(double amount) {
            lastAmount = amount;
            System.out.printf("Accepted cash payment of %.2f.%n", amount);
        }
        @Override public void generateReceipt() {
            System.out.printf("Cash receipt: %.2f%n", lastAmount);
        }
    }
    public static void main(String[] args) {
        Payment[] payments = { new CreditCardPayment(), new UPIPayment(), new CashPayment() };
        double[] amounts = { 1200, 650, 300 };
        for (int i = 0; i < payments.length; i++) {
            Payment payment = payments[i];
            payment.makePayment(amounts[i]);
            payment.generateReceipt();
            System.out.println();
        }
    }
}