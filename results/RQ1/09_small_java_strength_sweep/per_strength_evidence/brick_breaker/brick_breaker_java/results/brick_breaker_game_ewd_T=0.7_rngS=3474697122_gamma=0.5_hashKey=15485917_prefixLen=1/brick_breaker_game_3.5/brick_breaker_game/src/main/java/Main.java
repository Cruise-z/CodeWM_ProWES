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
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }
            handleCollisions();
            levelCleared = bricks.isEmpty() && levelCleared;
        }

        private void movePaddle(Move move) {
            // Move the paddle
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
            // Move the ball according to its current velocity
            ballX += ballVX;
            ballY += ballVY;

            // Handle ball collisions with walls
            if (ballX < 0 || ballX >= boardWidth) {
                ballVX *= -1;
                ballX = ballX < 0 ? 0 : boardWidth - 1;
            }
            if (ballY < 0) {
                ballVY *= -1;
                ballY = 0;
            }
        }

        private void handleCollisions() {
            // Handle collisions with bricks and paddle
            levelCleared = false; // Reset level cleared flag each tick
            if (!bricks.isEmpty()) {
                int brickX = -1;
                int brickY = -1;
                int brickIndex = -1;
                int brickDurability = 0;

                for (int i = 0; i < bricks.size(); i++) {
                    brickX = bricks.get(i)[0];
                    brickY = bricks.get(i)[1];
                    brickDurability = bricks.get(i)[2];

                    if (ballX >= brickX && ballX <= brickX + 1 &&
                            ballY >= brickY && ballY <= brickY + 1) {
                        brickIndex = i;
                        bricks.get(brickIndex)[2] -= 1;
                        score += 100;
                        ballVY *= -1;
                        break;
                    }
                }

                if (brickIndex != -1 && bricks.get(brickIndex)[2] == 0) {
                    bricks.remove(brickIndex);
                    levelCleared = bricks.isEmpty();
                }
            }

            // Handle collisions with paddle
            if (ballY >= paddleY) {
                if (ballX >= paddleX && ballX <= paddleX + 1 &&
                    ballY >= paddleY && ballY <= paddleY + 1) {
                        ballVY *= -1;
                }
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball and paddle after a loss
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
            return bricks.isEmpty() && levelCleared;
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
        // Start a safe, no-IO demo and returns normally without exceptions
        Engine engine = new Engine();
        engine.reset();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE); // Ball hits brick, score = 100, lives = 3, levelCleared = true
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Move.NONE); // Ball falls off bottom, lives = 2, score = 0, levelCleared = false
        System.out.println("Main returns normally without exception.");
    }
}