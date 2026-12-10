public class CreditCardPayment implements PaymentService {
    @Override
    public void paidAmount(double amount) {
        System.out.println("Payment done through Credit Card of Rupees "+amount);
    }
}
