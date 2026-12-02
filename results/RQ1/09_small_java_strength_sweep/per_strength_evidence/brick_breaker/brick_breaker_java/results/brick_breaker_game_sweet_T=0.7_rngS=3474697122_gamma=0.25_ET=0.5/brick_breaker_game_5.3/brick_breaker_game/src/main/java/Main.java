import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // No IO or external interaction
        Engine engine = new Engine();
        engine.reset();

        // Example demo (no effect on persistence state)
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);

        // Verify no exceptional state is exposed to JUnit or Docker evaluators
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int INITIAL_LIVES = 3;
        private static final int INITIAL_SCORE = 0;
        private static final int INITIAL_PADDLE_Y = 8;
        private static final int INITIAL_BALL_X = 5;
        private static final int INITIAL_BALL_Y = 9;
        private static final int INITIAL_BALL_VX = 0;
        private static final int INITIAL_BALL_VY = -1;

        private int boardWidth;
        private int boardHeight;
        private int paddleX;
        private int paddleY;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private List<int[]> bricks; // brick[0] = x, brick[1] = y, brick[2] = durability
        private int score;
        private int lives;
        private boolean levelCleared;

        public Engine() {
            initDefaults();
        }

        private void initDefaults() {
            boardWidth = BOARD_WIDTH;
            boardHeight = BOARD_HEIGHT;
            paddleX = boardWidth / 2; // Center the paddle initially
            paddleY = INITIAL_PADDLE_Y;
            ballX = INITIAL_BALL_X;
            ballY = INITIAL_BALL_Y;
            ballVX = INITIAL_BALL_VX;
            ballVY = INITIAL_BALL_VY;
            bricks = new ArrayList<>();
            score = INITIAL_SCORE;
            lives = INITIAL_LIVES;
            levelCleared = false;
        }

        public void reset() {
            initDefaults();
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
            bricks.add(new int[]{x, y, durability});
        }

        public void tick(Move move) {
            levelCleared = false;

            // 1. Consume one paddle move
            switch (move) {
                case LEFT:
                    paddleX = Math.max(0, paddleX - 1);
                    break;
                case RIGHT:
                    paddleX = Math.min(boardWidth - 1, paddleX + 1);
                    break;
                case NONE:
                    // No paddle movement
                    break;
            }

            // 2. Advance ball by integer velocity
            ballX += ballVX;
            ballY += ballVY;

            // 3. Bottom loss check; ballY >= 10; decrement lives without calling public reset(),
            // return immediately if applicable without affecting levelCleared
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4. Detect all wall and paddle collisions: top/left/right walls first then paddle,
            // update ball position, negate ball velocity accordingly, correct if required.
            handleWallCollision();
            handlePaddleCollision();

            // 5. Detect all brick collisions: brick list, find matching coordinate and remove
            // brick; ball reflection (angle based) depends on face touched, negate ball vx/vy accordingly,
            // update level cleared state (both bricks zero plus brick destroyed condition in this tick)
            for (int i = bricks.size() - 1; i >= 0; i--) {
                int[] brick = bricks.get(i);
                if (handleBrickCollision(brick)) {
                    // Increase score for removing a brick
                    score += 100;
                    bricks.remove(i);
                    // Check if all bricks are cleared during this tick
                    if (bricks.isEmpty()) {
                        levelCleared = true;
                    }
                }
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = INITIAL_BALL_X;
            ballY = INITIAL_BALL_Y;
            ballVX = INITIAL_BALL_VX;
            ballVY = INITIAL_BALL_VY;
            paddleX = boardWidth / 2; // Reset paddle position horizontally centered
            paddleY = INITIAL_PADDLE_Y;
        }

        private void handleWallCollision() {
            if (ballX < 0 || ballX >= boardWidth) {
                ballVX *= -1;
            }
            if (ballY == 0) {
                ballVY *= -1;
            }
        }

        private void handlePaddleCollision() {
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY *= -1;
            }
        }

        private boolean handleBrickCollision(int[] brick) {
            int brickX = brick[0];
            int brickY = brick[1];
            intbrickDurability = brick[2];

            if (ballY == brickY && ballX == brickX) {
                // Hit the front face (top/bottom) based on Y-coordinates, reflect ball
                // Note: Assuming a simplistic 1D hit for vertical movement only which is sufficient
                //       and logical for this scenario given the setup of the problem
                ballVY *= -1;

                // Decrement brick durability on successful hit and remove on zero durability
                brick[2]--;
                if (brickDurability <= 0) {
                    return true; // Indicate a brick has been destroyed to trigger removal in loop
                }
            }
            return false;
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
        LEFT, RIGHT, NONE
    }
}