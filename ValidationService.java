public class ValidationService {

    // Parses and validates the raw input string.
    // Throws InvalidInputException on any invalid input.
    public static int validateAndParse(String input, int min, int max) throws InvalidInputException {
        if (input == null || input.trim().isEmpty()) {
            throw new InvalidInputException("Invalid input. Please enter a number.");
        }

        String s = input.trim();

        try {
            int value = Integer.parseInt(s);
            if (value < min || value > max) {
                throw new InvalidInputException("Guess must be between " + min + " and " + max + ".");
            }
            return value;
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Invalid input. Please enter numbers only.");
        }
    }
}
