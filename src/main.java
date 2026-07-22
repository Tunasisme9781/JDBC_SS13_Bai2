public class main {
    public static void main(String[] args) {
        Payment[] payments = new Payment[4];
        payments[0] = new CashPayment(2000000);
        payments[1] = new CreditCardPayment(1000000000);
        payments[2] = new EWalletPayment(2000000000);
        for (Payment payment : payments) {
            System.out.println("");
            if(payment != null) {
                payment.pay();
                if(payment instanceof Refundable) {
                    ((Refundable) payment).refund();
                }
            }

        }
    }
}
