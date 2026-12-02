import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Safe, no-IO demo
        Engine engine = new Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);
        // No further actions or outputs in the demo
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int PADDLE_WIDTH = 3;

        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private int paddleX;
        private List<int[]> bricks; // Each brick is represented as [x, y, durability]
        private int score;
        private int lives;
        private boolean levelCleared;

        public Engine() {
            reset();
        }

        public void reset() {
            ballX = BOARD_WIDTH / 2;
            ballY = BOARD_HEIGHT / 2;
            ballVX = 1;
            ballVY = 1;
            paddleX = (BOARD_WIDTH - PADDLE_WIDTH) / 2;
            bricks = new ArrayList<>();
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
            // 1) Paddle move
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            } else if (move == Move.RIGHT && paddleX < BOARD_WIDTH - PADDLE_WIDTH) {
                paddleX++;
            }

            // 2) Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3) Bottom loss check
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                if (lives <= 0) {
                    reset();
                } else {
                    repositionBallAndPaddleAfterLoss();
                }
                return;
            }

            // 4) Wall and paddle collisions
            handleWallAndPaddle();

            // 5) Brick collision/removal
            handleBricks();

            // 6) Score update and level cleared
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

        private void handleWallAndPaddle() {
            // Handle top, left, right walls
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

            // Handle paddle collision
            if (ballY == PADDLE_Y && ballX >= paddleX && ballX < paddleX + PADDLE_WIDTH) {
                ballVY *= -1;
            }
        }

        private void handleBricks() {
            for (int i = 0; i < bricks.size(); i++) {
                int[] brick = bricks.get(i);
                int brickX = brick[0];
                int brickY = brick[1];
                int brickDurability = brick[2];

                if (ballX == brickX && ballY == brickY) {
                    brickDurability--;
                    if (brickDurability <= 0) {
                        bricks.remove(i);
                        i--;
                        score += 100;
                        levelCleared = bricks.isEmpty();
                    } else {
                        bricks.set(i, new int[]{brickX, brickY, brickDurability});
                    }
                    ballVY *= -1;
                    break;
                }
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = BOARD_WIDTH / 2;
            ballY = BOARD_HEIGHT - 2;
            ballVX = 1;
            ballVY = 1;
            paddleX = (BOARD_WIDTH - PADDLE_WIDTH) / 2;
        }
    }

    public enum Move {
        LEFT,
        RIGHT,
        NONE
    }
}