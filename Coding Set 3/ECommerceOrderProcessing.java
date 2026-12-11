import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

public class ECommerceOrderProcessing {
    static abstract class Payment {
        private final String merchant;
        Payment(String merchant) { this.merchant = merchant; }
        public boolean processPayment(BigDecimal amount) {
            return processPayment(amount, "AUTO-REF");
        }
        public abstract boolean processPayment(BigDecimal amount, String reference);
        protected boolean valid(BigDecimal amount) {
            if (amount == null || amount.signum() <= 0) {
                System.out.println("Payment amount must be positive.");
                return false;
            }
            return true;
        }
        protected void summary(BigDecimal amount, String reference, String method) {
            System.out.println("Transaction " + reference + " | " + merchant
                    + " | " + method + " | " + amount.setScale(2, BigDecimal.ROUND_HALF_UP));
        }
    }
    static class CreditCardPayment extends Payment {
        CreditCardPayment(String merchant) { super(merchant); }
        @Override public boolean processPayment(BigDecimal amount, String reference) {
            if (!valid(amount)) return false;
            System.out.println("Authorizing credit card...");
            summary(amount, reference, "Credit card");
            return true;
        }
    }
    static class UPIPayment extends Payment {
        UPIPayment(String merchant) { super(merchant); }
        @Override public boolean processPayment(BigDecimal amount, String reference) {
            if (!valid(amount)) return false;
            System.out.println("Sending UPI payment request...");
            summary(amount, reference, "UPI");
            return true;
        }
    }
    static class NetBankingPayment extends Payment {
        NetBankingPayment(String merchant) { super(merchant); }
        @Override public boolean processPayment(BigDecimal amount, String reference) {
            if (!valid(amount)) return false;
            System.out.println("Connecting to net banking...");
            summary(amount, reference, "Net banking");
            return true;
        }
    }
    public static void main(String[] args) {
        List<Payment> payments = Arrays.asList(
            new CreditCardPayment("Java Store"),
            new UPIPayment("Java Store"),
            new NetBankingPayment("Java Store")
        );
        BigDecimal amount = new BigDecimal("1499.00");
        for (int i = 0; i < payments.size(); i++)
            payments.get(i).processPayment(amount, "ORDER-" + (i + 1));
        payments.get(0).processPayment(new BigDecimal("250.00"));
        payments.get(1).processPayment(BigDecimal.ZERO, "INVALID");
    }
}