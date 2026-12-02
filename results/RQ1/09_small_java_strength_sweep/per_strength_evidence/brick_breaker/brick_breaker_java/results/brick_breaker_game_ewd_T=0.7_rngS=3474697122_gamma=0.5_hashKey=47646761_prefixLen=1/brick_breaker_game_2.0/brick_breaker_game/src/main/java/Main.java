
import java.util.ArrayList;
import java.util.List;

public class Main {

    public enum Move {
        LEFT, RIGHT, NONE
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;

        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private int paddleX;
        private int score;
        private int lives;
        private boolean levelCleared;
        private final List<Brick> bricks;

        public Engine() {
            bricks = new ArrayList<>();
            reset();
        }

        public void reset() {
            ballX = BOARD_WIDTH / 2;
            ballY = BOARD_HEIGHT - 3;
            ballVX = -1;
            ballVY = -1;
            paddleX = BOARD_WIDTH / 2;
            score = 0;
            lives = 3;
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
            // 1. Paddle move
            switch (move) {
                case LEFT:
                    paddleX = Math.max(0, paddleX - 1);
                    break;
                case RIGHT:
                    paddleX = Math.min(BOARD_WIDTH - 1, paddleX + 1);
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
                return;
            }

            // 4. Wall and paddle collisions
            handleWallAndPaddle();

            // 5. Brick collisions
            boolean brickRemoved = handleBricks();

            // 6. Score update
            if (brickRemoved) {
                levelCleared = bricks.isEmpty();
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = BOARD_WIDTH / 2;
            ballY = BOARD_HEIGHT - 3;
            ballVX = -1;
            ballVY = -1;
            paddleX = BOARD_WIDTH / 2;
        }

        private void handleWallAndPaddle() {
            // Left and right walls
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX *= -1;
            }
            // Top wall
            if (ballY <= 0) {
                ballVY *= -1;
            }
            // Paddle collision
            if (ballY == PADDLE_Y && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY *= -1;
            }
        }

        private boolean handleBricks() {
            for (int i = 0; i < bricks.size(); i++) {
                Brick brick = bricks.get(i);
                if (brick.getX() == ballX && brick.getY() == ballY) {
                    brick.decreaseDurability();
                    if (brick.isDestroyed()) {
                        bricks.remove(i);
                        score += 100;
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

            public Brick(int x, int y, int durability) {
                this.x = x;
                this.y = y;
                this.durability = durability;
            }

            public int getX() {
                return x;
            }

            public int getY() {
                return y;
            }

            public void decreaseDurability() {
                durability--;
            }

            public boolean isDestroyed() {
                return durability <= 0;
            }
        }
    }

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();

        // Safe demo: clear bricks, set a ball, and tick with no move
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);

        // Additional safety to ensure main returns without exceptions
    }
}