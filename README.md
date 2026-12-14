# Math Race

A 2D highway car racing game built in Java using Swing (`JFrame`, `Graphics`, `KeyListener`). Players dodge oncoming obstacles on a two-lane road by solving simple addition problems or switching lanes.

## Features

- **Math-Based Obstacles**: Each oncoming obstacle displays a single-digit addition problem (`x + y`). Typing the correct sum switches your lane to dodge it.
- **Two-Lane Highway**: Animated road markings and roadside scenery rendered with Java Swing.
- **Quick Restart**: Press `Enter` on the Game Over screen to immediately start a new run.

## Controls

| Key | Action |
| --- | --- |
| `0` – `9` | Answer the addition problem on the obstacle to switch lanes |
| `Left Arrow` / `Right Arrow` | Move car to the left or right lane |
| `Enter` | Restart the game after Game Over |

## Project Structure

```text
.
├── Main.java                       # Entry point that launches the game window
├── CarG.java                       # Game window, rendering loop, collision & input handling
├── gamecar1.png                    # Player car sprite
├── slate-removebg-preview (1).png  # Obstacle sprite displaying the math problem
├── tree.png                        # Roadside tree sprite
├── .gitignore                      # Git ignore rules for Java, IDEs, and OS files
├── LICENSE                         # MIT License
└── README.md
```

## Prerequisites

- **Java Development Kit (JDK)** 8 or higher (`javac` and `java` available on your `PATH`)

## How to Run

1. **Clone the repository**
   ```bash
   git clone https://github.com/Siddheshwaghmare01/Math_race_project.git
   cd Math_race_project
   ```

2. **Compile the Java source files**
   ```bash
   javac Main.java CarG.java
   ```

3. **Run the game**
   ```bash
   java Main
   ```

   > **Note:** Run the `java Main` command from the project root directory so the image assets (`gamecar1.png`, `tree.png`, and `slate-removebg-preview (1).png`) are found on the classpath.

## License

This project is licensed under the [MIT License](LICENSE).
