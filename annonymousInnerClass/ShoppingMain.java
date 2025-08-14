package annonymousInnerClass;

public class ShoppingMain {
    public static void main(String[] args) {
        ShoppingCart shoppingCart = new ShoppingCart(534);

        shoppingCart.processPayment(new Payment() {
            @Override
            public void pay(double amount) {
                System.out.println("paid "+ amount+" using upi");
            }
        });

        ShoppingCart shoppingCart2 = new ShoppingCart(7534);

        shoppingCart2.processPayment((amount) -> {
            {
                System.out.println("paid "+ amount+" using upi");
            }
        });
    }
}
