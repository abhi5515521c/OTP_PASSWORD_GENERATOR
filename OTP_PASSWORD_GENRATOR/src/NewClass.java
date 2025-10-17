import java.util.Random;

public class NewClass {
    public static void main(String[] args) {
        // Define the desired length of the password.
        int length = 10;

        System.out.println("Generating a password of length " + length);

        // Call the method to generate the password.
        String password = generatePassword(length);

        // Print the generated password.
        System.out.println("Your new password is: " + password);
    }

    /**
     * This method generates a random password of a specified length.
     * It's static, so it can be called without creating an object of the class.
     * @param len The length of the password to be generated.
     * @return A String representing the random password.
     */
    static String generatePassword(int len) {
        // A strong password has a mix of characters.
        String capitalChars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String smallChars = "abcdefghijklmnopqrstuvwxyz";
        String numbers = "0123456789";
        String symbols = "!@#$%^&*_=+-/.?<>";

        // Combine all character sets into one string.
        String allChars = capitalChars + smallChars + numbers + symbols;

        Random random = new Random();

        // Use StringBuilder for efficient string concatenation in a loop.
        StringBuilder passwordBuilder = new StringBuilder(len);

        for (int i = 0; i < len; i++) {
            // Select a random character from the combined string.
            int randomIndex = random.nextInt(allChars.length());
            passwordBuilder.append(allChars.charAt(randomIndex));
        }

        // Convert the StringBuilder to a String and return it.
        return passwordBuilder.toString();
    }
}