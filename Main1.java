interface IPaymentProcessor {
    void processPayment(double amount);
}
class PayPalPaymentProcessor implements IPaymentProcessor {
    @Override
    public void processPayment(double amount) {
        System.out.println("PayPal арқылы төлем өңделді: " + amount + " тг");
    }
}
class StripePaymentService {
    public void makeTransaction(double totalAmount) {
        System.out.println("Stripe жүйесі арқылы төлем жасалды: " + totalAmount + " тг");
    }
}
class StripePaymentAdapter implements IPaymentProcessor {
    private StripePaymentService stripeService;

    public StripePaymentAdapter(StripePaymentService stripeService) {
        this.stripeService = stripeService;
    }

    @Override
    public void processPayment(double amount) {
        stripeService.makeTransaction(amount);
    }
}
class KaspiPayService {
    public void sendMoney(double sum) {
        System.out.println("Kaspi Pay арқылы төлем өтті: " + sum + " тг");
    }
}
class KaspiPayAdapter implements IPaymentProcessor {
    private KaspiPayService kaspiPayService;

    public KaspiPayAdapter(KaspiPayService kaspiPayService) {
        this.kaspiPayService = kaspiPayService;
    }

    @Override
    public void processPayment(double amount) {
        kaspiPayService.sendMoney(amount);
    }
}
public class Main1 {
    public static void main(String[] args) {
        IPaymentProcessor paypal = new PayPalPaymentProcessor();
        paypal.processPayment(5000);

        StripePaymentService stripeService = new StripePaymentService();
        IPaymentProcessor stripeAdapter = new StripePaymentAdapter(stripeService);
        stripeAdapter.processPayment(7500);

        KaspiPayService kaspiService = new KaspiPayService();
        IPaymentProcessor kaspiAdapter = new KaspiPayAdapter(kaspiService);
        kaspiAdapter.processPayment(10000);
    }
}
