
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
        engine.tick(Main.Move.NONE); // Ball drops, lose a life
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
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
            movePaddle(move);
            moveBall();
            checkBottomCrossing();
            handleWallAndPaddleCollisions();
            handleBricks();
            updateScore();
        }

        private void movePaddle(Move move) {
            switch (move) {
                case LEFT:
                    paddleX = Math.max(paddleX - 1, 0);
                    break;
                case RIGHT:
                    paddleX = Math.min(paddleX + 1, BOARD_WIDTH - 1);
                    break;
            }
        }

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private void checkBottomCrossing() {
            if (ballY >= BOARD_HEIGHT) {
                lives -= 1;
                levelCleared = false;
                repositionBallAndPaddleAfterLoss();
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = BOARD_WIDTH / 2;
            ballY = BOARD_HEIGHT - 2;
            ballVX = Math.abs(ballVX);
            ballVY = Math.abs(ballVY);
        }

        private void handleWallAndPaddleCollisions() {
            // Left and right walls
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX *= -1;
            }

            // Top wall
            if (ballY <= 0) {
                ballVY *= -1;
            }

            // Paddle
            if (ballY == BOARD_HEIGHT - 2 && ballX >= paddleX - 1 && ballX <= paddleX + 1) {
                ballVY *= -1;
            }
        }

        private void handleBricks() {
            for (int i = bricks.size() - 1; i >= 0; i--) {
                Brick brick = bricks.get(i);
                if (brick.isHitByBall(ballX, ballY)) {
                    brick.hit();
                    if (brick.isDestroyed()) {
                        bricks.remove(i);
                    }
                    ballVY *= -1;
                    levelCleared = bricks.isEmpty();
                    break;
                }
            }
        }

        private void updateScore() {
            for (Brick brick : bricks) {
                if (!brick.isIntact()) {
                    score += BRICK_HIT_SCORE;
                }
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

        public static class Brick {
            private final int x;
            private final int y;
            private int durability;

            public Brick(int x, int y, int durability) {
                this.x = x;
                this.y = y;
                this.durability = durability;
            }

            public boolean isHitByBall(int bx, int by) {
                return by == y + 1 && bx >= x && bx <= x + 1;
            }

            public void hit() {
                durability = Math.max(durability - 1, 0);
            }

            public boolean isDestroyed() {
                return durability <= 0;
            }

            public boolean isIntact() {
                return durability > 0;
            }
        }
    }

    public enum Move {
        LEFT,
        RIGHT,
        NONE
    }
}