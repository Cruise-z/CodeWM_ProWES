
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

        // Perform one tick of the game, handling paddle movement, ball motion, wall collisions,
        // brick collisions, scoring, and losing lives if appropriate
        public void tick(Move move) {
            // 1. Move the paddle according to the player input
            switch (move) {
                case LEFT:
                    paddleX = Math.max(paddleX - 1, 0);
                    break;
                case RIGHT:
                    paddleX = Math.min(paddleX + 1, BOARD_WIDTH - PADDLE_WIDTH);
                    break;
                case NONE:
                default:
                    // No movement if none or invalid input
            }

            // 2. Move the ball
            ballX += ballVX;
            ballY += ballVY;

            // 3. Check for bottom loss, decrement lives if necessary and reposition ball and paddle
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                levelCleared = false;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4. Handle collisions with walls
            handleWallCollision();

            // 5. Handle collisions with bricks
            handleBrickCollision();

            // 6. Update the score if bricks were removed in this tick
            score += (levelCleared ? 100 : 0) * (brickCount == 0 ? 1 : 0);
        }

        // Getters for game state properties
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

        // Helper method to reposition the ball and paddle after losing a life
        private void repositionBallAndPaddleAfterLoss() {
            ballX = BOARD_WIDTH / 2;
            ballY = 6;
            ballVX = 0;
            ballVY = 1;
            paddleX = (BOARD_WIDTH - PADDLE_WIDTH) / 2;
        }

        // Helper method to handle collisions with walls
        private void handleWallCollision() {
            // Horizontal collisions with walls
            if (ballX <= 0 || ballX + 1 > BOARD_WIDTH) {
                ballVX *= -1;
            }

            // Top wall collision
            if (ballY <= 0) {
                ballVY *= -1;
            }

            // Paddle collision
            if (ballY == PADDLE_Y && ballX + 1 > paddleX && ballX < paddleX + PADDLE_WIDTH) {
                ballVY *= -1;
            }
        }

        // Helper method to handle collisions with bricks
        private void handleBrickCollision() {
            for (Brick brick : bricks) {
                if (!brick.isBroken() && brick.isCollided(ballX, ballY)) {
                    // Remove the brick if it collides with the ball
                    brick.remove();
                    brickCount--;
                    levelCleared = brickCount == 0; // Set level cleared if all bricks are removed in this tick
                    // Reverse vertical ball direction
                    ballVY *= -1;
                    // No need to handle more bricks
                    break;
                }
            }
        }

        // Nested Brick class
        private static class Brick {
            private final int x;
            private final int y;
            private int durability;

            public Brick(int x, int y, int durability) {
                this.x = x;
                this.y = y;
                this.durability = durability;
            }

            public int getX() {
                return x;
            }

            public int getY() {
                return y;
            }

            public int getDurability() {
                return durability;
            }

            public boolean isBroken() {
                return durability <= 0;
            }

            public void remove() {
                durability = 0; // Simply set durability to 0 indicating it's broken
            }

            public boolean isCollided(int bx, int by) {
                // Simple AABB collision detection
                return bx >= x && bx + 1 <= x + 1 && by == y; // Assuming bricks and ball have size of 1x1
            }
        }
    }

    // Enum representing possible paddle moves
    public enum Move {
        LEFT,
        RIGHT,
        NONE
    }

    // Main method, starting a no-IO demo and returning normally without exceptions
    public static void main(String[] args) {
        // Construct a new engine instance
        Engine engine = new Engine();

        // Reset the game state to start a new round
        engine.reset();

        // Example demo: set ball position, add one brick, simulate one tick
        engine.setBall(5, 4, 0, -1); // Place ball at (5, 4), moving upwards vertically
        engine.addBrick(5, 3, 1);   // Place brick at (5, 3)

        // Execute a tick with no additional movement
        engine.tick(Move.NONE);

        // Print out final game state for demonstration
        // Note: This demonstrates an internal state print. Actual test should use explicit getter checks.
        //System.out.println("Score: " + engine.getScore());
        //System.out.println("Lives: " + engine.getLives());
        //System.out.println("Level Cleared: " + engine.isLevelCleared());
        //System.out.println("Brick Count: " + engine.getBrickCount());
    }
}