import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static ArrayList<Message> messages = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        BoardMessage bm1 = new BoardMessage("Dana", "Important update about exams", false, "Studies");
        BoardMessage bm2 = new BoardMessage("Admin", "Party on Friday!", false, "Social");

        EmailMessage em1 = new EmailMessage("Noa", "Here is the report", false, "Project Submission");
        em1.addAttachment(new File("report.pdf", "pdf"));
        EmailMessage em2 = new EmailMessage("Gal", "Schedule for next week", false, "Schedule");

        ChatMessage cm1 = new ChatMessage("Tom", "Hey, are you coming?", false, "Friends", true);
        ChatMessage cm2 = new ChatMessage("Kana", "Daily standup at 9:00", false, "Work", false);

        messages.add(bm1);
        messages.add(bm2);
        messages.add(em1);
        messages.add(em2);
        messages.add(cm1);
        messages.add(cm2);

        int choice;
        do {
            printMenu();
            choice = readInt();
            switch (choice) {
                case 1:
                    addMessage();
                    break;
                case 2:
                    deleteMessage();
                    break;
                case 3:
                    printAllMessages();
                    break;
                case 4:
                    countMessagesContainingWords();
                    break;
                case 5:
                    printDigitalMessages();
                    break;
                case 6:
                    printPreviews();
                    break;
                case 0:
                    System.out.println("Bye!");
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);
    }
    // methods:
    private static void printMenu(){
        System.out.println("\n--- Messaging System Menu ---");
        System.out.println("1. Add Message");
        System.out.println("2. Delete Message");
        System.out.println("3. Print All Messages");
        System.out.println("4. Count Messages Containing given words");
        System.out.println("5. Print Only Digital Messages");
        System.out.println("6. Print Previews Of All Messages");
        System.out.println("0. Exit");
        System.out.print("Please enter your choice: ");
    }

    private static int readInt(){
        while(!scanner.hasNextInt()){
            System.out.print("Enter a number: ");
            scanner.next();
        }
        int num = scanner.nextInt();
        scanner.nextLine();
        return num;
    }

    private static void addMessage(){
        System.out.println("Choose type: 1-Board, 2-Email, 3-Chat");
        int type = readInt();

        System.out.print("Sender: ");
        String sender = scanner.nextLine();
        System.out.print("Content: ");
        String content = scanner.nextLine();
        boolean isRead = false;

        try {
            switch (type){
                case 1:
                    System.out.print("Category: ");
                    String category = scanner.nextLine();
                    System.out.print("Priority (1-REGULAR, 2-URGENT, 3-LOW: ");
                    int p = readInt();
                    PriorityType prio;
                    switch (p){
                        case 2: prio = PriorityType.URGENT; break;
                        case 3: prio = PriorityType.LOW; break;
                        default: prio = PriorityType.REGULAR;
                    }
                    BoardMessage bm = new BoardMessage(sender, content, new java.util.Date(), isRead, prio, category);
                    messages.add(bm);
                    break;
                case 2:
                    System.out.print("Subject: ");
                    String subject = scanner.nextLine();
                    EmailMessage em = new EmailMessage(sender, content, isRead, subject);
                    messages.add(em);
                    break;
                case 3:
                    System.out.print("Chat room name: ");
                    String chatRoom = scanner.nextLine();
                    System.out.print("Encrypted? (true/false): ");
                    boolean enc = Boolean.parseBoolean(scanner.nextLine());
                    ChatMessage cm = new ChatMessage(sender, content, isRead, chatRoom, enc);
                    messages.add(cm);
                    break;
                default:
                    System.out.println("Unknown type");
            }

        } catch (Exception e){
            System.out.println("Error while adding a message: "  + e.getMessage());
        }
    }

    private static void deleteMessage(){
        if (messages.isEmpty()){
            System.out.println("There is no messages to delete");
            return;
        }
        printAllMessagesWithIndex();
        System.out.print("Enter index to delete: ");
        int index = readInt();
        if (index < 0 || index >= messages.size()){
            System.out.println("Invalid index");
        } else {
            messages.remove(index);
            System.out.println("Message deleted successfully");
        }
    }

    private static void printAllMessages(){
        if (messages.isEmpty()){
            System.out.println("No messages were found to print");
            return;
        }
        for (Message m : messages){
            System.out.println(m);
        }
    }

    private static void printAllMessagesWithIndex(){
        for (int i = 0; i<messages.size(); i++){
            System.out.println(i + "-> " + messages.get(i));
        }
    }

    private static void countMessagesContainingWords(){
        System.out.print("Enter words separated by spaces: ");
        String line = scanner.nextLine();
        String[] parts = line.split("\\s+");
        ArrayList<String> words = new ArrayList<>();
        for (String w : parts) {
            if (!w.trim().isEmpty()) {
                words.add(w.trim());
            }
        }
        int count = 0;
        for (Message m : messages){
            if (m.find(words)){
                count++;
            }
        }
        System.out.println("Number of messages containing at least one of the words:" + count);
    }

    private static void printDigitalMessages(){
        for (Message m : messages){
            if (m instanceof IDigital){
                IDigital d = (IDigital)m;
                System.out.println(m);
                System.out.println(" -> " + d.printCommunicationMethod());
            }
        }
    }

    private static void printPreviews(){
        for (Message m : messages){
            System.out.println(m.generatePreview());
        }
    }
}
