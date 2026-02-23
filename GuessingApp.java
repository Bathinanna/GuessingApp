import java.util.Scanner;

public class GuessingApp {
    public static void main(String[] args) {

        GameConfig config = new GameConfig();
        config.showRules();

        Scanner scanner = new Scanner(System.in);

        // Ask player name once
        System.out.print("Enter player name: ");
        String player = scanner.nextLine().trim();
        if (player.isEmpty()) {
            player = "Unknown";
        }

        int attempts = 0;
        int hintCount = 0;
        boolean won = false;

        long startTime = System.currentTimeMillis();

        while (attempts < config.getMaxAttempts()) {
            System.out.print("Enter your guess (or 'q' to quit): ");

            String raw = scanner.nextLine();

            if ("q".equalsIgnoreCase(raw)) {
                System.out.println("Exiting game. Goodbye!");
                break;
            }

            int guess;
            try {
                // UC4: Validation using ValidationService
                guess = ValidationService.validateAndParse(raw, config.getMin(), config.getMax());
            } catch (InvalidInputException ex) {
                System.out.println(ex.getMessage());
                continue; // invalid input does not consume attempt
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
                won = true;
                break;
            }
        }

        if (!won && attempts >= config.getMaxAttempts()) {
            System.out.println("Out of attempts. The number was " + config.getTargetNumber() + ".");
        }

        long durationMs = System.currentTimeMillis() - startTime;

        // UC5: persist the result for later reference
        boolean saved = StorageService.saveResult(
            player,
            attempts,
            config.getTargetNumber(),
            won,
            durationMs
        );

        if (saved) {
            System.out.println("Game result saved to game_results.txt");
        } else {
            System.out.println("Game result could not be saved.");
        }

        scanner.close();
    }
}
