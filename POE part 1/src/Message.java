import java.util.Random;
import java.io.FileWriter;
import java.io.IOException;

public class Message {

    String MessageID;
    String Recipient;
    String MessageText;
    String MessageHash;

    static int totalMessages = 0;

    static String[] sentMessages = new String[100];
    static int messageCount = 0;

    // Generate random 10-digit message ID
    public String generateMessageID() {

        Random random = new Random();

        long number =
                1000000000L +
                        (long)(random.nextDouble() * 9000000000L);

        MessageID = String.valueOf(number);

        return MessageID;
    }

    // Check message ID
    public boolean checkMessageID() {

        return MessageID.length() <= 10;
    }

    // Check recipient number
    public String checkRecipientCell(String Recipient) {

        if (Recipient.matches("\\+27[0-9]{9}")) {

            return "Cell phone number successfully captured.";

        } else {

            return """
                    Cell phone number is incorrectly formatted
                    or does not contain an international code.
                    Please correct the number and try again.
                    """;
        }
    }

    // Check message length
    public String checkMessageLength(String MessageText) {

        int maxLength = 250;

        if (MessageText.length() <= maxLength) {

            return "Message ready to send.";

        } else {

            int extra = MessageText.length() - maxLength;

            return "Message exceeds 250 characters by "
                    + extra +
                    ", please reduce the size.";
        }
    }

    // Create message hash
    public String createMessageHash(int messageNumber) {

        String[] words = MessageText.split(" ");

        String firstWord = words[0];
        String lastWord = words[words.length - 1];

        MessageHash =
                MessageID.substring(0,2)
                        + ":" + messageNumber + ":" + firstWord.toUpperCase() + lastWord.toUpperCase();

        return MessageHash;
    }
    // Send, store, or disregard message
    public String sentMessage(int choice) {

        switch(choice) {

            case 1:
                sentMessages[messageCount] =
                        "Message ID: " + MessageID + "\nHash: " + MessageHash + "\nRecipient: " + Recipient + "\nMessage: " + MessageText;
                messageCount++;
                totalMessages++;
                return "Message successfully sent.";
            case 2:

                return "Press 0 to delete the message.";

            case 3:
                storeMessage();
                return "Message successfully stored.";

            default:

                return "Invalid option.";
        }
    }

    public String printMessages() {

        String output = "";
        for (int i = 0; i < messageCount; i++) {
            output += sentMessages[i] + "\n\n";
        }
        return output;
    }
    // Return total messages
    public int returntotalMessages() {
        return totalMessages;
    }

    public void storeMessage() {
        try {
            FileWriter file =
                    new FileWriter("storedMessages.json", true);

            file.write(
                    "{\n" +
                            "\"MessageID\": \"" + MessageID + "\",\n" + "\"Hash\": \"" + MessageHash + "\",\n" + "\"Recipient\": \"" + Recipient + "\",\n" + "\"Message\": \"" + MessageText + "\"\n" + "}\n\n"
            );

            file.close();
        } catch (IOException e) {
            System.out.println("Error storing message.");
        }
    }
}