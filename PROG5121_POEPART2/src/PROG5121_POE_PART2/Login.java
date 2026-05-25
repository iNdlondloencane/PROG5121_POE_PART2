package PROG5121_POE_PART2;

/**
 * Login Class
 * 
 * Handles:
 * - Username validation
 * - Password validation
 * - Phone number validation
 * - User login verification
 */
public class Login {

    /**
     * Default constructor
     */
    public Login() {

    }

    // ======================================================
    // USERNAME VALIDATION
    // ======================================================

    /**
     * Validates username.
     * Requirements:
     * - Must contain an underscore (_)
     * - Must not exceed 5 characters
     * 
     * Example:
     * abc_1 = valid
     * abcde = invalid
     */
    public boolean checkUserName(String username) {

        // Prevent null errors
        if (username == null || username.isEmpty()) {
            return false;
        }

        return username.contains("_")
                && username.length() <= 5;
    }

    // ======================================================
    // PASSWORD VALIDATION
    // ======================================================

    /**
     * Validates password complexity.
     * Requirements:
     * - Minimum 8 characters
     * - At least 1 uppercase letter
     * - At least 1 lowercase letter
     * - At least 1 number
     * - At least 1 special character
     */
    public boolean checkPasswordComplexity(String password) {

        // Prevent null errors
        if (password == null || password.isEmpty()) {
            return false;
        }

        // Regex patterns
        String capitalLetter = ".*[A-Z].*";
        String lowercaseLetter = ".*[a-z].*";
        String specialCharacter = ".*[!@#$%^&*(),.?\":{}|<>].*";
        String digit = ".*\\d.*";

        return password.length() >= 8
                && password.matches(capitalLetter)
                && password.matches(lowercaseLetter)
                && password.matches(specialCharacter)
                && password.matches(digit);
    }

    // ======================================================
    // PHONE NUMBER VALIDATION
    // ======================================================

    /**
     * Validates South African cellphone number.
     * Requirements:
     * - Must start with +27
     * - Must contain exactly 12 characters
     * - Remaining characters must be digits
     * 
     * Example:
     * +27831234567 = valid
     */
    public boolean checkCellPhoneNumber(String phone) {

        // Prevent null errors
        if (phone == null || phone.isEmpty()) {
            return false;
        }

        // Must start with +27
        if (!phone.startsWith("+27")) {
            return false;
        }

        // Must be exactly 12 characters
        if (phone.length() != 12) {
            return false;
        }

        // Check remaining digits
        String remainingDigits = phone.substring(1);

        return remainingDigits.matches("\\d+");
    }

    // ======================================================
    // USER REGISTRATION
    // ======================================================

    /**
     * Registers a user after validation.
     */
    public String registerUser(
            String username,
            String password,
            String phone) {

        if (checkUserName(username)
                && checkPasswordComplexity(password)
                && checkCellPhoneNumber(phone)) {

            return "User registered successfully.";
        }

        return "User registration failed.";
    }

    // ======================================================
    // LOGIN VALIDATION
    // ======================================================

    /**
     * Verifies login credentials.
     */
    public boolean loginUser(
            String storedUsername,
            String storedPassword,
            String enteredUsername,
            String enteredPassword) {

        // Prevent null errors
        if (storedUsername == null
                || storedPassword == null
                || enteredUsername == null
                || enteredPassword == null) {

            return false;
        }

        return storedUsername.equals(enteredUsername)
                && storedPassword.equals(enteredPassword);
    }

    // ======================================================
    // LOGIN STATUS MESSAGE
    // ======================================================

    /**
     * Returns login message.
     */
    public String returnLoginStatus(
            boolean loginStatus,
            String firstName,
            String lastName) {

        if (loginStatus) {

            return "Welcome "
                    + firstName + " "
                    + lastName
                    + ", it is great to see you again.";
        }

        return "Username or password incorrect, please try again.";
    }
}