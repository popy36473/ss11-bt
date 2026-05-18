package b2.presentation;

import b2.model.*;

public class Main {
    public static void main(String[] args) {
        Payment[] p = new Payment[3];

        p[0] = new CashPayment(100000.0);
        p[1] = new CreditCardPayment(50000.0);
        p[2] = new EWalletPayment(200000.0);

        for (Payment pay : p){
            pay.printAmount();
            pay.pay();
            if (pay instanceof Runnable){
                ((Refundable)pay).refund();
            }
        }
    }
}
