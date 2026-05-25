import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        Registration reg = new Registration();
        Login log = new Login();
        // Registration
        reg.register();// Login
        log.login(reg);// Welcome Message
        System.out.println("Welcome to QuickChat.");
        System.out.println("How many messages would you like to send?");
        int totalMessages = s.nextInt();
        s.nextLine();

        int sentCount = 0;// Menu loop
        while (true) {System.out.println("""
                    
                    Choose an option:
                    1) Send Messages
                    2) Show recently sent messages
                    3) Quit
                    """);
            int option = s.nextInt();
            s.nextLine();

            switch (option) {case 1:

                    if (sentCount < totalMessages) {

                        Message msg = new Message();

                        System.out.println("Enter recipient number:");
                        msg.Recipient = s.nextLine();

                        System.out.println(msg.checkRecipientCell(msg.Recipient));

                        System.out.println("Enter your message:");
                        msg.MessageText = s.nextLine();

                        System.out.println(msg.checkMessageLength(msg.MessageText));

                        msg.generateMessageID();

                        String hash = msg.createMessageHash(sentCount);

                        System.out.println("""
                
                Choose an option:
                1) Send Message
                2) Disregard Message
                3) Store Message
                """);

                        int messageChoice = s.nextInt();
                        s.nextLine();
                        System.out.println(msg.sentMessage(messageChoice));

                        if (messageChoice == 1) {
                            System.out.println("Message ID: " + msg.MessageID);
                            System.out.println("Message Hash: " + hash);
                            System.out.println("Recipient: " + msg.Recipient);
                            System.out.println("Message: " + msg.MessageText);

                            sentCount++;
                        }

                    } else {
                        System.out.println("You have reached your message limit.");
                    }

                    break;

                case 2:
                    Message display = new Message();
                    System.out.println(display.printMessages());

                    break;

                case 3:
                    System.out.println("Goodbye.");
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}