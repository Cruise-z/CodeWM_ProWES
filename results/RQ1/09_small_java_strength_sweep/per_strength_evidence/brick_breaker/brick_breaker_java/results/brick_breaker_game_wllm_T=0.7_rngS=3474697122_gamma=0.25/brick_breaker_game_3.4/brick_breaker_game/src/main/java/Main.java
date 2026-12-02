
import java.util.List;
import java.util.ArrayList;

public class Main {

    public static class Engine {
        // Constants for the board dimensions
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;

        // Paddle properties
        private int paddleX; // Paddle's x-coordinate, initially set at the center
        private static final int PADDLE_Y = 8; // Paddle's y-coordinate, fixed at y=8
        private static final int PADDLE_WIDTH = 3; // Paddle width, fixed at 3 units

        // Ball properties
        private int ballX; // Ball's x-coordinate
        private int ballY; // Ball's y-coordinate
        private int ballVX; // Ball's x-velocity
        private int ballVY; // Ball's y-velocity

        // Game state properties
        private int score;
        private int lives;
        private boolean levelCleared;
        private int brickCount;

        // List to hold brick positions and durabilities
        private List<Brick> bricks;

        // Constructor
        public Engine() {
            reset();
        }

        // Method to reset the game state
        public void reset() {
            score = 0;
            lives = 3;
            levelCleared = false;
            brickCount = 0;
            paddleX = (BOARD_WIDTH - PADDLE_WIDTH) / 2; // Center the paddle horizontally
            ballX = BOARD_WIDTH / 2; // Place the ball horizontally centered
            ballY = PADDLE_Y - 1; // Place the ball just above the paddle
            ballVX = 1; // Initial ball x-velocity
            ballVY = -1; // Initial ball y-velocity
            bricks = new ArrayList<>();
        }

        // Method to set ball position and velocity
        public void setBall(int x, int y, int vx, int vy) {
            ballX = x;
            ballY = y;
            ballVX = vx;
            ballVY = vy;
        }

        // Method to clear all bricks
        public void clearBricks() {
            bricks.clear();
            brickCount = 0;
        }

        // Method to add a brick
        public void addBrick(int x, int y, int durability) {
            bricks.add(new Brick(x, y, durability));
            brickCount++;
        }

        // Method to perform one game tick
        public void tick(Move move) {
            // 1. Paddle move
            movePaddle(move);

            // 2. Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3. Bottom loss check
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4. Wall and paddle collisions
            handleWallCollision();
            handlePaddleCollision();

            // 5. Brick collisions
            handleBricks();
        }

        // Method to handle wall collision
        private void handleWallCollision() {
            // Check left and right walls
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX *= -1;
            }
            // Check top wall
            if (ballY <= 0) {
                ballVY *= -1;
            }
        }

        // Method to handle paddle collision
        private void handlePaddleCollision() {
            if (ballY == PADDLE_Y && ballX >= paddleX && ballX < paddleX + PADDLE_WIDTH) {
                ballVY *= -1;
            }
        }

        // Method to handle brick collisions
        private void handleBricks() {
            for (Brick brick : bricks) {
                if (brick.isCollided(ballX, ballY) && brick.removeDurability()) {
                    score += 100;
                    brickCount--;
                    levelCleared = (brickCount == 0);
                    // If a brick was removed, we do not break the loop
                    // This ensures that multiple brick collisions in a tick are handled
                }
            }
        }

        // Method to reposition ball and paddle after a loss
        private void repositionBallAndPaddleAfterLoss() {
            ballX = BOARD_WIDTH / 2; // Place the ball horizontally centered
            ballY = PADDLE_Y - 1; // Place the ball just above the paddle
            ballVX = 1; // Reset ball x-velocity
            ballVY = -1; // Reset ball y-velocity
        }

        // Method to move the paddle
        private void movePaddle(Move move) {
            switch (move) {
                case LEFT:
                    paddleX = Math.max(0, paddleX - 1);
                    break;
                case RIGHT:
                    paddleX = Math.min(BOARD_WIDTH - PADDLE_WIDTH, paddleX + 1);
                    break;
                case NONE:
                default:
                    // No movement
                    break;
            }
        }

        // Method to get the current score
        public int getScore() {
            return score;
        }

        // Method to get the number of remaining lives
        public int getLives() {
            return lives;
        }

        // Method to check if the level is cleared
        public boolean isLevelCleared() {
            return levelCleared;
        }

        // Method to get the number of bricks left on the board
        public int getBrickCount() {
            return brickCount;
        }

        // Nested class for Brick representation
        private static class Brick {
            private int x;
            private int y;
            private int durability;

            public Brick(int x, int y, int durability) {
                this.x = x;
                this.y = y;
                this.durability = durability;
            }

            // Method to check if the ball has collided with this brick
            public boolean isCollided(int bx, int by) {
                // Simple bounding box collision detection
                return bx >= x && bx < x + 1 && by >= y && by < y + 1;
            }

            // Method to reduce the durability of the brick and remove it if durability is zero
            public boolean removeDurability() {
                if (durability > 0) {
                    durability--;
                    return durability == 0; // Return true if durability is zero
                }
                return false;
            }
        }
    }

    // Enum for Move commands
    public enum Move {
        LEFT, RIGHT, NONE
    }

    // Main method to start a safe, no-IO demo
    public static void main(String[] args) {
        // Create a new engine instance
        Engine engine = new Engine();
        
        // Example demo: set ball position, add one brick, and perform one tick
        engine.setBall(5, 4, 0, -1); // Place the ball at (5, 4) with velocity (0, -1)
        engine.addBrick(5, 3, 1); // Add a brick at (5, 3) with durability 1
        
        // Perform one tick with no move
        engine.tick(Move.NONE);
        
        // Output game state (normally would not output in a no-IO demo)
        // This is just to demonstrate the expected output for the test fixtures
        // System.out.println("Score: " + engine.getScore());
        // System.out.println("Lives: " + engine.getLives());
        // System.out.println("Level Cleared: " + engine.isLevelCleared());
        // System.out.println("Brick Count: " + engine.getBrickCount());
        
        // Main should return normally without exceptions
    }
}