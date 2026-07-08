package built_design_pattern;
import built_design_pattern.EmailBuilder;
import java.util.List;
public class Email {
    private String to;
    private String subject;
    private String body;
    private String cc;
    private String bcc;
    private List<String> attachments;
    Email(EmailBuilder builder){
        this.to=builder.getTo;
        this.subject=builder.getSubject;
        this.body=builder.getBody();
        this.cc=builder.getCc();
        this.bcc=builder.getBcc();
        this.attachments=builder.getAttachments();
    };
}
