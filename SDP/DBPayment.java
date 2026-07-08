package SDP;

public class DBPayment implements PaymentStrategy {
    private String name;
    private String cardNumber;
    private String cvv;
    private String expiryDate;

    @Override
    public void pay(double amount){
        System.out.println("Processing Rs "+amount+" payment with DC of "+name );
    }
}
