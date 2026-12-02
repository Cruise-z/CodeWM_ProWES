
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
                    // No movement
            }

            // 2) Ball Motion
            ballX += ballVX;
            ballY += ballVY;

            // 3) Bottom Loss Check
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                levelCleared = false;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4) Wall and Paddle Collisions
            handleWallCollision();
            handlePaddleCollision();

            // 5) Brick Collision / Removal
            boolean brickRemovedInThisTick = handleBrickCollision();

            // 6) Score Update & Level Clear Detection
            if (brickRemovedInThisTick && bricks.isEmpty()) {
                levelCleared = true;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = BOARD_WIDTH / 2; // Place the ball at the center
            ballY = PADDLE_Y - 1;    // Place the ball just above the paddle
            ballVX = 1;
            ballVY = 1;
            paddleX = BOARD_WIDTH / 2; // Center the paddle initially
        }

        private void handleWallCollision() {
            // Left and Right Walls
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX *= -1;
            }

            // Top Wall
            if (ballY <= 0) {
                ballVY *= -1;
            }
        }

        private void handlePaddleCollision() {
            if (ballY == PADDLE_Y && Math.abs(ballX - paddleX) <= 1) {
                // Simple bounce logic for now
                ballVY *= -1;
            }
        }

        private boolean handleBrickCollision() {
            boolean brickRemovedInThisTick = false;
            for (int i = 0; i < bricks.size(); ) {
                int[] brick = bricks.get(i);
                if (ballX == brick[0] && ballY == brick[1]) {
                    // Simple brick destruction logic for now
                    // Reduce brick durability
                    brick[2]--;
                    // If durability is zero or less, remove the brick
                    if (brick[2] <= 0) {
                        bricks.remove(i);
                        score += BRICK_HIT_SCORE;
                        brickRemovedInThisTick = true;
                    } else {
                        i++;
                    }
                } else {
                    i++;
                }
            }
            return brickRemovedInThisTick;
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

    public static enum Move {
        LEFT, RIGHT, NONE
    }

    public static void main(String[] args) {
        // Safe, no-IO demo
        Engine engine = new Engine();
        engine.reset();

        // Example tick with a move
        engine.tick(Move.RIGHT);

        // Example of adding a brick and hitting it
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE); // This tick should score 100 points and clear the level

        // Example of dropping the ball
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Move.NONE); // This tick should drop the ball and reduce lives by 1
    }
}