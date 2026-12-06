# COMP2042 Coursework – Snake Game

## GitHub

https://github.com/jiaen10/COMP2042SaiJiaEn

## Compilation Instructions

**Requirements**
- JDK 21 or newer (`maven.compiler.release` is 21 in `pom.xml`; developed and tested with JDK 25)
- IntelliJ IDEA
- Internet access on the first build, so Maven can download JavaFX 25.0.1 and JUnit 5 (Jupiter)

**Run in IntelliJ IDEA**
1. Unzip the project (or clone the repository).
2. Open IntelliJ and choose **File → Open**, then select the project folder (the one containing `pom.xml`). Trust the project and wait for Maven to finish importing.
3. Go to **File → Project Structure → Project** and set the SDK to JDK 21 or newer.
4. Open the **Maven** tool window and run **snake-javafx → Plugins → javafx → javafx:run**.

> Running `Main` directly can fail with "JavaFX runtime components are missing". Use `javafx:run` as above.

**Run from the command line** (in the project folder):

| System | Command |
|---|---|
| Windows (Git Bash) | `./mvnw.cmd clean javafx:run` |
| Windows (Command Prompt) | `mvnw.cmd clean javafx:run` |
| macOS / Linux | `./mvnw clean javafx:run` |

**Run the unit tests:** in IntelliJ, right-click `src/test/java` and choose **Run 'All Tests'**.

**Controls**

| Key | Action |
|---|---|
| Arrow keys | Move the snake (and start the game) |
| P | Pause / resume |
| Tab | Restart |
| + / − | Enter / leave full screen |
| Esc | Return to the main menu |

## Implemented and Working Properly

| Feature | Description | Branch |
|---|---|---|
| Pause and resume | **P** now toggles between pause and resume and shows a "PAUSED" overlay. In the original code **P** called `animation.stop()` with no feedback, and any arrow key silently restarted the game. Arrow keys are now ignored while paused, and restarting with **Tab** clears the overlay. | `feature/pause-menu`, `fix/high-score-and-pause` |
| Persistent high score | The highest score is saved to `highscore.txt` and shown at the top of the screen during play. It is saved when the snake dies, when the player wins, restarts (**Tab**) or exits to the menu (**Esc**), so it survives restarts and relaunching the game. | `feature/high-score`, `fix/high-score-and-pause` |
| Improved in-game display | The score sits at the top left, the high score at the top centre, and the pause, game-over and win messages in the centre. Score labels are white with a drop shadow and game-over/win labels are red, so they stay readable over the board. All labels resize when entering or leaving full screen. | `feature/high-score`, `style/hud-label-colours` |
| All power-up coins can appear | Because of a bug in the original code, the Rainbow coin (speed boost) could never spawn. Gold, Rainbow, Blue and Silver coins can now all appear. | `refactor/coin-factory-pattern` |
| Snake cannot reverse into itself | Pressing the opposite direction (e.g. DOWN while moving UP) is now always ignored instead of killing the snake instantly. | `fix/input-validation-logic` |

## Implemented but Not Working Properly

- **High score file location.** `ScoreManager` writes `highscore.txt` to the current working directory, so the stored high score depends on where the game is launched from. The JUnit test `testScoreManagerSaving` also writes to this same file, so running the tests leaves a high score of 150 behind. I added `highscore.txt` to `.gitignore` so it is never committed. A proper fix would let the tests pass in a separate file path (for example through a constructor or setter in `ScoreManager`).

## Features Not Implemented

- **Coin sound effect.** The project includes `coinSound.wav`, and the original `GameController` stored its path, but the sound was never played. I removed the unused field rather than leave dead code. It could be added later with `javafx.scene.media.AudioClip`.
- **Package restructuring.** All classes are still in `com.comp2042`. I planned to split them into `model`, `view` and `controller` packages, but left this out near the deadline because moving classes also changes the FXML controller path and resource loading, and I did not want to risk breaking a working build.
- **Coin effects through polymorphism.** `GameController.powerCoin()` still uses `getClass()` checks to apply each coin's effect. A cleaner design would give `Coin` an `applyEffect(...)` method that each subclass overrides, so new coin types would not require changing the controller (Open/Closed Principle).

## New Java Classes

| Class | Location | Purpose |
|---|---|---|
| `CoinFactory` | `src/main/java/com/comp2042/CoinFactory.java` | Simple factory. `createCoin(game, snek, obstacle)` decides which coin to spawn (normal, Gold, Rainbow, Blue or Silver) from the power-up setting and a random roll. This logic used to sit inside `GameController`; moving it out removes coin-creation details from the controller and fixed the Rainbow coin bug. |
| `ScoreManager` | `src/main/java/com/comp2042/ScoreManager.java` | Reads and writes the high score in `highscore.txt`. `saveHighScore(score)` only writes when the new score is higher. File or number errors are caught and treated as a high score of 0, so a missing or corrupt file cannot crash the game. |
| `GameTest` | `src/test/java/com/comp2042/GameTest.java` | JUnit 5 tests for `Game` and `ScoreManager` (see Testing). |

