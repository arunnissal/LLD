public class PaymentService {
    public void processPayment(String paymentMethod){
        if(paymentMethod.equals("CreditCard")){
            System.out.println("Processed via CreditCard Method");
        }
        if(paymentMethod.equals("DebitCard")){
            System.out.println("Processed via DebitCard Method");
        }
        if(paymentMethod.equals("UPI")){
            System.out.println("Processed via UPI Method");
        }
    }
}
