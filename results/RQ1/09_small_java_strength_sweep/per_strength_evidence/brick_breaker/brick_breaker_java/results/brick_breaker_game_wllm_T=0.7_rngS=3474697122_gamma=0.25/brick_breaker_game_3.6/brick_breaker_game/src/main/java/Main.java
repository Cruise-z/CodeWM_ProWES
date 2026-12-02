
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
            brickRemovedInCurrentTick = false; // Reset brick removal state
        }

        // Method to clear all bricks
        public void clearBricks() {
            bricks.clear();
            brickRemovedInCurrentTick = false; // Reset brick removal state
        }

        // Method to add a brick at specific coordinates with durability
        public void addBrick(int x, int y, int durability) {
            bricks.add(new Brick(x, y, durability));
            brickRemovedInCurrentTick = false; // Reset brick removal state
        }

        // Method to advance game state one tick
        public void tick(Move move) {
            // 1. Perform paddle movement according to input
            switch (move) {
                case LEFT:
                    paddleX = Math.max(0, paddleX - 1); // Paddle cannot go beyond left border
                    break;
                case RIGHT:
                    paddleX = Math.min(BOARD_WIDTH - PADDLE_WIDTH, paddleX + 1); // Paddle cannot go beyond right border
                    break;
                case NONE:
                default:
                    // No paddle movement if none or invalid input
                    break;
            }

            // 2. Perform ball motion
            ballX += ballVX; // Update ball X-coordinate with velocity
            ballY += ballVY; // Update ball Y-coordinate with velocity

            // 3. Perform bottom crossing detection
            if (ballY >= BOARD_HEIGHT) {
                // Decrement lives as the ball crossed the bottom
                lives -= 1;
                // Call helper function to safely reset ball position, etc.
                repositionBallAndPaddleAfterLoss();
            } else {
                // 4. Perform wall collision detection
                // Check left/right walls
                if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                    // Reflect ball horizontally (change direction)
                    ballVX *= -1;
                    // If we are at the edge, correct it back
                    ballX = Math.max(0, Math.min(BOARD_WIDTH - 1, ballX));
                }

                // Check top wall
                if (ballY <= 0) {
                    // Reflect ball vertically (change direction)
                    ballVY *= -1;
                    // If we are at the edge, correct it back
                    ballY = Math.max(0, ballY);
                }

                // Check paddle collisions
                // Check intersection
                if (isBallOnPaddle()) {
                    // If we land on top, reflect ball
                    ballVY *= -1;
                    // If we land on left/right boundaries, reflect ball horizontally too
                    if (ballX == paddleX || ballX == paddleX + PADDLE_WIDTH - 1) {
                        ballVX *= -1;
                    }
                    // If we land on top edge or corner, correct it back
                    ballY = Math.max(PADDLE_Y - 1, ballY);
                }

                // 5. Perform brick collisions
                brickRemovedInCurrentTick = false; // No bricks were removed yet in this tick
                for (int i = 0; i < bricks.size(); i++) {
                    Brick brick = bricks.get(i);
                    // Check intersection
                    if (isBallOnBrick(brick)) {
                        bricks.remove(i); // Remove the brick
                        brickRemovedInCurrentTick = true; // Indicate a brick has been removed in this tick
                        score += 100; // Increase score for removing a brick
                        // Calculate resulting ball reflection based on direction
                        boolean onLeft = (ballX + ballVX < brick.x);
                        boolean onRight = (ballX + ballVX > brick.x + 1); // Assuming bricks take up a 1x1 grid cell
                        boolean onTop = (ballY + ballVY < brick.y);
                        boolean onBottom = (ballY + ballVY > brick.y + 1);

                        // If we land on top edge or corner, reflect ball
                        if (onTop || (onLeft && ballVY < 0) || (onRight && ballVY < 0)) {
                            ballVY *= -1;
                        }

                        // If we land on left/right boundaries, reflect ball horizontally too
                        if (onLeft || (onTop && ballVX < 0) || (onBottom && ballVX < 0)) {
                            ballVX *= -1;
                        }

                        // If we land on left/right boundaries, reflect ball horizontally too
                        if (onRight || (onTop && ballVX > 0) || (onBottom && ballVX > 0)) {
                            ballVX *= -1;
                        }

                        // If we land on top edge or corner, correct it back
                        ballY = Math.max(brick.y - 1, ballY);
                        // If we land on left/right boundaries, correct it back
                        ballX = Math.max(brick.x - 1, ballX);
                        ballX = Math.min(brick.x + 2, ballX);
                        break; // No overlap possible with other bricks
                    }
                }

                // 6. Perform score/lives/level-cleared updates
                // Check if all bricks were removed in this tick and we removed at least one
                levelCleared = (getBrickCount() == 0 && brickRemovedInCurrentTick);
            }
        }

        // Method to check ball position relative to paddle position
        private boolean isBallOnPaddle() {
            return (ballY == PADDLE_Y) && // Check y-level same as paddle y-level
                   (ballX >= paddleX) && // Check ball not to the left of the paddle
                   (ballX < paddleX + PADDLE_WIDTH); // Check ball not to the right of the paddle
        }

        // Method to check ball position relative to brick position
        private boolean isBallOnBrick(Brick brick) {
            return (ballY == brick.y) || (ballY == brick.y + 1) || // Check y-level same as brick y-level or immediately below
                   (ballY == brick.y - 1 && ballVY < 0) || // Check ball not to the above of the brick unless approaching from top
                   (ballY == brick.y + 2 && ballVY > 0) || // Check ball not to the below of the brick unless approaching from bottom
                   (ballX == brick.x) || (ballX == brick.x + 1) || // Check x-level same as brick x-level or immediately beside
                   (ballX == brick.x - 1 && ballVX < 0) || // Check ball not to the left of the brick unless approaching from left
                   (ballX == brick.x + 2 && ballVX > 0); // Check ball not to the right of the brick unless approaching from right
        }

        // Method called after ball has fallen past paddle to safely reset ball position, etc.
        private void repositionBallAndPaddleAfterLoss() {
            ballX = BOARD_WIDTH / 2; // Place ball at the center
            ballY = BOARD_HEIGHT - 4; // Place ball two units above the paddle
            ballVX = 0; // No horizontal initial velocity
            ballVY = -1; // Vertical initial velocity upwards
            paddleX = (BOARD_WIDTH - PADDLE_WIDTH) / 2; // Center the paddle initially
        }

        // Method returning current game score
        public int getScore() {
            return score;
        }

        // Method returning remaining lives in current game
        public int getLives() {
            return lives;
        }

        // Method returning state whether level cleared in current game tick
        public boolean isLevelCleared() {
            return levelCleared;
        }

        // Method returning total brick count in current game tick
        public int getBrickCount() {
            return bricks.size();
        }

        // Nested brick structure storing position/durability of bricks
        private static class Brick {
            int x;
            int y;
            int durability;

            // Constructor initializing brick position/durability
            public Brick(int x, int y, int durability) {
                this.x = Math.max(0, Math.min(BOARD_WIDTH - 1, x)); // Clamp within board
                this.y = Math.max(0, Math.min(BOARD_HEIGHT - 1, y));
                this.durability = Math.max(1, durability); // Ensure minimum durability 1
            }
        }
    }

    // Enum representing possible paddle moves (LEFT, RIGHT, NONE)
    public enum Move {
        LEFT,
        RIGHT,
        NONE;
    }

    // Main entry point performing demo game mechanics (no external interaction)
    public static void main(String[] args) {
        // Construct and reset a new engine instance to start a clean deterministic state
        Engine engine = new Engine();
        engine.reset();

        // Example demo game mechanics (no external interaction/output)
        // Place one brick at a known position/durability and place ball towards that brick path with certain velocity
        engine.addBrick(5, 3, 1); // Place brick at x=5, y=3 with durability 1
        engine.setBall(5, 4, 0, -1); // Place ball at x=5, y=4 with velocity downwards toward the brick

        // Execute a tick to advance game mechanics one step while ball hits the single brick
        engine.tick(Move.NONE); // No paddle moves

        // Verify game mechanics: brick should have been broken, level cleared, score should have increased
        // No assertions needed here, main method is required to return cleanly without exceptions/output only
    }
}