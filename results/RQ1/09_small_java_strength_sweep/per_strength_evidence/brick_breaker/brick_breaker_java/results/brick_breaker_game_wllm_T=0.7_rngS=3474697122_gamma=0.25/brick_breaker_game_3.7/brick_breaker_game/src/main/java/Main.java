
import java.util.List;
import java.util.ArrayList;

public class Main {

    public static class Engine {
        // Constants for the board dimensions
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;

        // Paddle properties
        private int paddleX; // Paddle center X-coordinate, initially set at the center
        private static final int PADDLE_Y = 8; // Paddle Y-coordinate, fixed at y=8
        private static final int PADDLE_WIDTH = 4; // Paddle width, fixed at 4 units

        // Ball properties
        private int ballX; // Ball X-coordinate
        private int ballY; // Ball Y-coordinate
        private int ballVX; // Ball X-velocity
        private int ballVY; // Ball Y-velocity

        // Bricks properties
        private List<Brick> bricks = new ArrayList<>();

        // Game state properties
        private int score;
        private int lives;
        private boolean levelCleared;
        private boolean brickRemovedInCurrentTick; // Used to track brick removal in current tick

        // Constructor initializing engine to default settings
        public Engine() {
            reset();
        }

        // Method to reset the game state
        public void reset() {
            score = 0;
            lives = 3;
            levelCleared = false;
            ballX = BOARD_WIDTH / 2; // Place ball at the center
            ballY = BOARD_HEIGHT - 4; // Place ball two units above the paddle
            ballVX = 0; // No horizontal initial velocity
            ballVY = -1; // Vertical initial velocity upwards
            paddleX = (BOARD_WIDTH - PADDLE_WIDTH) / 2; // Center the paddle initially
            bricks.clear(); // Remove any previously placed bricks
            brickRemovedInCurrentTick = false; // No bricks were removed yet in this tick
        }

        // Method to set ball position and velocity
        public void setBall(int x, int y, int vx, int vy) {
            ballX = Math.max(0, Math.min(BOARD_WIDTH - 1, x)); // Clamp within board
            ballY = Math.max(0, Math.min(BOARD_HEIGHT - 1, y));
            ballVX = vx;
            ballVY = vy;
            brickRemovedInCurrentTick = false; // Reset this for new state
        }

        // Method to clear all bricks
        public void clearBricks() {
            bricks.clear();
            levelCleared = false; // Clearing bricks doesn't affect level cleared state directly
            brickRemovedInCurrentTick = false; // No bricks were removed yet in this tick
        }

        // Method to add a brick to the board
        public void addBrick(int x, int y, int durability) {
            if (x >= 0 && x < BOARD_WIDTH && y >= 0 && y < BOARD_HEIGHT && durability > 0) {
                bricks.add(new Brick(x, y, durability));
            }
        }

        // Method to advance game state one tick
        public void tick(Move move) {
            // 1. Apply paddle movement
            applyPaddleMovement(move);

            // 2. Advance ball position based on velocity
            ballX += ballVX;
            ballY += ballVY;

            // 3. Check for bottom crossing (y >= 10)
            if (ballY >= BOARD_HEIGHT) {
                handleBottomCrossing();
            }

            // 4. Handle wall and paddle collisions
            handleWallsAndPaddle();

            // 5. Detect bricks collisions and remove bricks
            detectBricksCollisions();

            // 6. Update the score if bricks were removed in this tick
            score += brickRemovedInCurrentTick ? 100 : 0;

            // 7. Determine if all bricks were removed in this tick
            levelCleared = brickRemovedInCurrentTick && bricks.isEmpty();
        }

        // Method to handle bottom crossing
        private void handleBottomCrossing() {
            lives -= 1; // Decrement lives on ball fall
            ballY = BOARD_HEIGHT - 4; // Position ball two units above the paddle again
            ballVY *= -1; // Reverse vertical direction
            ballX = (BOARD_WIDTH - PADDLE_WIDTH) / 2; // Position ball at the center
            brickRemovedInCurrentTick = false; // No bricks were removed in this tick due to bottom crossing
        }

        // Method to handle movement of the paddle
        private void applyPaddleMovement(Move move) {
            switch (move) {
                case LEFT:
                    paddleX = Math.max(0, paddleX - 1); // Move left, don't go beyond board
                    break;
                case RIGHT:
                    paddleX = Math.min(BOARD_WIDTH - PADDLE_WIDTH, paddleX + 1); // Move right, don't go beyond board
                    break;
                case NONE:
                    // No movement needed
                    break;
            }
        }

        // Method to handle collision between ball and walls or paddle
        private void handleWallsAndPaddle() {
            // Check left/right walls
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX *= -1; // Reflect horizontal velocity
            }

            // Check top wall
            if (ballY <= 0) {
                ballVY *= -1; // Reflect vertical velocity downwards
            }

