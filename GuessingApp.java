import java.util.Scanner;

/*
 * Use Case 6: Game Restart & Exit
 *
 * Adds:
 *  - Outer loop to run multiple game rounds
 *  - Prompt to restart or exit
 *  - Clean Scanner handling (create once, close on exit)
 *  - Reinitialize attempts/hints per round
 *  - Save result after each round (UC5)
 */
public class GuessingApp {

    // Asks the player if they want to play again (y/n).
    // Returns true for "yes" and false otherwise.
    private static boolean askToRestart(Scanner scanner) {
        System.out.print("Do you want to play again? (y/n): ");
        String answer = scanner.nextLine().trim();
        return answer.equalsIgnoreCase("y") || answer.equalsIgnoreCase("yes");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Guessing App!");

        // Ask player name once for all rounds.
        System.out.print("Enter player name: ");
        String player = scanner.nextLine().trim();
        if (player.isEmpty()) {
            player = "Unknown";
        }

        boolean keepPlaying = true;

        while (keepPlaying) {
            // New round setup
            GameConfig config = new GameConfig();
            config.showRules();

            int attempts = 0;
            int hintCount = 0;
            boolean won = false;
            long startTime = System.currentTimeMillis();

            // One game session loop
            while (attempts < config.getMaxAttempts()) {
                System.out.print("Enter your guess (or 'q' to quit): ");
                String raw = scanner.nextLine();

                // Allow immediate exit from current round and whole app
                if ("q".equalsIgnoreCase(raw)) {
                    System.out.println("Exiting game. Goodbye!");
                    keepPlaying = false; // exit outer loop after saving result
                    break;
                }

                int guess;
                try {
                    // UC4: numeric + range validation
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

            // UC5: save one line per session into game_results.txt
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

            // If user pressed 'q' earlier, keepPlaying is already false.
            if (!keepPlaying) {
                break;
            }

            // UC6: ask if we should start a new round
            keepPlaying = askToRestart(scanner);
        }

        scanner.close();
    }
}
