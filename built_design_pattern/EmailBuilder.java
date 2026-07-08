package built_design_pattern;

import java.util.ArrayList;
import lombok.Getter;   
import java.util.List;
@Getter
public class EmailBuilder {
    private String to;
    private String subject;
    private String body;
    private String cc;
    private String bcc;
    private List<String> attachments=new ArrayList<>();
    public EmailBuilder setTo(String to){
        this.to=to;
        return this;
    }
    public EmailBuilder setSubject(String subject){
        this.subject=subject;
        return this;
    }
    public EmailBuilder setbody(String body){
        this.body=body;
        return this;
    }
    public EmailBuilder setcc(String cc){
        this.cc=cc;
        return this;
    }
    public EmailBuilder setbcc(String bcc){
        this.bcc=bcc;
        return this;
    }
    public EmailBuilder addAttachment(String attachment){
        this.attachments.add(attachment);
        return this;
    }
    public Email build(){
        if(to==null){
            throw new IllegalStateException("To is compulsory");
        }
        return new Email(this);
    }
}
