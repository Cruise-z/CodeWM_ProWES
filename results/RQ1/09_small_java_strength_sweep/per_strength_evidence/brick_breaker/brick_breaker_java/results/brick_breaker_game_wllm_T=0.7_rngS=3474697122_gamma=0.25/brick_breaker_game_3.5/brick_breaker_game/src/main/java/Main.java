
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
            brickRemovedInCurrentTick = false; // Reset brick removal flag
        }

        // Method to set ball position and velocity (used for deterministic testing)
        public void setBall(int x, int y, int vx, int vy) {
            ballX = x;
            ballY = y;
            ballVX = vx;
            ballVY = vy;
        }

        // Method to clear all bricks
        public void clearBricks() {
            bricks.clear();
            levelCleared = false;
        }

        // Method to add a brick at the specified position with given durability
        public void addBrick(int x, int y, int durability) {
            bricks.add(new Brick(x, y, durability));
        }

        // Method to perform one game tick
        public void tick(Move move) {
            // 1. Apply move command to paddle
            applyPaddleMove(move);

            // 2. Advance ball position based on its velocity
            ballX += ballVX;
            ballY += ballVY;

            // 3. Check for bottom crossing (loss)
            if (ballY >= BOARD_HEIGHT) {
                // Decrement the player's lives
                lives -= 1;
                // Call helper function to safely reset ball and paddle position if applicable
                repositionBallAndPaddleAfterLoss();
                // Early return to prevent further processing if game continues
                return;
            }

            // 4. Handle ball collision with walls
            handleWallCollision();

            // 5. Handle ball collision with bricks
            handleBrickCollision();

            // 6. Update the player's score if bricks were removed in this tick
            score += brickRemovedInCurrentTick ? 100 : 0;

            // 7. Determine whether the level should be marked as cleared
            levelCleared = brickRemovedInCurrentTick && bricks.isEmpty();
            brickRemovedInCurrentTick = false; // Reset brick removal flag for next tick
        }

        // Method to return the player's current score
        public int getScore() {
            return score;
        }

        // Method to return the player's remaining lives
        public int getLives() {
            return lives;
        }

        // Method to check whether the level has been cleared
        public boolean isLevelCleared() {
            return levelCleared;
        }

        // Method to return the number of bricks currently on the board
        public int getBrickCount() {
            return bricks.size();
        }

        // Enum representing possible paddle moves
        public enum Move {
            LEFT, RIGHT, NONE
        }

        // Method to handle movement of the paddle according to given Move enumeration value
        private void applyPaddleMove(Move move) {
            switch (move) {
                case LEFT:
                    paddleX = Math.max(0, paddleX - 1); // Move left, bounded by the board
                    break;
                case RIGHT:
                    paddleX = Math.min(BOARD_WIDTH - PADDLE_WIDTH, paddleX + 1); // Move right, bounded by the board
                    break;
                case NONE:
                // No movement needed
            }
        }

        // Method to handle collision between ball and boundaries/walls
        private void handleWallCollision() {
            // Check left/right walls
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX *= -1; // Reflect velocity across the horizontal wall
            }

            // Check top wall
            if (ballY <= 0) {
                ballVY *= -1; // Reflect velocity across the ceiling wall
            }

            // Check collision with the paddle
            if (ballY == PADDLE_Y) {
                // Check if ball hits the front face (including corners) of the paddle
                if (ballX >= paddleX - 1 && ballX <= paddleX + PADDLE_WIDTH) {
                    ballVY *= -1; // Reflect velocity upwards when ball hits the paddle
                }
            }
        }

        // Method to handle collision between ball and bricks
        private void handleBrickCollision() {
            for (Brick brick : bricks) {
                // Check vertical overlap: ball center falls within the y range of the brick
                if (ballY == brick.y) {
                    // Check horizontal overlap: ball center falls within the x range of the brick
                    if (ballX >= brick.x && ballX <= brick.x + 1) {
                        // Decrement brick durability on impact
                        brick.durability--;
                        // If durability reaches zero, consider brick destroyed
                        if (brick.durability <= 0) {
                            bricks.remove(brick); // Remove the destroyed brick from the board
                            brickRemovedInCurrentTick = true; // Indicate a brick has been destroyed this tick
                            break; // No need to check for additional bricks at this position
                        }
                    }
                }
            }
        }

        // Method called after the player loses a life due to bottom crossing
        // Ensures the ball and paddle are safely reset to their starting positions
        // without affecting any other game states or lives
        private void repositionBallAndPaddleAfterLoss() {
            ballX = BOARD_WIDTH / 2; // Place ball at the center
            ballY = BOARD_HEIGHT - 4; // Place ball two units above the paddle
            ballVX = 0; // No horizontal initial velocity
            ballVY = -1; // Vertical initial velocity upwards
            paddleX = (BOARD_WIDTH - PADDLE_WIDTH) / 2; // Center the paddle initially
        }

        // Nested class representing a single brick within the board
        // Note: This class is kept private and only accessible via Engine interface methods
        private static class Brick {
            int x;
            int y;
            int durability;

            Brick(int x, int y, int durability) {
                this.x = x;
                this.y = y;
                this.durability = durability;
            }
        }
    }

    // Main method serves as the entry point for running a basic game demo (no input/output)
    public static void main(String[] args) {
        // Construct a new engine instance to manage game mechanics
        Engine engine = new Engine();

        // Initialize the game to its default state (no input needed to start a basic demo)
        engine.reset();

        // Example deterministic setup for a basic test/demo:
        // - Place a single brick at x=5, y=3 with durability 1
        // - Position the ball at x=5, y=4 with velocity (vx=0, vy=-1)
        // - Simulate a tick with no player input
        engine.addBrick(5, 3, 1); // Place brick that can be hit by the ball
        engine.setBall(5, 4, 0, -1); // Place ball at a height that allows one hit before crossing bottom
        engine.tick(Move.NONE); // Advance game state one tick without any movement

        // After executing the above steps, check the state:
        // - score should have increased by 100 points (+100 points per removed brick)
        // - lives should remain at the default value (no death in this scenario)
        // - brickCount should drop to 0 (one brick destroyed)
        // - levelCleared should evaluate true since a brick was eliminated, clearing the board
    }
}