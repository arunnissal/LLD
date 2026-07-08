package SDP;

public class PaymentProcess {
    private PaymentStrategy strategy;
    public PaymentProcess(PaymentStrategy strategy){
        this.strategy=strategy;
    }
    public void setStrategy(PaymentStrategy strategy){
        this.strategy=strategy;
    }
    public void processPayment(double amount){
        strategy.pay(amount);
    }
}
