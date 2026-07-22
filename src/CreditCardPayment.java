public class CreditCardPayment extends  Payment implements Refundable  {

    public CreditCardPayment(double amount) {
        super(amount);
    }

    public CreditCardPayment() {
    }

    @Override
    public void pay() {
        System.out.println("Thanh toán bằng thẻ tín dụng!");
    }

    @Override
    public void refund() {
        System.out.printf("Hoàn lại số tiền %.2f cho quý khách qua thẻ tín dụng\n",getAmount());
    }
}