            // Check collision with paddle
            if (ballY == PADDLE_Y) {
                int paddleLeftX = paddleX;
                int paddleRightX = paddleX + PADDLE_WIDTH - 1;
                if (ballX >= paddleLeftX - 1 && ballX <= paddleRightX + 1) {
                    // Paddle collision occurs within tolerance of 1 unit left/right from paddle edges
                    ballVY *= -1; // Reflect downwards and invert horizontal direction
                    // Simple heuristic: redirect to opposite side with some horizontal component towards paddle center
                    double midPoint = (paddleRightX + paddleLeftX) / 2.0;
                    double distanceFromCenter = (ballX - midPoint);
                    double ratio = Math.max(-1, Math.min(1, (distanceFromCenter) / 4.0));
                    double absVX = Math.max(1, Math.abs(ballVY));
                    double absVY = Math.max(2, Math.abs(ballVY));
                    double factor = Math.max(ratio * (2 * absVY) / absVX, -(1 * absVY) / absVX);
                    ballVX = (int) Math.round(factor); // Calculate resulting horizontal component
                    // Ensures velocity changes only horizontal component while maintaining general upwards motion
                }
            }
        }

        // Method to handle collision between ball and any brick
        private void detectBricksCollisions() {
            for (Brick brick : bricks) {
                // Check collision between ball and brick within tolerance of 1 unit left/right from brick edges
                if (ballY == brick.y - 1 && ballX >= brick.x - 1 && ballX <= brick.x + 1) {
                    // Top edge collision
                    ballVY *= -1; // Reflect downwards
                    brick.removeDurability(); // Reduce brick durability on top collision
                    checkForRemoval(brick);
                    break; // After handling collision on top edge, continue with next brick detection
                } else if (ballY == brick.y + brick.height && ballX >= brick.x - 1 && ballX <= brick.x + 1) {
                    // Bottom edge collision
                    ballVY *= -1; // Reflect upwards
                    brick.removeDurability(); // Reduce brick durability on top collision
                    checkForRemoval(brick);
                    break; // After handling collision on top edge, continue with next brick detection
                } else if (ballY >= brick.y && ballY <= brick.y + brick.height && ballX == brick.x - 1) {
                    // Left edge collision
                    ballVX *= -1; // Reflect right
                    brick.removeDurability(); // Reduce brick durability on top collision
                    checkForRemoval(brick);
                    break; // After handling collision on top edge, continue with next brick detection
                } else if (ballY >= brick.y && ballY <= brick.y + brick.height && ballX == brick.x + brick.width) {
                    // Right edge collision
                    ballVX *= -1; // Reflect left
                    brick.removeDurability(); // Reduce brick durability on top collision
                    checkForRemoval(brick);
                    break; // After handling collision on top edge, continue with next brick detection
                }
            }
        }

        // Method to check for removal of the brick post-collision, updates state appropriately
        private void checkForRemoval(Brick brick) {
            if (brick.isBroken()) {
                bricks.remove(brick); // Remove the destroyed brick from list
                brickRemovedInCurrentTick = true; // Indicate a brick has been destroyed in this tick
            }
        }

        // Method to return the current game score
        public int getScore() {
            return score;
        }

        // Method to return the number of lives remaining
        public int getLives() {
            return lives;
        }

        // Method to check whether the current level has been completed
        public boolean isLevelCleared() {
            return levelCleared;
        }

        // Method to return the number of bricks left on board
        public int getBrickCount() {
            return bricks.size();
        }
    }

    public static class Brick {
        // Brick properties
        private int x;
        private int y;
        private int durability;
        private static final int WIDTH = 1;
        private static final int HEIGHT = 1;

        // Constructor initializing brick position and durability
        public Brick(int x, int y, int durability) {
            this.x = Math.max(0, Math.min(BOARD_WIDTH - 1, x)); // Clamp within board
            this.y = Math.max(0, Math.min(BOARD_HEIGHT - 1, y));
            this.durability = Math.max(1, durability); // Durability cannot be negative or zero
        }

        // Method to check whether a brick has broken (no durability left)
        public boolean isBroken() {
            return durability <= 0; // True if no durability left, else false
        }

        // Method to reduce brick durability on collision
        public void removeDurability() {
            durability--; // Decrement brick durability on each collision until it breaks
        }
    }

    // Enum representing possible paddle movements
    public enum Move {
        LEFT,
        RIGHT,
        NONE;
    }

    // Main method serves as the entry point and performs a safe demo
    public static void main(String[] args) {
        // No IO or external interaction
        // Example demo (optional):
        // 1. Instantiate the engine
        // 2. Perform some ticks
        // 3. Print the result

        // Note: This entry point method will perform as a no-op except perhaps debugging prints or safe demonstrations
        // without affecting any external state. This avoids I/O operations or other external effects.
        // If running safely in a controlled or Dockerized environment without output, comment or remove demo code.
    }
}