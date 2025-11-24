import java.util.Date;

public class ChatMessage extends Message implements IDigital {

    // variables:
    private String chatRoom;  // name of a chat/chanel
    private boolean encrypted;

    // constructor:
    public ChatMessage(String sender, String content, Date sendDate, boolean isRead, String chatRoom, boolean encrypted){
        super(sender, content, sendDate, isRead);
        setChatRoom(chatRoom);
        this.encrypted = encrypted;
    }
    public ChatMessage(String sender, String content, boolean isRead, String chatRoom, boolean encrypted){
        this(sender, content, new Date(), isRead, chatRoom, encrypted);
    }

    // getters & setters:
    public String getChatRoom(){
        return chatRoom;
    }
    public void setChatRoom(String chatRoom){
        if(chatRoom == null || chatRoom.trim().isEmpty()){
            throw new IllegalArgumentException("ChatRoom cannot be null or empty");
        }
        this.chatRoom = chatRoom;
    }

    public boolean isEncrypted(){
        return encrypted;
    }
    public void setEncrypted(boolean encrypted){
        this.encrypted = encrypted;
    }

    // methods:
    public void editMessage(String newContent) throws ChatMessageException{
        if (newContent == null || newContent.trim().isEmpty()){
            throw new ChatMessageException("New message content cannot be null or empty");
        }
        if (newContent.length() > 5000){
            throw new ChatMessageException("Message is too long");
        }
        setContent(newContent);
    }

    @Override public String printCommunicationMethod(){
        return "Sent via Chat Application";
    }
    @Override public String generatePreview(){
        String shortContent = content;
        if (shortContent.length() > 20){
            shortContent = shortContent.substring(0, 20) + "...";
        }
        return "[Chat] " + sender + " in #" + chatRoom + ": " + shortContent + "\n";
    }
    @Override public String toString(){
        return "ChatMessage{" + "sender='" + sender + '\'' + ", content='" + content + '\'' + ", sendDate='" + sendDate + ", isRead=" + isRead + ", chatRoom='" + chatRoom + '\'' + ", encrypted=" + encrypted + '}';

    }
}