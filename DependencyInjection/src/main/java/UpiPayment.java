public class UpiPayment implements PaymentService {
    @Override
    public void paidAmount(double amount) {
        System.out.println("Payment done through UPI of Rupees "+amount);
    }
}
