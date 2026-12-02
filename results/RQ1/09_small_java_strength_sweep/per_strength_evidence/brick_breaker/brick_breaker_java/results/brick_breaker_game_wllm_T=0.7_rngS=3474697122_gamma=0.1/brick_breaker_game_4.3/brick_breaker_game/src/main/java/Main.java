
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();

        // Example demo ticks
        engine.setBall(5, 4, 0, -1);
        engine.addBrick(5, 3, 1);
        engine.tick(Main.Move.NONE); // Brick hit and remove, score becomes 100, level cleared

        engine.reset();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Main.Move.NONE); // Ball drops, lives decrement to 2
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int INITIAL_LIVES = 3;
        private static final int INITIAL_SCORE = 0;
        private static final int INITIAL_BRICK_COUNT = 0;

        private int paddleX;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private int score;
        private int lives;
        private boolean levelCleared;
        private List<Brick> bricks;

        public Engine() {
            reset();
        }

        public void reset() {
            score = INITIAL_SCORE;
            lives = INITIAL_LIVES;
            levelCleared = false;
            paddleX = BOARD_WIDTH / 2;
            ballX = BOARD_WIDTH / 2;
            ballY = BOARD_HEIGHT - 2;
            ballVX = 1;
            ballVY = 1;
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
            bricks.add(new Brick(x, y, durability));
        }

        public void tick(Move move) {
            // 1. Paddle move
            applyPaddleMove(move);

            // 2. Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3. Bottom loss check
            if (handleBottomCrossing()) {
                return;
            }

            // 4. Wall and paddle collisions
            handleWallCollision();
            handlePaddleCollision();

            // 5. Brick collision/removal
            removeImpactedBricks();

            // 6. Score update
            updateScore();

            // 7. Level completion
            checkLevelCompletion();
        }

        private void applyPaddleMove(Move move) {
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
        }

        private boolean handleBottomCrossing() {
            if (ballY >= BOARD_HEIGHT) {
                lives -= 1;
                levelCleared = false;
                repositionBallAndPaddleAfterLoss();
                return true;
            }
            return false;
        }

        private void handleWallCollision() {
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX *= -1;
            }
            if (ballY <= 0) {
                ballVY *= -1;
            }
        }

        private void handlePaddleCollision() {
            if (ballY == BOARD_HEIGHT - 2 && ballX >= paddleX - 1 && ballX <= paddleX + 1) {
                ballVY *= -1;
            }
        }

        private void removeImpactedBricks() {
            for (int i = bricks.size() - 1; i >= 0; i--) {
                Brick brick = bricks.get(i);
                if (brick.isCollided(ballX, ballY)) {
                    brick.decreaseDurability();
                    if (brick.isDestroyed()) {
                        bricks.remove(i);
                    }
                }
            }
        }

        private void updateScore() {
            for (Brick brick : bricks) {
                if (brick.isRemoved()) {
                    score += 100;
                }
            }
        }

        private void checkLevelCompletion() {
            if (bricks.isEmpty()) {
                levelCleared = true;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = BOARD_WIDTH / 2;
            ballY = BOARD_HEIGHT - 2;
            ballVY = Math.abs(ballVY);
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
            private int x;
            private int y;
            private int durability;

            public Brick(int x, int y, int durability) {
                this.x = x;
                this.y = y;
                this.durability = durability;
            }

            public boolean isCollided(int bx, int by) {
                return bx >= x && bx <= x && by == y;
            }

            public void decreaseDurability() {
                this.durability--;
            }

            public boolean isDestroyed() {
                return this.durability <= 0;
            }

            public boolean isRemoved() {
                // Additional logic if we want to track bricks that were removed
                // For now, this assumes a brick is removed if it has no durability
                // and needs no additional handling.
                return this.durability <= 0;
            }
        }
    }

    public enum Move {
        LEFT,
        RIGHT,
        NONE
    }
}