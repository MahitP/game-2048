# Game 2048
A Java Swing implementation of the 2048 puzzle game. The application features a custom-rendered board with color-coded tiles, directional slide-and-merge mechanics, and a persistent top-10 high score leaderboard. All graphics and input handling are implemented directly using Java's built-in AWT and Swing libraries.

## 🚀 Overview
This desktop application replicates the mechanics of the classic 2048 game. Players combine matching number tiles on a 4x4 grid to reach the 2048 tile and beyond. The game continuously tracks the current score and compares it against a file-backed leaderboard when the game ends.

## ✨ Features
- 4x4 game grid with standard 2048 slide and merge mechanics.
- Custom rendering via Java Swing, bypassing default UI components.
- Persistent top-10 high score tracking using local file I/O.
- Dynamic font sizing to prevent text overflow on high-value tiles.
- Logarithmic color mapping for tile backgrounds based on their current value.

## 🛠️ Technical Implementation
The game is built as a subclass of `JPanel` and implements `KeyListener` for input handling. The board state is maintained in a 2D integer array (`int[][] grid`). Rendering is handled entirely inside an overridden `paintComponent` method using `Graphics2D` to draw the colored rectangles and strings representing the tiles.

The movement logic iterates through the grid in a specific order depending on the direction pressed. For example, moving right processes columns from right to left (index 2 down to 0) to ensure tiles stack correctly against the wall or other tiles. A boolean matrix (`boolean[][] merged`) is reset on each key press to track which tiles have already been merged during the current move.

## 🧠 Design Decisions & Challenges
- **Merge-Once Tracking:** A boolean matrix is used to track merged tiles to prevent a single move from triggering chain merges. Without this, a row like `[2, 2, 4, 8]` moving right could recursively collapse into a single `16` tile in one turn, which violates the game's rules.
- **Directional Iteration:** The slide algorithm processes the grid in a specific order based on the move direction. Moving left processes left-to-right, while moving right processes right-to-left. This ensures tiles collapse in the correct sequence without skipping over open spaces.
- **Logarithmic Color Indexing:** Tile colors are stored in a flat 16-element array. The correct color is retrieved by calculating `log₂(tile value) - 1`. This maps tile values (2, 4, 8) directly to array indices (0, 1, 2) cleanly, without requiring extensive switch statements or hash maps.
- **Game-Over Detection:** The `canMove()` method checks for empty spaces first. If the board is full, it verifies if any adjacent tiles share the same value horizontally or vertically. This ensures the game only ends when no valid moves remain, rather than ending prematurely just because the grid is full.
- **Tile Spawn Logic:** A deep copy of the grid is created before processing a move. A new tile is only spawned if comparing the new grid to the copied grid reveals a state change, preventing tile spawns when pressing a direction that results in no movement.

## 📁 Project Structure
- `Game2048.java`: Main application class containing the game loop, rendering logic, file I/O, and slide algorithms.
- `TopTen.txt`: Text file used to store the persistent leaderboard data.

## ▶️ Running the Project
**Requirements:** Java Development Kit (JDK) 8 or higher.

1. Clone the repository and navigate to the project root directory.
2. Compile the Java file:
   ```bash
   javac Game2048.java
   ```
3. Run the compiled application:
   ```bash
   java Game2048
   ```
4. Use the arrow keys to slide tiles. Press `N` to start a new game after a game over.

## 🔮 Future Improvements
- Add an undo move functionality to revert the previous board state.
- Implement animated tile movement and merge scaling effects.
- Support variable grid sizes like 5x5 or 6x6.
- Introduce weighted random tile spawns (e.g., 90% twos, 10% fours).

## Author
Mahit Pulavarthi — [github.com/MahitP](https://github.com/MahitP)
