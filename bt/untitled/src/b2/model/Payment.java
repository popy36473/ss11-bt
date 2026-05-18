package b2.model;

public abstract class Payment {
        private Double amount;


    public Payment(Double amount) {
        this.amount = amount;
    }

    public abstract void pay();

    public void printAmount(){
        System.out.println("Số dư của bạn:" +amount);
    };
}
