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
            // Constructor initializes the engine
        }

        public void reset() {
            // Initialize a new game
            ballX = 4;
            ballY = 4;
            ballVX = 0;
            ballVY = 0;
            paddleX = 4;
            paddleY = 8;
            bricks.clear();
            score = 0;
            lives = 3;
            levelCleared = false;
        }

        public void setBall(int x, int y, int vx, int vy) {
            // Deterministically set ball position and velocity
            ballX = x;
            ballY = y;
            ballVX = vx;
            ballVY = vy;
        }

        public void clearBricks() {
            // Clear all bricks from the board
            bricks.clear();
        }

        public void addBrick(int x, int y, int durability) {
            // Add a brick at specified coordinates
            if (durability > 0) {
                bricks.add(new int[]{x, y, durability});
            }
        }

        public void tick(Move move) {
            // Perform a single tick of the game
            movePaddle(move);
            moveBall();
            checkBottomLoss();
            handleWallAndPaddleCollisions();
            handleBrickCollisions();
            updateScoreAndLevelStatus();
        }

        private void movePaddle(Move move) {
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
                default:
                    throw new IllegalArgumentException("Unknown move type");
            }
        }

        private void moveBall() {
            // Move the ball according to its velocity
            ballX += ballVX;
            ballY += ballVY;
        }

        private void checkBottomLoss() {
            // Check if ball crosses the bottom boundary
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
            }
        }

        private void handleWallAndPaddleCollisions() {
            // Handle collisions with walls
            if (ballX <= 0 || ballX >= boardWidth) {
                ballVX = -ballVX;
            }
            if (ballY <= 0) {
                ballVY = -ballVY;
            }
            // Handle collisions with paddle
            if (ballY == boardHeight - 1 && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY = -ballVY;
            }
        }

        private void handleBrickCollisions() {
            // Handle collisions with bricks and update score
            levelCleared = false;
            for (int i = bricks.size() - 1; i >= 0; i--) {
                int[] brick = bricks.get(i);
                int brickX = brick[0];
                int brickY = brick[1];
                int brickDurability = brick[2];
                if (ballX >= brickX && ballX <= brickX + 0 &&
                    ballY >= brickY && ballY <= brickY + 0) {
                    brickDurability--;
                    if (brickDurability == 0) {
                        bricks.remove(i);
                        score += 100;
                    } else {
                        brick[2] = brickDurability;
                    }
                    ballVX = -ballVX;
                    ballVY = -ballVY;
                    levelCleared = bricks.isEmpty();
                    return;
                }
            }
        }

        private void updateScoreAndLevelStatus() {
            // Update the score and level completion status
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition the ball and paddle after a loss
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
            // Return whether the level is cleared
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
        // Safe, no-IO demo
        Engine engine = new Engine();
        engine.reset();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);
        System.out.println("Score: " + engine.getScore());
        System.out.println("Lives: " + engine.getLives());
        System.out.println("Is Level Cleared: " + engine.isLevelCleared());
        System.out.println("Brick Count: " + engine.getBrickCount());
    }
}