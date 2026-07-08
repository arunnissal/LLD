package built_design_pattern;

public class Main {
    static void main() {
        EmailBuilder builder=new EmailBuilder();
        Email email=builder.setTo("abc@gmail.com").setSubject("Leave Application")
        .setbody("I am not coming").build();
        System.out.println(email);
    }
    
}
