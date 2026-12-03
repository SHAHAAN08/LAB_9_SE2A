public class HTMain {

    public static void main(String[] args) {

        Payment p;

        CashPayment cash = new CashPayment();
        CardPayment card = new CardPayment();

        p = cash;
        p.pay();

        p = card;
        p.pay();
    }
}
