package b2.model;

public class CreditCardPayment extends Payment implements Refundable{


    public CreditCardPayment(Double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("Thanh toan bang the tin dung");
    }

    @Override
    public void refund() {
        System.out.println("Hoan tien ve the tin dung");
    }
}
