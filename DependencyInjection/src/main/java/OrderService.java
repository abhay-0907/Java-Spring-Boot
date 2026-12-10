public class OrderService {

    PaymentService paymentService;
    OrderService(PaymentService paymentService){
        this.paymentService = paymentService;
    }

    void checkout(double amount){
        System.out.println("Checkout Completed");
        paymentService.paidAmount(amount);
    }
}
