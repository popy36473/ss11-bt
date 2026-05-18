package b2.model;

public class EWalletPayment extends Payment implements Refundable{
    public EWalletPayment(Double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("Thanh toan bang vi fien tu");
    }

    @Override
    public void refund() {
        System.out.println("Hoan tien ve vi dien tu");
    }
}
