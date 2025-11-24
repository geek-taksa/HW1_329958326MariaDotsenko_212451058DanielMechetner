import java.util.ArrayList;
import java.util.Date;


public abstract class Message {
    // variables:
    protected String sender;
    protected String content;
    protected Date sendDate;
    protected boolean isRead;

    // constructor:
    public Message(String sender, String content, Date sendDate, boolean isRead){
        this.sender = sender;
        this.content = content;
        if (sendDate == null) {
            throw new IllegalArgumentException("sendDate cannot be null");
        }
        this.sendDate = sendDate;
        this.isRead = isRead;
    }
    public Message(String sender, String content, boolean isRead){
        this(sender, content, new Date(), isRead);
    }

    // getters & setters
    public String getSender(){
        return sender;
    }
    public void setSender(String sender){
        if (sender == null || sender.trim().isEmpty()){
            throw new IllegalArgumentException("Sender cannot be empty");
        }
        this.sender = sender;
    }
    public String getContent(){
        return content;
    }
    public void setContent(String content){
        if (content == null || content.trim().isEmpty()){
            throw new IllegalArgumentException("Content cannot be empty");
        }
        this.content = content;
    }
    public Date getSendDate(){
        return new Date(sendDate.getTime());
    }
    public boolean isRead(){
        return isRead;
    }

    // methods:
    public void markAsRead(){
        this.isRead = true;
    }
    public boolean find(ArrayList<String> words){
        if (words == null || words.isEmpty()){
            return false;
        }
        String lowerContent = content.toLowerCase();
        for (String word : words){
            if (word != null && !word.trim().isEmpty()){
                if (lowerContent.contains(word.toLowerCase())){
                    return true;
                }
            }
        }
        return false;
    }

    @Override public String toString(){
        return "Message{"+"sender='"+sender + '\'' + ", content='" + content + '\'' + ", sendDate=" + sendDate + ", isRead=" + isRead + '}';
    }

    public abstract String generatePreview();


}
