public class Main {
    public static void main(String[] args) {
        OrderService order1 = new OrderService(new CreditCardPayment());
        order1.checkout(5000);

        OrderService order2 = new OrderService(new UpiPayment());
        order2.checkout(2000);

        OrderService order3 = new OrderService(new PaypalPayment());
        order3.checkout(3000);
    }
}
