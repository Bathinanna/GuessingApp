🎯 Guessing App (Java, Console)

A beginner‑friendly Java console game to practice core programming concepts through small, focused **Use Cases (UC1–UC6)**.

No build tools, no packages—just plain `.java` files you can compile and run from the terminal.

---

## ✅ Use Cases Implemented

### UC1 — Game Initialization
- Primitive data types, `Random`
- Constructor initialization
- Encapsulation (private fields)
- Constants (final)
- Generates target number, initializes attempts/hints, shows rules

### UC2 — User Guess Submission
- `Scanner` input handling
- Looping (while)
- Method invocation
- Input validation (basic numeric)
- Compares guess vs target; feedback: **CORRECT / LOW / HIGH**

### UC3 — Hint Generation
- Controlled hint logic (even/odd, range, divisibility)
- Limited number of hints per game
- Clean separation via `HintService`

### UC4 — Error Handling & Validation
- Custom exception: `InvalidInputException`
- Central validator: `ValidationService`
- Robust parsing + range checks (no crashes on bad input)

### UC5 — Game Result Storage (File)
- Saves one line per game to `game_results.txt`
- Recorded fields: player, attempts, target, WON/LOST, duration, timestamp
- Simple append‑only text format

### UC6 — Game Restart & Exit
- Outer game loop for multiple rounds
- Restart prompt (`y/yes`) and immediate exit (`q` in round)
- Clean scanner lifecycle and per‑round re‑initialization
