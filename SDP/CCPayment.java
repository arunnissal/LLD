package SDP;

public class CCPayment implements PaymentStrategy {
    private String name;
    private String cardNumber;
    private String cvv;
    private String expiryDate;

    @Override
    public void pay(double amount){
        System.out.println("Processing Rs "+amount+" payment with CC of "+name );
    }
}
