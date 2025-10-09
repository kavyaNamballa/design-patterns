package design_patterns.behavioral.strategy;

public class Main {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();
        cart.setPaymentStrategy(new CreditCardPayment("1234 6788 1234 1234", "12/32","123"));
        cart.checkout(1000);
        cart.setPaymentStrategy(new PayPalPayment("abs@gmial.com","adsfasd"));
        cart.checkout(1000);
    }
}
