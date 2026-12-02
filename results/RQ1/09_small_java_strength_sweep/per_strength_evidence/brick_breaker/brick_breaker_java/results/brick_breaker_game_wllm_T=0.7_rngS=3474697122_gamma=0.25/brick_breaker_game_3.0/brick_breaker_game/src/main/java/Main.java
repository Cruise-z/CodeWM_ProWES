
import java.util.List;
import java.util.ArrayList;

public class Main {

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int INITIAL_LIVES = 3;
        private static final int INITIAL_SCORE = 0;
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
            paddleX = BOARD_WIDTH / 2; // Center the paddle initially
            ballX = BOARD_WIDTH / 2; // Place the ball at the center
            ballY = PADDLE_Y - 1;    // Place the ball just above the paddle
            ballVX = 1;
            ballVY = 1;
            score = INITIAL_SCORE;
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
            levelCleared = false;
        }

        public void addBrick(int x, int y, int durability) {
            for (int[] brick : bricks) {
                if (brick[0] == x && brick[1] == y) {
                    // If a brick already exists at this position, we should either replace it or handle the error
                    // Here we replace it with new durability
                    brick[2] = durability;
                    return;
                }
            }
            bricks.add(new int[]{x, y, durability});
        }

        public void tick(Move move) {
            // 1) Paddle Move
            switch (move) {
                case LEFT:
                    paddleX = Math.max(0, paddleX - 1);
                    break;
                case RIGHT:
                    paddleX = Math.min(BOARD_WIDTH - 1, paddleX + 1);
                    break;
                case NONE:
                default:
                    // No movement needed
            }

            // 2) Ball Motion
            ballX += ballVX;
            ballY += ballVY;

            // 3) Bottom Loss Check
            if (ballY >= BOARD_HEIGHT) {
                lives -= 1;
                levelCleared = false;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4) Wall and Paddle Collisions
            handleWallAndPaddle();

            // 5) Brick Collisions and Removal
            boolean brickRemovedInThisTick = false;
            for (int i = 0; i < bricks.size(); ) {
                int[] brick = bricks.get(i);
                if (ballX == brick[0] && ballY == brick[1]) {
                    // Hit the brick
                    brick[2] -= 1;
                    if (brick[2] <= 0) {
                        bricks.remove(i);
                        brickRemovedInThisTick = true;
                    } else {
                        i++;
                    }
                } else {
                    i++;
                }
            }

            // 6) Score Update and Level Clearance
            score += brickRemovedInThisTick ? BRICK_HIT_SCORE : 0;
            levelCleared = brickRemovedInThisTick && bricks.isEmpty();
        }

        private void handleWallAndPaddle() {
            // Check left/right walls
            if (ballX < 0 || ballX >= BOARD_WIDTH) {
                ballVX *= -1;
            }

            // Check top wall
            if (ballY < 0) {
                ballVY *= -1;
            }

            // Check paddle
            if (ballY == PADDLE_Y && ballX >= paddleX && ballX < paddleX + 2) {
                ballVY *= -1;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = BOARD_WIDTH / 2; // Place the ball at the center
            ballY = PADDLE_Y - 1;    // Place the ball just above the paddle
            ballVX = 1;
            ballVY = 1;
            paddleX = BOARD_WIDTH / 2; // Center the paddle initially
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

    public enum Move {
        LEFT,
        RIGHT,
        NONE
    }

    public static void main(String[] args) {
        // Simple demo: brick hit and ball drop
        Engine engine = new Engine();

        // Brick Hit Fixture
        engine.reset();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);

        // Ball Drop Fixture
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Move.NONE);
    }
}