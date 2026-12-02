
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
                    // If a brick already exists at this position, we should either replace it or handle the exception.
                    // Currently, we replace it.
                    brick[2] = durability;
                    return;
                }
            }
            bricks.add(new int[]{x, y, durability});
        }

        public void tick(Move move) {
            // 1) Handle paddle move
            switch (move) {
                case LEFT:
                    paddleX = Math.max(0, paddleX - 1);
                    break;
                case RIGHT:
                    paddleX = Math.min(BOARD_WIDTH - 1, paddleX + 1);
                    break;
                case NONE:
                    // No movement needed
                    break;
            }

            // 2) Advance ball position
            ballX += ballVX;
            ballY += ballVY;

            // 3) Check ball against bottom boundary
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4) Handle ball against left/right/top boundaries and paddle
            handleWallAndPaddle();

            // 5) Handle ball against bricks
            boolean brickRemoved = handleBricks();

            // 6) Update score and level cleared state
            if (brickRemoved) {
                levelCleared = bricks.isEmpty();
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = BOARD_WIDTH / 2; // Place the ball at the center
            ballY = PADDLE_Y - 1;    // Place the ball just above the paddle
            ballVX = 1;
            ballVY = 1;
            paddleX = BOARD_WIDTH / 2; // Reset paddle position
        }

        private void handleWallAndPaddle() {
            // Check left/right boundaries
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX *= -1;
            }

            // Check top boundary
            if (ballY <= 0) {
                ballVY *= -1;
            }

            // Check collision with paddle
            if (ballY == PADDLE_Y && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY *= -1;
            }
        }

        private boolean handleBricks() {
            boolean brickRemoved = false;
            for (int i = 0; i < bricks.size(); ) {
                int[] brick = bricks.get(i);
                if (ballX == brick[0] && ballY == brick[1]) {
                    // Decrement brick durability
                    brick[2]--;
                    // Check if brick has been destroyed
                    if (brick[2] <= 0) {
                        bricks.remove(i);
                        score += BRICK_HIT_SCORE;
                        brickRemoved = true;
                    } else {
                        ++i; // move to the next brick if this one is not destroyed
                    }
                } else {
                    ++i; // move to the next brick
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

    public static enum Move {
        LEFT,
        RIGHT,
        NONE
    }

    public static void main(String[] args) {
        // No IO or external interaction here, safe demo
        Engine engine = new Engine();
        engine.reset();

        // Example demo: one tick brick hit scenario
        engine.addBrick(5, 3, 1); // Place brick at (5, 3)
        engine.setBall(5, 4, 0, -1); // Place ball at (5, 4), moving upwards
        engine.tick(Move.NONE); // No paddle movement

        // Example demo: one tick ball drop scenario
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1); // Place ball at (5, 9), moving downwards
        engine.tick(Move.NONE); // No paddle movement

        // Main does not output anything, it just returns normally without exceptions
    }
}