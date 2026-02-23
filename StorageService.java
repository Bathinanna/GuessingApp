/*
 * Use Case 5: Game Result Storage
 *
 * This class is responsible for persisting
 * a game result record after the game ends.
 *
 * Records are stored in a simple text file
 * for quick logging & later review.
 *
 * Saved fields:
 *  - Player name
 *  - Target number
 *  - Attempts used
 *  - Result: WON or LOST
 *  - Duration (ms)
 *  - Timestamp
 *
 * Storage format (one line per game):
 *  2026-02-23T11:50:31 | player=Alice | attempts=3 | target=64 | result=WON | durationMs=10234
 */

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class StorageService {

    // File name for result storage (appended)
    private static final String RESULTS_FILE = "game_results.txt";

    /*
     * Saves one game result record.
     *
     * Returns true on success, false on failure.
     */
    public static boolean saveResult(String player,
                                     int attempts,
                                     int target,
                                     boolean won,
                                     long durationMs) {

        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        String status = won ? "WON" : "LOST";

        String line = String.format(
            "%s | player=%s | attempts=%d | target=%d | result=%s | durationMs=%d%n",
            timestamp, player, attempts, target, status, durationMs
        );

        try (FileWriter fw = new FileWriter(RESULTS_FILE, true)) {
            fw.write(line);
            return true;
        } catch (IOException e) {
            System.out.println("Failed to save result: " + e.getMessage());
            return false;
        }
    }
}
