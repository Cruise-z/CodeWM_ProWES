import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Start a safe, no-IO demo and return normally without exceptions
        Engine engine = new Engine();
        engine.reset();

        // Optional safe demo ticks
        engine.tick(Move.NONE);
        engine.tick(Move.NONE);
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int INITIAL_LIVES = 3;

        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private int paddleX;
        private int score;
        private int lives;
        private boolean levelCleared;
        private List<Brick> bricks;

        public Engine() {
            bricks = new ArrayList<>();
            reset();
        }

        public void reset() {
            ballX = BOARD_WIDTH / 2;
            ballY = BOARD_HEIGHT - 2;
            ballVX = 0;
            ballVY = -1;
            paddleX = (BOARD_WIDTH >> 1) - 1; // Place paddle safely in the center
            score = 0;
            lives = INITIAL_LIVES;
            levelCleared = false;
            bricks.clear();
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
            bricks.add(new Brick(x, y, durability));
        }

        public void tick(Move move) {
            levelCleared = false;

            // 1. Paddle move
            switch (move) {
                case LEFT:
                    if (paddleX > 0) paddleX--;
                    break;
                case RIGHT:
                    if (paddleX < BOARD_WIDTH - 2) paddleX++;
                    break;
                case NONE:
                    // No-op
                    break;
            }

            // 2. Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3. Bottom loss check
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4. Wall (left/right/top) and paddle collisions
            handleWallAndPaddle();

            // 5. Brick collision
            levelCleared = handleBricks();

            // 6. Score update
            if (levelCleared) {
                score += 100 * bricks.size();
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = BOARD_WIDTH / 2;
            ballY = BOARD_HEIGHT - 2;
            ballVX = 0;
            ballVY = -1;
            paddleX = (BOARD_WIDTH >> 1) - 1; // Place paddle safely in the center
        }

        private void handleWallAndPaddle() {
            // Top wall collision
            if (ballY <= 0) {
                ballVY *= -1;
                ballY = 0;
            }

            // Left/right wall collision
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX *= -1;
                ballX = Math.max(0, Math.min(ballX, BOARD_WIDTH - 2));
            }

            // Paddle collision
            if (ballY == PADDLE_Y && ballX >= paddleX && ballX < paddleX + 2) {
                ballVY *= -1;
            }
        }

        private boolean handleBricks() {
            List<Brick> bricksToRemove = new ArrayList<>();

            for (Brick brick : bricks) {
                if (brick.isHit(ballX, ballY)) {
                    if (brick.decreasedDurability()) {
                        bricksToRemove.add(brick);
                    }
                }
            }

            bricks.removeAll(bricksToRemove);

            return bricks.isEmpty();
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

        private static class Brick {
            private final int x;
            private final int y;
            private int durability;

            public Brick(int x, int y, int durability) {
                this.x = x;
                this.y = y;
                this.durability = durability;
            }

            public boolean isHit(int ballX, int ballY) {
                return ballX <= x + 1 && ballX >= x && ballY == y;
            }

            public boolean decreasedDurability() {
                return --durability <= 0;
            }
        }
    }

    public enum Move {
        LEFT,
        RIGHT,
        NONE
    }
}