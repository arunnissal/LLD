
import SDP.GPay;
import SDP.PaymentProcess;
import java.util.Scanner;

public class Main {
    static void main() {
    //    System.out.println("Hello");
        Scanner sc=new Scanner(System.in);
        double amount=0;
        System.out.print("Enter the amount: ");
        // if(sc.hasNextDouble()){
        //     amount=sc.nextDouble();
        // }
        amount=sc.nextDouble();
        sc.nextLine();
        System.out.println("Select the payment methof: ");
        System.out.println("1.CC");
        System.out.println("2.DC");
        System.out.println("3.Gpay");
        System.out.print("Ypur choice :");
        int a=sc.nextInt();
        sc.nextLine();
        PaymentProcess strategy=null;

    
        switch (a) {
            case 1:
                System.out.println("Enter your name: ");
                String name=sc.nextLine();
                System.out.println("Enter your Card Number: ");
                String card=sc.nextLine();
                System.out.println("Enter your cvv: ");
                String cvv=sc.nextLine();
                System.out.println("Enter Expiry: ");
                String expiry=sc.nextLine();
                strategy=new CCPayment(name,cardNumber,cvv,expiry);
                break;
            case 2:
                System.out.println("Enter your name: ");
                name=sc.nextLine();
                System.out.println("Enter your Card Number: ");
                card=sc.nextLine();
                System.out.println("Enter your cvv: ");
                cvv=sc.nextLine();
                System.out.println("Enter Expiry: ");
                expiry=sc.nextLine();
                strategy=new DCPayment(name,cardNumber,cvv,expiry);
                break;
                
            case 3:
                System.out.println("Enter your UPI ID: ");
                String id=sc
                .nextLine();
                System.out.println("Enter your PIN: ");
                String PIN=sc.nextLine();
                strategy=new GPay(id,PIN);
                break;
            default:
                throw new AssertionError();
        }
        PaymentProcess process=new PaymentProcess(strategy);
        process.processPayment(amount);
    }
}
