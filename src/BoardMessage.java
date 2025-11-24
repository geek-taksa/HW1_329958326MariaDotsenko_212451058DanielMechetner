import java.util.Date;

public class BoardMessage extends Message {

    //variables:
    private PriorityType priority;
    private String category;

    // constructor:
    public BoardMessage(String sender, String content, Date sendDate, boolean isRead, PriorityType priority, String category){
        super(sender, content, sendDate, isRead);
        setPriority(priority);
        setCategory(category);
    }
    public BoardMessage(String sender, String content, boolean isRead, String category){
        this(sender, content, new Date(), isRead, PriorityType.REGULAR, category);
    }

    // getters & setters:
    public PriorityType getPriority() {
        return priority;
    }
    public void setPriority(PriorityType priority) {
        if(priority == null){
            throw new IllegalArgumentException("Priority cannot be null");
        }
        this.priority = priority;
    }
    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        if (category == null || category.trim().isEmpty()){
            throw new IllegalArgumentException("Category cannot be null or empty");
        }
        this.category = category;
    }

    // methods:
    public boolean isUrgent(){
        return priority == PriorityType.URGENT;
    }
    @Override public String toString(){
        return "BoardMessage{" + "sender='" + sender + '\'' + ", content='" + content + '\'' + ", sendDate=" + sendDate + ", isRead=" + isRead + ", priority=" + priority + ", category='" + category + '\'' + '}';
    }
    @Override public String generatePreview() {
        String shortContent = content;
        if (shortContent.length() > 15) {
            shortContent = shortContent.substring(0, 15) + "...";
        }
        return "[Board] " + sender + ": " + shortContent;
    }
}