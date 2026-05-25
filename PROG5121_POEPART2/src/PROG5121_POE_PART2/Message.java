package PROG5121_POE_PART2;

import javax.swing.*;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

/**
 * Message Class
 *
 * Handles:
 * - Message creation
 * - Message validation
 * - Message hashing
 * - Message storage
 * - Total message tracking
 */
public class Message {

    // =========================================
    // STATIC VARIABLES
    // =========================================

    // Tracks total messages sent
    private static int totalMessages = 0;

    // Stores all sent messages
    private static ArrayList<Message> sentMessages =
            new ArrayList<>();

    // =========================================
    // INSTANCE VARIABLES
    // =========================================

    private String messageID;
    private int messageNumber;
    private String recipient;
    private String message;
    private String messageHash;

    // =========================================
    // CONSTRUCTOR
    // =========================================

    /**
     * Creates a Message object
     */
    public Message(
            int messageNumber,
            String recipient,
            String message) {

        this.messageNumber = messageNumber;
        this.recipient = recipient;
        this.message = message;

        // Generate unique message ID
        this.messageID = generateMessageID();

        // Generate message hash
        this.messageHash = createMessageHash();
    }

    // =========================================
    // GENERATE MESSAGE ID
    // =========================================

    /**
     * Generates random 10-digit message ID
     */
    private String generateMessageID() {

        Random random = new Random();

        long number =
                1000000000L
                        + (long) (random.nextDouble()
                        * 9000000000L);

        return String.valueOf(number);
    }

    // =========================================
    // MESSAGE ID VALIDATION
    // =========================================

    /**
     * Checks if message ID is valid
     */
    public boolean checkMessageID() {

        return messageID != null
                && messageID.length() == 10;
    }

    // =========================================
    // RECIPIENT VALIDATION
    // =========================================

    /**
     * Validates recipient cellphone number
     */
    public String checkRecipientCell() {

        // Null check
        if (recipient == null || recipient.isEmpty()) {

            return "Recipient number cannot be empty.";
        }

        // Must start with +27
        if (!recipient.startsWith("+27")) {

            return "Cell phone number must start with +27.";
        }

        // Must be exactly 12 characters
        if (recipient.length() != 12) {

            return "Cell phone number must contain 12 characters.";
        }

        // Must contain digits only after +
        String remainingDigits = recipient.substring(1);

        if (!remainingDigits.matches("\\d+")) {

            return "Cell phone number contains invalid characters.";
        }

        return "Cell phone number successfully captured.";
    }

    // =========================================
    // CREATE MESSAGE HASH
    // =========================================

    /**
     * Creates message hash
     *
     * Format:
     * First 2 digits of ID :
     * Message Number :
     * First and Last Word
     */
    public String createMessageHash() {

        // Prevent empty message crash
        if (message == null || message.trim().isEmpty()) {

            return "INVALID_HASH";
        }

        String[] words = message.trim().split("\\s+");

        String firstWord = words[0];
        String lastWord = words[words.length - 1];

        return (
                messageID.substring(0, 2)
                        + ":" + messageNumber
                        + ":" + firstWord
                        + lastWord
        ).toUpperCase();
    }

    // =========================================
    // SEND MESSAGE
    // =========================================

    /**
     * Allows user to:
     * - Send message
     * - Disregard message
     * - Store message
     */
    public String sentMessage() {

        String[] options = {
                "Send Message",
                "Disregard Message",
                "Store Message"
        };

        int choice = JOptionPane.showOptionDialog(
                null,
                "Choose an option",
                "Message Options",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]
        );

        switch (choice) {

            // =========================================
            // SEND MESSAGE
            // =========================================
            case 0:

                totalMessages++;

                // Add to sent messages list
                sentMessages.add(this);

                return "Message successfully sent.";

            // =========================================
            // DISREGARD MESSAGE
            // =========================================
            case 1:

                return "Message disregarded.";

            // =========================================
            // STORE MESSAGE
            // =========================================
            case 2:

                storeMessage();

                return "Message successfully stored.";

            // =========================================
            // NO OPTION SELECTED
            // =========================================
            default:

                return "No option selected.";
        }
    }

    // =========================================
    // PRINT MESSAGE DETAILS
    // =========================================

    /**
     * Displays message information
     */
    public String printMessages() {

        return "Message ID: " + messageID
                + "\nMessage Hash: " + messageHash
                + "\nRecipient: " + recipient
                + "\nMessage: " + message;
    }

    // =========================================
    // RETURN TOTAL MESSAGES
    // =========================================

    /**
     * Returns total sent messages
     */
    public static int returnTotalMessages() {

        return totalMessages;
    }

    // =========================================
    // STORE MESSAGE TO FILE
    // =========================================

    /**
     * Stores message inside text file
     */
    public void storeMessage() {

        try (FileWriter writer =
                     new FileWriter(
                             "storedMessages.txt",
                             true
                     )) {

            writer.write("=================================\n");

            writer.write("Message ID: "
                    + messageID + "\n");

            writer.write("Message Hash: "
                    + messageHash + "\n");

            writer.write("Recipient: "
                    + recipient + "\n");

            writer.write("Message: "
                    + message + "\n");

            writer.write("=================================\n\n");

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Error storing message."
            );
        }
    }

    // =========================================
    // DISPLAY ALL SENT MESSAGES
    // =========================================

    /**
     * Displays all sent messages
     */
    public static String displaySentMessages() {

        if (sentMessages.isEmpty()) {

            return "No sent messages available.";
        }

        StringBuilder output = new StringBuilder();

        for (Message msg : sentMessages) {

            output.append(msg.printMessages())
                    .append("\n\n");
        }

        return output.toString();
    }
}