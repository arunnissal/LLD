package SDP;
import java.lang.Override;
@AllArgsConstructor
public class GPay implements PaymentStrategy{
    private String id;
    private String pin;

    @Override
    public void pay(double amount){
        System.out.println("Processing Rs "+amount+" payment with Gpay by "+UPIid );
    }
}
