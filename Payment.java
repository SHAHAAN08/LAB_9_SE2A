class Payment {

    void pay() {
        System.out.println("Processing payment");
    }
}
class CashPayment extends Payment {

    @Override
    void pay() {
        System.out.println("Payment completed using Cash");
    }
}
class CardPayment extends Payment {

    @Override
    void pay() {
        System.out.println("Payment completed using Card");
    }
}
