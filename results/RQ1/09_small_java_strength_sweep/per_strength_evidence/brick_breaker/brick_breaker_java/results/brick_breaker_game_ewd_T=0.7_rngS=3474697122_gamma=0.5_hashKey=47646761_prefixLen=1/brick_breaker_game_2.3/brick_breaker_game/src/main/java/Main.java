
import java.util.ArrayList;
import java.util.List;

public class Main {

    public enum Move {
        LEFT, RIGHT, NONE
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;

        private int paddleX;
        private static final int PADDLE_Y = 8;

        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;

        private final List<Brick> bricks;
        private int score;
        private int lives;
        private boolean levelCleared;

        public Engine() {
            bricks = new ArrayList<>();
            reset();
        }

        public void reset() {
            paddleX = BOARD_WIDTH / 2 - 1; // Center the paddle
            ballX = BOARD_WIDTH / 2 - 1;   // Start the ball centered
            ballY = PADDLE_Y - 1;          // One cell above the paddle
            ballVX = 0;
            ballVY = -1;                   // Move upwards initially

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
            bricks.add(new Brick(x, y, durability));
        }

        public void tick(Move move) {
            // 1. Paddle movement
            switch (move) {
                case LEFT:
                    paddleX = Math.max(0, paddleX - 1);
                    break;
                case RIGHT:
                    paddleX = Math.min(BOARD_WIDTH - 2, paddleX + 1);
                    break;
                default: // NONE
                    break;
            }

            // 2. Ball movement
            ballX += ballVX;
            ballY += ballVY;

            // 3. Bottom boundary crossing
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4. Wall collision handling
            handleWallAndPaddle();

            // 5. Brick collision handling
            boolean brickRemoved = handleBricks();

            // 6. Score update and level clearance check
            if (brickRemoved && bricks.isEmpty()) {
                levelCleared = true;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = paddleX + 1; // Center the ball above the paddle
            ballY = PADDLE_Y - 1;
            ballVX = 0;
            ballVY = -1; // Move upwards initially
        }

        private void handleWallAndPaddle() {
            // Left and right wall reflections
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX *= -1;
            }
            // Top wall reflection
            if (ballY <= 0) {
                ballVY *= -1;
            }
            // Paddle reflection
            if (ballY == PADDLE_Y && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY *= -1;
            }
        }

        private boolean handleBricks() {
            for (int i = 0; i < bricks.size(); i++) {
                Brick brick = bricks.get(i);
                if (brick.getX() == ballX && brick.getY() == ballY) {
                    brick.reduceDurability();
                    score += 100;

                    if (brick.isDestroyed()) {
                        bricks.remove(i);
                        return true;
                    }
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

        private static class Brick {
            private final int x;
            private final int y;
            private int durability;

            Brick(int x, int y, int durability) {
                this.x = x;
                this.y = y;
                this.durability = durability;
            }

            int getX() {
                return x;
            }

            int getY() {
                return y;
            }

            void reduceDurability() {
                durability--;
            }

            boolean isDestroyed() {
                return durability <= 0;
            }
        }
    }

    public static void main(String[] args) {
        // Safe no-IO demo
        Engine engine = new Engine();
        engine.reset();

        // Example of setting up a deterministic fixture for testing
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);

        // Assert or print to demonstrate the state after the tick
        System.out.println("Score: " + engine.getScore()); // Should be 100
        System.out.println("Lives: " + engine.getLives()); // Should be 3
        System.out.println("Bricks: " + engine.getBrickCount()); // Should be 0
        System.out.println("Level Cleared: " + engine.isLevelCleared()); // Should be true
    }
}