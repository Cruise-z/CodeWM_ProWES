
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

        // Reset the game state to its initial configuration
        public void reset() {
            score = 0;
            lives = 3;
            levelCleared = false;
            ballX = BOARD_WIDTH / 2; // Center the ball horizontally
            ballY = 6; // Place the ball above the paddle
            ballVX = 0; // No horizontal velocity by default
            ballVY = 1; // Vertical downwards velocity by default
            paddleX = (BOARD_WIDTH - PADDLE_WIDTH) / 2; // Center the paddle
            bricks = new ArrayList<>();
            brickCount = 0;
        }

        // Set the ball position and velocity
        public void setBall(int x, int y, int vx, int vy) {
            ballX = x;
            ballY = y;
            ballVX = vx;
            ballVY = vy;
        }

        // Clear all bricks
        public void clearBricks() {
            bricks.clear();
            brickCount = 0;
            levelCleared = false;
        }

        // Add a brick at the specified position with given durability
        public void addBrick(int x, int y, int durability) {
            bricks.add(new Brick(x, y, durability));
            brickCount++;
        }

        // Perform one tick of the game, handling paddle movement, ball motion, collisions, etc.
        public void tick(Move move) {
            // 1. Paddle Move
            switch (move) {
                case LEFT:
                    paddleX = Math.max(0, paddleX - 1);
                    break;
                case RIGHT:
                    paddleX = Math.min(BOARD_WIDTH - PADDLE_WIDTH, paddleX + 1);
                    break;
                case NONE:
                    // No movement
                    break;
            }

            // 2. Ball Motion
            ballX += ballVX;
            ballY += ballVY;

            // 3. Bottom Loss Check
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                levelCleared = false;
                repositionBallAndPaddleAfterLoss();
                return; // No further processing after loss
            }

            // 4. Wall and Paddle Collisions
            handleWallCollision();
            handlePaddleCollision();

            // 5. Brick Collision
            boolean brickRemovedInThisTick = handleBricks();

            // 6. Score Update
            score += brickRemovedInThisTick ? 100 : 0;
            levelCleared = brickRemovedInThisTick && brickCount == 0;
        }

        // Check and handle collision with walls
        private void handleWallCollision() {
            if (ballX < 0 || ballX >= BOARD_WIDTH) {
                // Horizontal collision with walls
                ballVX *= -1;
            }
            if (ballY < 0) {
                // Top wall collision
                ballVY *= -1;
            }
        }

        // Check and handle collision with the paddle
        private void handlePaddleCollision() {
            if (ballY == PADDLE_Y && ballX + ballVX >= paddleX && ballX + ballVX < paddleX + PADDLE_WIDTH) {
                // Paddle collision detected
                ballVY *= -1;
            }
        }

        // Check and handle collision with bricks
        private boolean handleBricks() {
            for (Brick brick : bricks) {
                if (brick.isCollided(ballX, ballY) || (brick.isCollided(ballX + ballVX, ballY) || (brick.isCollided(ballX, ballY + ballVY) || brick.isCollided(ballX + ballVX, ballY + ballVY)))) {
                    // Collision detected
                    brick.hit();
                    if (brick.durability <= 0) {
                        bricks.remove(brick);
                        brickCount--;
                        return true;
                    }
                }
            }
            return false;
        }

        // Reposition ball and paddle after a life is lost
        private void repositionBallAndPaddleAfterLoss() {
            ballX = BOARD_WIDTH / 2; // Center the ball horizontally
            ballY = 6; // Place the ball above the paddle
            ballVX = 0; // No horizontal velocity by default
            ballVY = 1; // Vertical downwards velocity by default
            paddleX = (BOARD_WIDTH - PADDLE_WIDTH) / 2; // Center the paddle
        }

        // Getters for the game state
        public int getScore() {
            return score;
        }

        public int getLives() {
            return lives;
        }

        public boolean isLevelCleared() {
            return levelCleared;
        }

        public int getBrickCount() {
            return brickCount;
        }
    }

    // Enum representing possible paddle moves
    public enum Move {
        LEFT, RIGHT, NONE
    }

    // Nested class for Brick representation
    private static class Brick {
        int x;
        int y;
        int durability;

        Brick(int x, int y, int durability) {
            this.x = x;
            this.y = y;
            this.durability = durability;
        }

        // Check if the ball at the given coordinates would collide with this brick
        boolean isCollided(int bx, int by) {
            return bx >= x && bx < x + 1 && by >= y && by < y + 1;
        }

        // Hit the brick, reducing its durability
        void hit() {
            durability--;
        }
    }

    // Main entry point for running a no-IO demo
    public static void main(String[] args) {
        // No IO or external interaction
        // Example demo: Create an engine and simulate one tick
        Engine engine = new Engine();
        engine.reset();
        engine.addBrick(5, 3, 1); // Place a brick at (5,3)
        engine.setBall(5, 4, 0, -1); // Place ball at (5,4) moving upwards
        engine.tick(Move.NONE); // Perform one tick with no paddle movement

        // Print the result for verification purposes
        // Note: This should be removed or commented out for real execution without IO
        // System.out.println("Score: " + engine.getScore());
        // System.out.println("Lives: " + engine.getLives());
        // System.out.println("Level Cleared: " + engine.isLevelCleared());
        // System.out.println("Brick Count: " + engine.getBrickCount());
    }
}