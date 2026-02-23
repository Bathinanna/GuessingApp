import java.util.Scanner;

public class GuessingApp {
    public static void main(String[] args) {

        GameConfig config = new GameConfig();
        config.showRules();

        Scanner scanner = new Scanner(System.in);
        int attempts = 0;
        int hintCount = 0;

        while (attempts < config.getMaxAttempts()) {
            System.out.print("Enter your guess (or 'q' to quit): ");

            String raw = scanner.nextLine();

            // Optional quit
            if ("q".equalsIgnoreCase(raw)) {
                System.out.println("Exiting game. Goodbye!");
                break;
            }

            int guess;
            try {
                // UC4 validation (numeric + range)
                guess = InputValidator.validateAndParse(raw, config.getMin(), config.getMax());
            } catch (InvalidInputException ex) {
                // Do not count invalid input as an attempt
                System.out.println(ex.getMessage());
                continue;
            }

            attempts++;

            String result = GuessValidator.validateGuess(guess, config.getTargetNumber());

            if (!"CORRECT".equals(result)) {
                if (hintCount < config.getMaxHints()) {
                    hintCount++;
                    String hint = HintService.generateHint(config.getTargetNumber(), hintCount);
                    System.out.println(hint);
                } else {
                    System.out.println("No more hints available");
                }
            }

            System.out.println(result);

            if ("CORRECT".equals(result)) {
                System.out.println("You guessed it in " + attempts + " attempts.");
                break;
            }
        }

        // Simple end message if attempts exhausted
        if (attempts >= config.getMaxAttempts()) {
            System.out.println("Out of attempts. The number was " + config.getTargetNumber() + ".");
        }

        scanner.close();
    }
}
