public class PaypalPayment implements PaymentService {
    @Override
    public void paidAmount(double amount){
        System.out.println("Payment done through PayPal of Rupees "+amount);
    }
}
