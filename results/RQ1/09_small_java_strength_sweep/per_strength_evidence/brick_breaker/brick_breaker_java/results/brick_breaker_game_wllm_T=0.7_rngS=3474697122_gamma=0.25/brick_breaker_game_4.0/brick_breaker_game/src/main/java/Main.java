
import java.util.List;
import java.util.ArrayList;

public class Main {

    public static class Engine {
        // Constants for the board
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;

        // Paddle properties
        private int paddleX;
        private static final int PADDLE_Y = 8;
        private static final int PADDLE_WIDTH = 4; // Paddle occupies 4 units horizontally

        // Ball properties
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;

        // Score, lives, level cleared, and brick list
        private int score;
        private int lives;
        private boolean levelCleared;
        private List<Brick> bricks;

        // Constructor initializing engine with default settings
        public Engine() {
            reset();
            bricks = new ArrayList<>();
        }

        // Method to reset the game state
        public void reset() {
            score = 0;
            lives = 3;
            levelCleared = false;
            ballX = BOARD_WIDTH / 2; // Place ball at the center
            ballY = PADDLE_Y - 1;    // Place ball just above the paddle
            ballVX = 1;
            ballVY = -1;
            paddleX = (BOARD_WIDTH - PADDLE_WIDTH) / 2; // Place paddle at the center
            bricks.clear(); // No bricks at the start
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
            levelCleared = false;
        }

        // Method to add a brick
        public void addBrick(int x, int y, int durability) {
            bricks.add(new Brick(x, y, durability));
        }

        // Method to perform a tick of the game
        public void tick(Move move) {
            // 1) Handle paddle move
            switch (move) {
                case LEFT:
                    paddleX = Math.max(0, paddleX - 1);
                    break;
                case RIGHT:
                    paddleX = Math.min(BOARD_WIDTH - PADDLE_WIDTH, paddleX + 1);
                    break;
            }

            // 2) Advance ball position based on its velocity
            ballX += ballVX;
            ballY += ballVY;

            // 3) Check for life loss on bottom crossing
            if (ballY >= BOARD_HEIGHT) {
                lives -= 1;
                levelCleared = false;
                repositionBallAndPaddleAfterLoss();
            } else if (ballY == PADDLE_Y) {
                // Check collision with paddle
                if (ballX + ballVX >= paddleX && ballX + ballVX < paddleX + PADDLE_WIDTH) {
                    // Reverse vertical direction
                    ballVY *= -1;
                    // Make horizontal bounce
                    if (Math.abs(ballX - paddleX - PADDLE_WIDTH / 2) < ballVX)
                        ballVX *= -1;
                }
            }

            // 4) Check collision with walls
            if (ballX <= 0 || ballX + ballVX >= BOARD_WIDTH) {
                // Horizontal collision with walls
                ballVX *= -1;
            }
            if (ballY <= 0 || ballY == PADDLE_Y) {
                // Vertical collision with top wall
                // Note: Collision with paddle handled above
                ballVY *= -1;
            }

            // 5) Check collision with bricks
            for (Brick brick : new ArrayList<>(bricks)) {
                if (isBallCollidingWithBrick(ballX, ballY, brick)) {
                    // Calculate collision direction
                    // If coming from top or bottom
                    if (Math.abs(ballX - brick.x()) < ballVX &&
                            Math.abs(ballY - brick.y()) < ballVY) {
                        ballVY *= -1;
                    // If coming from sides
                    } else if (Math.abs(ballX - brick.x()) < ballVX &&
                            Math.abs(ballY - brick.y()) < ballVY) {
                        ballVX *= -1;
                    }

                    // Reduce brick durability
                    brick.hit();

                    // If durability is zero, remove the brick
                    if (brick.durability() <= 0) {
                        bricks.remove(brick);
                    }

                    // Increase score for removing a brick
                    score += 100;

                    // Check if all bricks are cleared
                    levelCleared = bricks.isEmpty();
                    break;
                }
            }
        }

        // Method to check ball collision with a brick
        private boolean isBallCollidingWithBrick(int bx, int by, Brick brick) {
            return bx >= brick.x() && bx < brick.x() + 1 &&
                   by >= brick.y() && by < brick.y() + 1;
        }

        // Method to handle bottom crossing
        private void repositionBallAndPaddleAfterLoss() {
            ballX = BOARD_WIDTH / 2; // Place ball at the center
            ballY = PADDLE_Y - 1;    // Place ball just above the paddle
            ballVX = 1;
            ballVY = -1;
            paddleX = (BOARD_WIDTH - PADDLE_WIDTH) / 2; // Place paddle at the center
        }

        // Method to return the current score
        public int getScore() {
            return score;
        }

        // Method to return the number of remaining lives
        public int getLives() {
            return lives;
        }

        // Method to check whether the level is cleared
        public boolean isLevelCleared() {
            return levelCleared;
        }

        // Method to return the number of bricks
        public int getBrickCount() {
            return bricks.size();
        }
    }

    // Enum representing possible paddle moves
    public enum Move {
        LEFT,
        RIGHT,
        NONE;
    }

    // Main method running a no-IO demo
    public static void main(String[] args) {
        // Example demo (no-IO and no-loop)
        Engine engine = new Engine();
        engine.reset();

        // Setup a basic scenario: one brick and ball setup for collision testing
        engine.setBall(5, 4, 0, -1); // Place ball at x=5, y=4 with vx=0 and vy=-1
        engine.addBrick(5, 3, 1);   // Place brick at x=5, y=3 with durability 1
        
        // Execute a tick
        engine.tick(Move.NONE);   // No paddle movement

        // Check the state after the tick: the ball hits the brick,
        // removes the brick, updates score, and sets level cleared state

        // Verify results
        // This verification is normally handled in a separate test class
        // but here is an example usage for demonstration
        // assert(engine.getBrickCount() == 0);
        // assert(engine.getScore() == 100);
        // assert(engine.isLevelCleared() == true);
        // assert(engine.getLives() == 3);

        // Print the state (no-IO test but output for confirmation)
        // System.out.println("Score: " + engine.getScore());
        // System.out.println("Lives: " + engine.getLives());
        // System.out.println("Level Cleared: " + engine.isLevelCleared());
        // System.out.println("Brick Count: " + engine.getBrickCount());
        
    }

    // Nested Brick class for managing individual brick details
    private static class Brick {
        private int x;
        private int y;
        private int durability;

        // Constructor initializing brick position and durability
        public Brick(int x, int y, int durability) {
            this.x = x;
            this.y = y;
            this.durability = durability;
        }

        // Method to return the x-coordinate of the brick
        public int x() {
            return x;
        }

        // Method to return the y-coordinate of the brick
        public int y() {
            return y;
        }

        // Method to return the durability of the brick
        public int durability() {
            return durability;
        }

        // Method called on each collision impacting brick durability
        public void hit() {
            durability = Math.max(0, durability - 1);
        }
    }
}