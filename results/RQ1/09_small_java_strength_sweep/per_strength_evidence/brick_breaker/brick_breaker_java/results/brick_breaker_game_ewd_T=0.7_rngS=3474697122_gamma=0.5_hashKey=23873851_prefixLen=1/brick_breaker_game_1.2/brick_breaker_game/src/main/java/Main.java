import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Safe, no-IO demo
        Engine engine = new Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 4, 0, -1);
        engine.addBrick(5, 3, 1);
        engine.tick(Move.NONE);
        // No further actions to demonstrate the engine state after one tick
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int INITIAL_LIVES = 3;
        private static final int BRICK_HIT_SCORE = 100;

        private int paddleX;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private int score;
        private int lives;
        private boolean levelCleared;
        private List<int[]> bricks;

        public Engine() {
            reset();
        }

        public void reset() {
            paddleX = BOARD_WIDTH / 2;
            ballX = BOARD_WIDTH / 2;
            ballY = BOARD_HEIGHT - 2;
            ballVX = 0;
            ballVY = -1;
            score = 0;
            lives = INITIAL_LIVES;
            levelCleared = false;
            bricks = new ArrayList<>();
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
            // 1. Paddle move
            switch (move) {
                case LEFT:
                    if (paddleX > 0) {
                        paddleX--;
                    }
                    break;
                case RIGHT:
                    if (paddleX < BOARD_WIDTH - 1) {
                        paddleX++;
                    }
                    break;
                case NONE:
                    // No movement
                    break;
            }

            // 2. Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3. Bottom loss check
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return; // Do not proceed further if the ball crosses the bottom boundary
            }

            // 4. Wall and paddle collisions
            handleWallAndPaddle();

            // 5. Brick collision/removal
            boolean brickRemoved = handleBricks();

            // 6. Score update
            if (brickRemoved) {
                score += BRICK_HIT_SCORE;
                if (bricks.isEmpty()) {
                    levelCleared = true;
                }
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

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball to a safe default position
            ballX = BOARD_WIDTH / 2;
            ballY = BOARD_HEIGHT - 2;
            ballVX = 0;
            ballVY = -1;
            // Reset level cleared state
            levelCleared = false;
        }

        private void handleWallAndPaddle() {
            // Left wall collision
            if (ballX < 0) {
                ballX = 0;
                ballVX = -ballVX;
            }

            // Right wall collision
            if (ballX >= BOARD_WIDTH) {
                ballX = BOARD_WIDTH - 1;
                ballVX = -ballVX;
            }

            // Top wall collision
            if (ballY < 0) {
                ballY = 0;
                ballVY = -ballVY;
            }

            // Paddle collision
            if (ballY == PADDLE_Y && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY = -ballVY;
            }
        }

        private boolean handleBricks() {
            boolean brickRemoved = false;
            List<int[]> bricksToRemove = new ArrayList<>();

            for (int[] brick : bricks) {
                int brickX = brick[0];
                int brickY = brick[1];
                int durability = brick[2];

                if (ballX == brickX && ballY == brickY) {
                    durability--;
                    if (durability <= 0) {
                        bricksToRemove.add(brick);
                        brickRemoved = true;
                    } else {
                        brick[2] = durability;
                    }
                    ballVY = -ballVY; // Reverse ball direction upon hitting brick
                    break;
                }
            }

            bricks.removeAll(bricksToRemove);
            return brickRemoved;
        }
    }

    public enum Move {
        LEFT,
        RIGHT,
        NONE
    }
}