## Modified Java Classes

**`GameController`**
- `key` and `lastKey` changed from `public static` to `private` instance fields. Previously `GameView` read the controller's static fields directly; now the keys are passed in as parameters (encapsulation).
- `valKey()` rewritten as a `switch`. This fixed a bug where DOWN was compared with DOWN instead of UP, which let the snake reverse straight into its own body.
- Coin creation now goes through `CoinFactory`; the old `newCoin()` method was removed. That method had a duplicate `ran == 1` condition, so the Rainbow coin branch could never run.
- **P** toggles `animation.pause()` / `animation.play()` and shows or hides the pause overlay; arrow keys are ignored while paused.
- Calls `ScoreManager.saveHighScore()` on death, win, restart and exit, and refreshes the high score label after a restart.
- Removed dead code: `legacyScoreMultiplier`, `calculateBonusScore()`, the unused `Media`, `MediaPlayer` and `File` imports, `coinSoundPath`, an unused obstacle count in `reset()`, and a duplicate score-label update.
- Label font changes moved into `GameView` (see below).

**`GameView`**
- `turnDir(snek, lastKey, currentKey)` now receives the keys as parameters instead of reading `GameController`'s static fields.
- New `setLargeFonts()` and `setSmallFonts()` hold the full-screen font logic that used to be in the controller (Single Responsibility).
- New `highScoreLabel` and `pauseLabel`, with `updateHighScoreLabel()` and `setPauseVisibility()`.

**`MainMenuController`**
- Adds the high score and pause labels to the game screen and repositions the on-screen labels (score top left, high score top centre, messages centred).

**Other files**
- `styling.css`: styles for the pause, score, high score, game-over and win labels.
- `pom.xml`: JUnit 5 test dependency.
- `.gitignore`: ignores `highscore.txt`.

## Design Decisions

- **Factory pattern (simple factory):** `CoinFactory` keeps all coin-creation rules in one place. Adding a new coin type means adding a subclass and one `case` in the factory, instead of editing the game loop.
- **Single Responsibility Principle:** file storage lives in `ScoreManager`, label styling in `GameView`, and input handling and the game loop in `GameController`.
- **Encapsulation:** removing the `public static` key fields means other classes can no longer change the controller's state directly.
- **Polymorphism:** each `Coin` subclass overrides `getPoints()` and `getImage()`, so the view and scoring code treat every coin the same way.
- **Known limitation:** coin effects still use `getClass()` checks in `powerCoin()`, which breaks the Open/Closed Principle (see Features Not Implemented).

The class diagram is in `Design.pdf`.

## Testing

**JUnit tests** (`GameTest`, all passing):

| Test | What it checks |
|---|---|
| Initial score | A new `Game` starts with a score of 0 |
| Score increase | Adding points increases the score by the right amount |
| Game not won at start | `gameWon()` is false for a new game |
| `testScoreManagerSaving` | Saving 100 then 50 keeps 100 (a lower score must not overwrite), and saving 150 updates it to 150 |

![JUnit Tests Passing](src/main/resources/images/testpassed.png)

**Manual tests**

| Test | Expected result | Result |
|---|---|---|
| Press P during play, then an arrow key | Game stays paused; only P resumes | Pass |
| Press Tab while paused | Game restarts and "PAUSED" disappears | Pass |
| Die with a new best score, press Tab | High score label keeps the new best | Pass |
| Close and relaunch the game | High score is still shown | Pass |
| Move UP, then press DOWN | Input ignored; snake does not reverse | Pass |
| Play until a Rainbow coin appears and eat it | Snake speeds up | Pass |

## Unexpected Problems

- **Tests missing from `main`.** The JUnit tests were written on `test/junit-setup-and-coverage`, but they were never committed and that branch was never pushed, so `main` on GitHub only had an empty `GameTest` class. I found this by comparing my local branches with GitHub (`git branch -vv`), then committed the tests on a new branch, `test/junit-tests`, and merged it with pull request #10.
- **Local `main` behind GitHub.** After merging pull requests on GitHub I had not pulled, so my local `main` was 6 commits behind `origin/main`. Fixed with `git pull` before starting new branches.
- **High score not actually saved.** `ScoreManager.saveHighScore()` existed but was never called, so the high score reset after every restart. The live label hid this because it shows the current score when it is higher. Fixed by calling it whenever a run ends.
- **Pause could be skipped.** Arrow keys always called `animation.play()`, so pressing one while paused resumed the game with "PAUSED" still on screen. Fixed by ignoring arrow keys while the game is paused.
