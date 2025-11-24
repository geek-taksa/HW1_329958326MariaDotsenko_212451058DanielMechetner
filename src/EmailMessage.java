import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

public class EmailMessage extends Message implements IDigital {

    // variables:
    private String subject;
    private ArrayList<File> attachments;

    // constructor:
    public EmailMessage(String sender, String content, Date sendDate, boolean isRead, String subject, ArrayList<File> attachments) {
        super(sender, content, sendDate, isRead);
        setSubject(subject);
        if (attachments == null) {
            this.attachments = new ArrayList<>();
        } else {
            this.attachments = attachments;}
    }

    public EmailMessage(String sender, String content, boolean isRead, String subject) {
        this(sender, content, new Date(), isRead, subject, new ArrayList<>());
    }

    // getters & setters:
    public String getSubject() {
        return subject;
    }
    public void setSubject(String subject) {
        if (subject == null || subject.trim().isEmpty()) {
            throw new IllegalArgumentException("subject cannot be null or empty");
        }
        this.subject = subject;
    }
    public List<File> getAttachments() {
        return new ArrayList<>(attachments);
    }

    // methods:
    @Override public String printCommunicationMethod(){
        return "Sent via Email Server";
    }
    @Override public String generatePreview(){
        return "[Email] Subject: " + subject + " | From: " + sender;
    }
    public void addAttachment(File file){
        if (file != null) {
            attachments.add(file);
        }
    }
    public void removeAttachment(File file) throws AttachmentException{
        if (file == null){
            throw new IllegalArgumentException("file cannot be null");
        }
        boolean removed = false;
        Iterator<File> it = attachments.iterator();
        while (it.hasNext()) {
            File current = it.next();
            if (current.equals(file)) {
                it.remove();
                removed = true;
            }
        }
        if (!removed) {
            throw new AttachmentException("Attachment not found: " + file);
        }
    }

    @Override public String toString(){
        return "EmailMessage{" + "sender='" + sender + '\'' + ", content=' " + content + '\'' + ", sendDate=" + sendDate + ", isRead=" + isRead + ", subject='" + subject + '\'' + ", attachments=" + attachments + '}';
    }

}
