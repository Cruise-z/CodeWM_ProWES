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
            // Advance one tick of the game
            movePaddle(move);
            moveBall();
            checkBottomCrossing();
            if (ballY >= 0) {
                checkCollisions();
            }
        }

        private void movePaddle(Move move) {
            // Move the paddle left or right within bounds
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
                    throw new IllegalArgumentException("Unknown move");
            }
        }

        private void moveBall() {
            // Move the ball according to its current velocity
            ballX += ballVX;
            ballY += ballVY;

            // Handle horizontal wall collision
            if (ballX < 0 || ballX >= boardWidth) {
                ballVX = -ballVX;
                ballX = (ballX < 0) ? 0 : boardWidth - 1;
            }

            // Handle top wall collision
            if (ballY < 0) {
                ballVY = -ballVY;
                ballY = 0;
            }
        }

        private void checkBottomCrossing() {
            // Check if ball has gone past the bottom edge
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
            }
        }

        private void checkCollisions() {
            // Check for collision with bricks, paddle, and walls
            levelCleared = false;
            if (!bricks.isEmpty()) {
                int[] brickToHit = bricks.stream()
                        .filter(b -> b[0] == ballX && b[1] == ballY)
                        .findFirst()
                        .orElse(null);

                if (brickToHit != null) {
                    brickToHit[2]--;
                    if (brickToHit[2] == 0) {
                        bricks.remove(brickToHit);
                    }
                    ballVY = -ballVY;
                    score += 100;
                    if (bricks.isEmpty()) {
                        levelCleared = true;
                    }
                }
            }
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
            // Return whether the level is cleared
            return levelCleared;
        }

        public int getBrickCount() {
            // Return the current number of bricks
            return bricks.size();
        }

    }

    public static enum Move {
        LEFT, RIGHT, NONE
    }

    public static void main(String[] args) {
        // Start a safe, no-IO demo and return
        Engine engine = new Engine();
        engine.reset();
        engine.setBall(5, 4, 0, -1);
        engine.addBrick(5, 3, 1);
        engine.tick(Move.NONE);  // Expected result: levelCleared is true

        engine.reset();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Move.NONE);  // Expected result: lives decreased to 2
    }
}