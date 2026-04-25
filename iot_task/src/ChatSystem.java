import java.util.ArrayList;

public class ChatSystem {
    private ArrayList<User> users;
    private ArrayList<Message> messages;
    private int nextUserId;
    private int nextMessageId;

    public ChatSystem() {
        users = new ArrayList<>();
        messages = new ArrayList<>();
        nextUserId = 1;
        nextMessageId = 1;
    }

    public User createUser(String name, boolean admin) {
        User user;
        if (admin) {
            user = new AdminUser(nextUserId, name);
        } else {
            user = new RegularUser(nextUserId, name);
        }
        users.add(user);
        nextUserId++;
        return user;
    }

    public ArrayList<User> getUsers() {
        return users;
    }

    private User getUserById(int userId){
        for(User user:users){
            if(user.id() == userId){
                return user;
            }
        }
        return null;
    }


    public void sendMessage(int senderId, int receiverId, String content) {
        User sender = getUserById(senderId);
        User receiver = getUserById(receiverId);

        if (sender == null || receiver == null) {
            System.out.println("Invalid sender or receiver.");
            return;
        }

        Message message = new Message(nextMessageId++, content, sender,receiver,false);

        messages.add(message);
        System.out.println("Message sent successfully.");
    }

    public void broadcastMessage(int senderId, String content) {
        User sender = getUserById(senderId);

        if (sender == null) {
            System.out.println("Admin not found.");
            return;
        }

        if (!(sender instanceof AdminUser)) {
            System.out.println("Only Admin users can broadcast messages.");
            return;
        }

        int count = 0;
        for (User receiver : users) {
            if (receiver.id() != sender.id()) {
                Message message = new Message(nextMessageId++, content, sender,receiver,true);
                messages.add(message);
                count++;
            }
        }

        System.out.println("Broadcast sent to " + count + " user(s).");
    }

    public void viewMessages(int receiverId) {
        User receiver = getUserById(receiverId);

        if (receiver == null) {
            System.out.println("User not found.");
            return;
        }

        System.out.println("\nMessages for " + receiver.name() + ":");

        boolean found = false;
        for (Message message : messages) {
            if (message.getReceiver().id() == receiverId) {
                System.out.println(message);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No messages found.");
        }
    }
}