package PROG5121_POE_PART2;

import javax.swing.JOptionPane;

/**
 * Main class for the QuickChat Application
 * Handles:
 * - User Registration
 * - Login
 * - Sending Messages
 */
public class jay {

    public static void main(String[] args) {

        // =========================
        // REGISTRATION SECTION
        // =========================

        String firstName = JOptionPane.showInputDialog(
                null,
                "Enter First Name:",
                "REGISTRATION",
                JOptionPane.INFORMATION_MESSAGE
        );

        // Exit if user presses cancel
        if (firstName == null) {
            System.exit(0);
        }

        String lastName = JOptionPane.showInputDialog(
                null,
                "Enter Last Name:",
                "REGISTRATION",
                JOptionPane.INFORMATION_MESSAGE
        );

        if (lastName == null) {
            System.exit(0);
        }

        String username = JOptionPane.showInputDialog(
                null,
                "Enter Username:",
                "REGISTRATION",
                JOptionPane.INFORMATION_MESSAGE
        );

        if (username == null) {
            System.exit(0);
        }

        String password = JOptionPane.showInputDialog(
                null,
                "Enter Password:",
                "REGISTRATION",
                JOptionPane.INFORMATION_MESSAGE
        );

        if (password == null) {
            System.exit(0);
        }

        String phone = JOptionPane.showInputDialog(
                null,
                "Enter Phone Number (+27):",
                "REGISTRATION",
                JOptionPane.INFORMATION_MESSAGE
        );

        if (phone == null) {
            System.exit(0);
        }

        // Create Login object
        Login login = new Login();

        // =========================
        // VALIDATION SECTION
        // =========================

        boolean validUsername = login.checkUserName(username);
        boolean validPassword = login.checkPasswordComplexity(password);
        boolean validPhone = login.checkCellPhoneNumber(phone);

        // Username validation
        if (validUsername) {

            JOptionPane.showMessageDialog(
                    null,
                    "Username successfully captured."
            );

        } else {

            JOptionPane.showMessageDialog(
                    null,
                    "Username incorrectly formatted."
            );
        }

        // Password validation
        if (validPassword) {

            JOptionPane.showMessageDialog(
                    null,
                    "Password successfully captured."
            );

        } else {

            JOptionPane.showMessageDialog(
                    null,
                    "Password incorrectly formatted."
            );
        }

        // Phone validation
        if (validPhone) {

            JOptionPane.showMessageDialog(
                    null,
                    "Phone number successfully captured."
            );

        } else {

            JOptionPane.showMessageDialog(
                    null,
                    "Phone number incorrectly formatted."
            );
        }

        // =========================
        // REGISTRATION SUCCESS
        // =========================

        if (validUsername && validPassword && validPhone) {

            JOptionPane.showMessageDialog(
                    null,
                    "Registration successful."
            );

            // =========================
            // LOGIN SECTION
            // =========================

            String enteredUsername = JOptionPane.showInputDialog(
                    null,
                    "Enter Username:",
                    "LOGIN",
                    JOptionPane.INFORMATION_MESSAGE
            );

            if (enteredUsername == null) {
                System.exit(0);
            }

            String enteredPassword = JOptionPane.showInputDialog(
                    null,
                    "Enter Password:",
                    "LOGIN",
                    JOptionPane.INFORMATION_MESSAGE
            );

            if (enteredPassword == null) {
                System.exit(0);
            }

            // Check login
            boolean loginStatus = login.loginUser(
                    username,
                    password,
                    enteredUsername,
                    enteredPassword
            );

            // Display login status
            JOptionPane.showMessageDialog(
                    null,
                    login.returnLoginStatus(
                            loginStatus,
                            firstName,
                            lastName
                    )
            );

            // =========================
            // QUICKCHAT SECTION
            // =========================

            if (loginStatus) {

                JOptionPane.showMessageDialog(
                        null,
                        "Welcome to QuickChat"
                );

                boolean running = true;

                // Menu loop
                while (running) {

                    String input = JOptionPane.showInputDialog(
        "Choose an option:\n\n"
        + "1) Send Messages\n"
        + "2) Show recently sent messages\n"
        + "3) Quit"
);

                    // Handle cancel button
                    if (input == null) {
                        System.exit(0);
                    }

                    int option;

                    // Prevent crashing
                    try {

                        option = Integer.parseInt(input);

                    } catch (NumberFormatException e) {

                        JOptionPane.showMessageDialog(
                                null,
                                "Please enter a valid number."
                        );

                        continue;
                    }

                    switch (option) {

                        // =========================
                        // SEND MESSAGES
                        // =========================
                        case 1:

                            int totalMessages;

                            try {

                                totalMessages = Integer.parseInt(
                                        JOptionPane.showInputDialog(
                                                "How many messages would you like to send?"
                                        )
                                );

                            } catch (Exception e) {

                                JOptionPane.showMessageDialog(
                                        null,
                                        "Invalid number entered."
                                );

                                break;
                            }

                            // Loop through messages
                            for (int i = 1; i <= totalMessages; i++) {

                                String recipient =
                                        JOptionPane.showInputDialog(
                                                "Enter recipient number:"
                                        );

                                if (recipient == null) {
                                    break;
                                }

                                String messageText =
                                        JOptionPane.showInputDialog(
                                                "Enter message:"
                                        );

                                if (messageText == null) {
                                    break;
                                }

                                // Message length validation
                                if (messageText.length() > 250) {

                                    JOptionPane.showMessageDialog(
                                            null,
                                            "Message exceeds 250 characters."
                                    );

                                    i--;
                                    continue;
                                }

                                // Create Message object
                                Message msg = new Message(
                                        i,
                                        recipient,
                                        messageText
                                );

                                // Validate message ID
                                if (msg.checkMessageID()) {

                                    JOptionPane.showMessageDialog(
                                            null,
                                            "Message ID successfully created."
                                    );
                                }

                                // Validate recipient number
                                JOptionPane.showMessageDialog(
                                        null,
                                        msg.checkRecipientCell()
                                );

                                // Generate message hash
                                JOptionPane.showMessageDialog(
                                        null,
                                        "Message Hash: "
                                                + msg.createMessageHash()
                                );

                                // Store message
                                JOptionPane.showMessageDialog(
                                        null,
                                        msg.sentMessage()
                                );

                                // Display message details
                                JOptionPane.showMessageDialog(
                                        null,
                                        msg.printMessages()
                                );
                            }

                            // Show total messages sent
                            JOptionPane.showMessageDialog(
                                    null,
                                    "Total messages sent: "
                                            + Message.returnTotalMessages()
                            );

                            break;

                        // =========================
                        // RECENT MESSAGES
                        // =========================
                        case 2:

                            JOptionPane.showMessageDialog(
                                    null,
                                    "Feature coming soon."
                            );

                            break;

                        // =========================
                        // QUIT APPLICATION
                        // =========================
                        case 3:

                            JOptionPane.showMessageDialog(
                                    null,
                                    "Goodbye."
                            );

                            running = false;
                            break;

                        // =========================
                        // INVALID OPTION
                        // =========================
                        default:

                            JOptionPane.showMessageDialog(
                                    null,
                                    "Invalid option selected."
                            );
                    }
                }
            }

        } else {

            JOptionPane.showMessageDialog(
                    null,
                    "Registration failed. Please try again."
            );
        }
    }
}