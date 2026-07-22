public class EWalletPayment extends Payment implements Refundable{

    public EWalletPayment(double amount) {
        super(amount);
    }

    public EWalletPayment() {
    }

    @Override
    public void pay() {
        System.out.println("Thanh toán qua ngân hàng điện tử!");
    }

    @Override
    public void refund() {
        System.out.printf("Hoàn lại số tiền %.2f cho quý khách qua ngân hàng điện tử!\n",getAmount());
    }
}
