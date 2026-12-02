import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Create an instance of Engine and run a safe, no-IO demo.
        Engine engine = new Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 4, 0, -1);
        engine.addBrick(5, 3, 1);
        engine.tick(Move.NONE);
        // Expected: Score should be 100, lives 3, level cleared, brick count 0.
        // This is just a demonstration and does not affect test cases.
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int INITIAL_LIVES = 3;
        private static final int BRICK_POINTS = 100;

        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private int paddleX;
        private List<int[]> bricks;
        private int score;
        private int lives;
        private boolean levelCleared;

        public Engine() {
            reset();
        }

        public void reset() {
            paddleX = BOARD_WIDTH / 2;
            ballX = BOARD_WIDTH / 2;
            ballY = BOARD_HEIGHT / 2;
            ballVX = 1;
            ballVY = 1;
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
            for (int i = 0; i < durability; i++) {
                bricks.add(new int[]{x, y});
            }
        }

        public void tick(Move move) {
            // 1. Move paddle
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            } else if (move == Move.RIGHT && paddleX < BOARD_WIDTH - 1) {
                paddleX++;
            }

            // 2. Move ball
            ballX += ballVX;
            ballY += ballVY;

            // 3. Check if ball hits bottom, decrement lives
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4. Handle wall and paddle collisions
            handleWallAndPaddle();

            // 5. Handle brick collisions
            boolean brickRemoved = handleBricks();

            // 6. Update score, check if level cleared
            if (brickRemoved && bricks.isEmpty()) {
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
            // Handle left and right walls
            if (ballX < 0) {
                ballX = 0;
                ballVX *= -1;
            }
            if (ballX >= BOARD_WIDTH) {
                ballX = BOARD_WIDTH - 1;
                ballVX *= -1;
            }

            // Handle top wall
            if (ballY <= 0) {
                ballY = 0;
                ballVY *= -1;
            }

            // Handle paddle
            if (ballY == PADDLE_Y && Math.abs(ballX - paddleX) <= 1) {
                ballVY *= -1;
            }
        }

        private boolean handleBricks() {
            boolean brickRemoved = false;
            for (int i = bricks.size() - 1; i >= 0; i--) {
                int[] brick = bricks.get(i);
                if (ballX == brick[0] && ballY == brick[1]) {
                    bricks.remove(i);
                    score += BRICK_POINTS;
                    brickRemoved = true;
                }
            }
            return brickRemoved;
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = BOARD_WIDTH / 2;
            ballY = BOARD_HEIGHT / 2;
            ballVX = 1;
            ballVY = 1;
            paddleX = BOARD_WIDTH / 2;
            levelCleared = false;
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}