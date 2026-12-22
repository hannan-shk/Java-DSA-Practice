package newOOPS.Interface;

interface Payment {
    void pay(double amount);
}

interface Refundable {
    void refund(double amount);
}

class UPI implements Payment, Refundable {
    @Override
    public void pay(double amount) {
        System.out.println("Paid amount = " + amount);
    }

    @Override
    public void refund(double amount) {
        System.out.println("Refunded rs " + amount + " to UPI");
    }
}

public class Main {

    static void main() {
        UPI p = new UPI();

        p.pay(45);
        p.refund(500);

        Payment upi = new UPI();
        upi.pay(500);


    }


}
