public class Main {
    static void main() {
        String type="SMS";
        Notification notification;
        if(type.equalsIgnoreCase("SMS")){
            notification=new SMS("Hello");
        }else if(type.equalsIgnoreCase("Email")){
            notification=new Email("Hello Email");
        }else{
            throw new IllegalArgumentException("Invalid");
        }
    
    }
}
