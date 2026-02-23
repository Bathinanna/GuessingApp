import java.util.Scanner;

public class GuessingApp {
    public static void main(String[] args) {
        GameConfig config = new GameConfig();
        config.showRules();

        Scanner scanner = new Scanner(System.in);
        int attempts = 0;
        int hintCount = 0;

        while (attempts < config.getMaxAttempts()) {
            System.out.print("Enter your guess: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Enter a whole number.");
                scanner.next(); // discard invalid token
                continue;       // do not count this as an attempt
            }

            int guess = scanner.nextInt();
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
                break;
            }
        }

       scanner.close();
    }
}
