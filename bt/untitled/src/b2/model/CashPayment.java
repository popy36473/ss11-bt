package b2.model;

public class CashPayment extends Payment{

    public CashPayment(Double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("Thanh toan bang tien mat");
    }
}
