import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static ChatSystem chatSystem = new ChatSystem();

    public static void main(String[] args) {
        while (true) {
            printMenu();
            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1 -> createUser();
                case 2 -> sendMessage();
                case 3 -> viewMessages();
                case 4 -> broadcastMessage();
                case 5 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n===== Chat System =====");
        System.out.println("1. Create User");
        System.out.println("2. Send Message");
        System.out.println("3. View Messages");
        System.out.println("4. Broadcast Message");
        System.out.println("5. Exit");
    }

    private static void createUser() {
        String name = readLine("Enter user name: ");

        System.out.print("Choose user type (1 = Regular, 2 = Admin): ");
        int type = readInt("");

        boolean isAdmin = (type == 2);
        User user = chatSystem.createUser(name, isAdmin);

        System.out.println("Created: " + user);
    }

    private static void sendMessage() {
        showUsers();

        int senderId = readInt("Enter sender ID: ");
        int receiverId = readInt("Enter receiver ID: ");
        String content = readLine("Enter message content: ");

        chatSystem.sendMessage(senderId, receiverId, content);
    }

    private static void viewMessages() {
        showUsers();
        int userId = readInt("Enter user ID to view messages: ");
        chatSystem.viewMessages(userId);
    }

    private static void broadcastMessage() {
        showUsers();
        int adminId = readInt("Enter Admin ID: ");
        String content = readLine("Enter broadcast content: ");

        chatSystem.broadcastMessage(adminId, content);
    }

    private static void showUsers() {
        System.out.println("\n--- Users ---");
        if (chatSystem.getUsers().isEmpty()) {
            System.out.println("No users created yet.");
            return;
        }

        for (User user : chatSystem.getUsers()) {
            System.out.println(user);
        }
    }

    private static int readInt(String prompt) {
        if (!prompt.isEmpty()) {
            System.out.print(prompt);
        }

        while (true) {
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (Exception e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
}