import java.util.ArrayList;
import java.util.List;

public class Main {

    public static class Engine {
        private int boardWidth = 10;
        private int boardHeight = 10;
        private int paddleX = 4;
        private int paddleY = 8;
        private int ballX = 4;
        private int ballY = 4;
        private int ballVX = 0;
        private int ballVY = 0;
        private List<int[]> bricks = new ArrayList<>();
        private int score = 0;
        private int lives = 3;
        private boolean levelCleared = false;

        public Engine() {
            // Constructor initializes the game engine with default values
        }

        public void reset() {
            // Initialize a new game
            paddleX = 4;
            ballX = 4;
            ballY = 4;
            ballVX = 0;
            ballVY = 0;
            bricks.clear();
            score = 0;
            lives = 3;
            levelCleared = false;
        }

        public void setBall(int x, int y, int vx, int vy) {
            // Set ball position and velocity
            ballX = x;
            ballY = y;
            ballVX = vx;
            ballVY = vy;
        }

        public void clearBricks() {
            // Remove all bricks
            bricks.clear();
        }

        public void addBrick(int x, int y, int durability) {
            // Add a brick at the specified position with durability
            bricks.add(new int[]{x, y, durability});
        }

        public void tick(Move move) {
            // Perform one discrete tick
            movePaddle(move);
            moveBall();
            checkBottomCrossing();
            handleWallAndPaddleCollisions();
            handleBricks();
        }

        private void movePaddle(Move move) {
            // Move the paddle based on user input
            switch (move) {
                case LEFT:
                    if (paddleX > 0) {
                        paddleX--;
                    }
                    break;
                case RIGHT:
                    if (paddleX < boardWidth - 1) {
                        paddleX++;
                    }
                    break;
                case NONE:
                    // Do nothing
                    break;
            }
        }

        private void moveBall() {
            // Advance the ball's position
            ballX += ballVX;
            ballY += ballVY;
        }

        private void checkBottomCrossing() {
            // Check if the ball crosses the bottom boundary
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
            }
        }

        private void handleWallAndPaddleCollisions() {
            // Handle collisions with walls and paddle
            if (ballX <= 0 || ballX >= boardWidth - 1) {
                ballVX *= -1;
            }
            if (ballY <= 0) {
                ballVY *= -1;
            }
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY *= -1;
            }
        }

        private void handleBricks() {
            // Handle collisions with bricks
            boolean brickRemoved = false;
            for (int i = 0; i < bricks.size(); i++) {
                int[] brick = bricks.get(i);
                int brickX = brick[0];
                int brickY = brick[1];
                int brickDurability = brick[2];

                if (ballX >= brickX && ballX <= brickX + 1 && ballY >= brickY && ballY <= brickY + 1) {
                    brickDurability--;
                    if (brickDurability <= 0) {
                        bricks.remove(i);
                        i--; // Adjust index after removal
                        brickRemoved = true;
                        score += 100;
                    } else {
                        brick[2] = brickDurability;
                    }
                    ballVY *= -1;
                    break;
                }
            }
            levelCleared = brickRemoved && bricks.isEmpty();
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition the ball and paddle to a safe state
            ballX = 4;
            ballY = 4;
            ballVX = 0;
            ballVY = 0;
        }

        public int getScore() {
            // Return the current score
            return score;
        }

        public int getLives() {
            // Return the remaining lives
            return lives;
        }

        public boolean isLevelCleared() {
            // Return true if the level is cleared
            return levelCleared;
        }

        public int getBrickCount() {
            // Return the current number of bricks
            return bricks.size();
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }

    public static void main(String[] args) {
        // Start a safe, no-IO demo and return normally without exceptions
        Engine engine = new Engine();
        engine.reset();
        engine.setBall(5, 4, 0, -1);
        engine.addBrick(5, 3, 1);
        engine.tick(Move.NONE);

        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Move.NONE);
    }
}