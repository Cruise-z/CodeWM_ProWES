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
            ballY = BOARD_HEIGHT / 3;
            ballVX = 0;
            ballVY = 1;
            bricks = new ArrayList<>();
            score = 0;
            lives = 3;
            levelCleared = false;
        }

        public void setBall(int x, int y, int vx, int vy) {
            if (isValidPosition(x, y)) {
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
            if (isValidPosition(x, y) && durability > 0) {
                bricks.add(new int[]{x, y, durability});
            }
        }

        public void tick(Move move) {
            // 1) Paddle move
            movePaddle(move);

            // 2) Ball motion
            moveBall();

            // 3) Bottom loss check
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4) Handle wall and paddle collisions
            handleWallAndPaddle();

            // 5) Handle brick collisions
            handleBricks();
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < BOARD_WIDTH && y >= 0 && y < BOARD_HEIGHT;
        }

        private void movePaddle(Move move) {
            switch (move) {
                case LEFT:
                    if (paddleX > 0) {
                        paddleX--;
                    }
                    break;
                case RIGHT:
                    if (paddleX < BOARD_WIDTH - PADDLE_WIDTH) {
                        paddleX++;
                    }
                    break;
                case NONE:
                    break;
            }
        }

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;
            if (!isValidPosition(ballX, ballY)) {
                repositionBallAndPaddleAfterLoss();
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            paddleX = BOARD_WIDTH / 2 - PADDLE_WIDTH / 2;
            ballX = BOARD_WIDTH / 2;
            ballY = BOARD_HEIGHT / 3;
            ballVX = 0;
            ballVY = 1;
            // Do not alter other states here
        }

        private void handleWallAndPaddle() {
            // Handle left wall
            if (ballX < 0) {
                ballVX = -ballVX;
            }

            // Handle right wall
            if (ballX >= BOARD_WIDTH) {
                ballVX = -ballVX;
            }

            // Handle top wall
            if (ballY < 0) {
                ballVY = -ballVY;
            }

            // Handle paddle collision
            if (ballX >= paddleX && ballX < paddleX + PADDLE_WIDTH && ballY == PADDLE_Y) {
                ballVY = -ballVY;
            }
        }

        private void handleBricks() {
            List<int[]> bricksToKeep = new ArrayList<>();
            levelCleared = false;

            for (int[] brick : bricks) {
                int bx = brick[0];
                int by = brick[1];
                int durability = brick[2];

                if (ballX == bx && ballY == by) {
                    durability--;
                    score += SCORE_INCREMENT;
                    if (durability <= 0) {
                        continue;
                    }
                }
                bricksToKeep.add(new int[]{bx, by, durability});
            }

            bricks = bricksToKeep;
            if (bricks.isEmpty()) {
                levelCleared = true;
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