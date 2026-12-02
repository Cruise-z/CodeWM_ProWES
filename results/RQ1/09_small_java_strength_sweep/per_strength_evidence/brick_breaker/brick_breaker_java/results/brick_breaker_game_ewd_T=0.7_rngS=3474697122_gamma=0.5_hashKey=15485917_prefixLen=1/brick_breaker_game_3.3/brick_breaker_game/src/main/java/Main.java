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
            // Removes all bricks from the board
            bricks.clear();
        }

        public void addBrick(int x, int y, int durability) {
            // Adds a brick at specified coordinates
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
            // Advance ball according to velocity and update coordinates
            ballX += ballVX;
            ballY += ballVY;
        }

        private void checkBottomLoss() {
            // Check if ball crosses the bottom boundary and handle life loss
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
            }
        }

        private void handleWallAndPaddleCollisions() {
            // Handle collisions with walls
            if (ballX <= 0 || ballX >= boardWidth - 1) {
                ballVX *= -1;
            }
            if (ballY <= 0) {
                ballVY *= -1;
            }
            // Handle collisions with paddle
            if (ballY == paddleY && Math.abs(ballX - paddleX) <= 1) {
                ballVY *= -1;
            }
        }

        private void handleBrickCollisions() {
            // Handle collisions with bricks and update brick durability and score
            levelCleared = false;
            int bricksRemoved = 0;
            for (int i = bricks.size() - 1; i >= 0; i--) {
                int[] brick = bricks.get(i);
                int bx = brick[0];
                int by = brick[1];
                int bd = brick[2];

                if (ballX >= bx && ballX <= bx + 1 && ballY >= by && ballY <= by + 1) {
                    ballVY *= -1;
                    bricksRemoved++;
                    if (--bricks.get(i)[2] <= 0) {
                        bricks.remove(i);
                    }
                }
            }
            if (bricksRemoved > 0 && bricks.isEmpty()) {
                levelCleared = true;
            }
        }

        private void updateScoreAndLevelStatus() {
            // Update score based on number of bricks removed
            if (!bricks.isEmpty() && !levelCleared) {
                score += bricksRemoved * 100;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball and paddle to a safe state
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
        // Start a safe, no-IO demo and return normally
        Engine engine = new Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);
        System.out.println("Score: " + engine.getScore());
        System.out.println("Lives: " + engine.getLives());
        System.out.println("Level Cleared: " + engine.isLevelCleared());
        System.out.println("Brick Count: " + engine.getBrickCount());
    }
}