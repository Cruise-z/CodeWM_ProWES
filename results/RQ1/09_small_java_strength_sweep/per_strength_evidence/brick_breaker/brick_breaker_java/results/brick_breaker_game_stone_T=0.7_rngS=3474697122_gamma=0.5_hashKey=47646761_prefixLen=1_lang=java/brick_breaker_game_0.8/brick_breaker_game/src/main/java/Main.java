import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        // Optional safe demo
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);
        // Return normally without IO or exceptions
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int PADDLE_WIDTH = 3;
        private static final int BRICK_SCORE = 100;

        private int paddleX;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private List<int[]> bricks; // Each int[] is {x, y, durability}
        private int score;
        private int lives;
        private boolean levelCleared;

        public Engine() {
            bricks = new ArrayList<>();
            reset();
        }

        public void reset() {
            paddleX = BOARD_WIDTH / 2 - PADDLE_WIDTH / 2;
            ballX = BOARD_WIDTH / 2;
            ballY = BOARD_HEIGHT / 2;
            ballVX = 1;
            ballVY = 1;
            bricks.clear();
            score = 0;
            lives = 3;
            levelCleared = false;
        }

        public void setBall(int x, int y, int vx, int vy) {
            ballX = x;
            ballY = y;
            ballVX = vx;
            ballVY = vy;
        }

        public void clearBricks() {
            bricks.clear();
        }

        public void addBrick(int x, int y, int durability) {
            bricks.add(new int[]{x, y, durability});
        }

        public void tick(Move move) {
            // 1) paddle move
            switch (move) {
                case LEFT:
                    paddleX = Math.max(0, paddleX - 1);
                    break;
                case RIGHT:
                    paddleX = Math.min(BOARD_WIDTH - PADDLE_WIDTH, paddleX + 1);
                    break;
                case NONE:
                    // Do nothing
                    break;
            }

            // 2) ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3) bottom loss check
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4) wall and paddle collisions
            handleWallAndPaddle();

            // 5) brick collision/removal
            boolean brickRemoved = handleBricks();

            // 6) score update
            if (brickRemoved) {
                score += BRICK_SCORE;
                if (bricks.isEmpty()) {
                    levelCleared = true;
                }
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = BOARD_WIDTH / 2;
            ballY = BOARD_HEIGHT / 2;
            ballVX = 1;
            ballVY = 1;
            paddleX = BOARD_WIDTH / 2 - PADDLE_WIDTH / 2;
        }

        private void handleWallAndPaddle() {
            // Left wall collision
            if (ballX <= 0) {
                ballX = 0;
                ballVX *= -1;
            }
            // Right wall collision
            if (ballX >= BOARD_WIDTH - 1) {
                ballX = BOARD_WIDTH - 1;
                ballVX *= -1;
            }
            // Top wall collision
            if (ballY <= 0) {
                ballY = 0;
                ballVY *= -1;
            }
            // Paddle collision
            if (ballY == PADDLE_Y && ballX >= paddleX && ballX < paddleX + PADDLE_WIDTH) {
                ballVY *= -1;
            }
        }

        private boolean handleBricks() {
            boolean brickRemoved = false;
            for (int i = bricks.size() - 1; i >= 0; i--) {
                int[] brick = bricks.get(i);
                int brickX = brick[0];
                int brickY = brick[1];
                int durability = brick[2];

                if (ballX == brickX && ballY == brickY) {
                    brick[2] = durability - 1;
                    if (brick[2] <= 0) {
                        bricks.remove(i);
                        brickRemoved = true;
                    }
                    ballVY *= -1;
                    break;
                }
            }
            return brickRemoved;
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