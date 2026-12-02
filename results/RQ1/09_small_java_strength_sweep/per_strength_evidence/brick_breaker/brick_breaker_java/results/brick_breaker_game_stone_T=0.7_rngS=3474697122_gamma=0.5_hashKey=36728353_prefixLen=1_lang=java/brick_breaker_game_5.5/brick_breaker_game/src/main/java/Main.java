import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();

        // Run a simple demo without input/output
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int PADDLE_WIDTH = 3;
        private static final int SCORE_INCREMENT = 100;

        private int paddleX;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private List<int[]> bricks; // Each brick is represented as [x, y, durability]
        private int score;
        private int lives;
        private boolean levelCleared;

        public Engine() {
            reset();
        }

        public void reset() {
            paddleX = BOARD_WIDTH / 2 - PADDLE_WIDTH / 2;
            ballX = BOARD_WIDTH / 2;
            ballY = BOARD_HEIGHT / 2;
            ballVX = 0;
            ballVY = 0;
            bricks = new ArrayList<>();
            score = 0;
            lives = 3;
            levelCleared = false;
        }

        public void setBall(int x, int y, int vx, int vy) {
            if (x >= 0 && x < BOARD_WIDTH && y >= 0 && y < BOARD_HEIGHT) {
                ballX = x;
                ballY = y;
            }
            ballVX = vx;
            ballVY = vy;
        }

        public void clearBricks() {
            bricks.clear();
        }

        public void addBrick(int x, int y, int durability) {
            if (x >= 0 && x < BOARD_WIDTH && y >= 0 && y < BOARD_HEIGHT && durability > 0) {
                bricks.add(new int[]{x, y, durability});
            }
        }

        public void tick(Move move) {
            // 1. Paddle move
            handlePaddleMove(move);

            // 2. Ball motion
            moveBall();

            // 3. Bottom loss check
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4. Wall, top, and paddle collisions
            handleWallAndPaddle();

            // 5. Brick collisions
            if (handleBrickCollisions()) {
                levelCleared = isLevelCleared();
            }

            // 6. Score update
            if (levelCleared) {
                clearBricks();
            }
        }

        private void handlePaddleMove(Move move) {
            switch (move) {
                case LEFT:
                    if (paddleX > 0) {
                        paddleX -= 1;
                    }
                    break;
                case RIGHT:
                    if (paddleX < BOARD_WIDTH - PADDLE_WIDTH) {
                        paddleX += 1;
                    }
                    break;
            }
        }

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;

            // Ensure ball does not go beyond vertical and lateral edges except bottom
            if (ballX < 0) {
                ballX = 0;
                ballVX *= -1;
            } else if (ballX >= BOARD_WIDTH) {
                ballX = BOARD_WIDTH - 1;
                ballVX *= -1;
            }

            if (ballY < 0) {
                ballY = 0;
                ballVY *= -1;
            }
            // Ball falls below board does not cause reflection but life loss handled in tick
        }

        private void handleWallAndPaddle() {
            // Top collision
            if (ballY == 0) {
                ballVY *= -1;
            }

            // Paddle collision
            if (ballY == PADDLE_Y && ballX >= paddleX && ballX < paddleX + PADDLE_WIDTH) {
                ballVY *= -1;
            }
        }

        private boolean handleBrickCollisions() {
            boolean removed = false;
            for (int i = bricks.size() - 1; i >= 0; i--) {
                int[] brick = bricks.get(i);
                int bx = brick[0];
                int by = brick[1];

                // Collision detection
                if (ballX == bx && ballY == by) {
                    score += SCORE_INCREMENT;
                    removed = true;
                    if (--brick[2] <= 0) {
                        bricks.remove(i); // Remove the brick if durability drops below zero
                    }
                }
            }
            return removed;
        }

        private boolean isLevelCleared() {
            return bricks.isEmpty() && levelCleared;
        }

        private void repositionBallAndPaddleAfterLoss() {
            resetBallAndPaddle();
        }

        private void resetBallAndPaddle() {
            paddleX = BOARD_WIDTH / 2 - PADDLE_WIDTH / 2;
            ballX = BOARD_WIDTH / 2;
            ballY = BOARD_HEIGHT / 3;
            ballVX = 0;
            ballVY = 0;
            if (lives <= 0) {
                reset();
            }
        }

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
            return bricks.size();
        }
    }
}