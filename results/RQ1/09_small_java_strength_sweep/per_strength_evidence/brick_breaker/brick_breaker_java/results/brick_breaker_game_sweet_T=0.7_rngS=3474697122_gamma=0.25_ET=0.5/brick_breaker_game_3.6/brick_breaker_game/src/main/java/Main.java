import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // No IO or external interaction. Just a safe demo.
        Engine engine = new Engine();
        engine.reset();
        engine.setBall(5, 4, 0, -1);
        engine.addBrick(5, 3, 1);
        engine.tick(Move.NONE);
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private int paddleX;
        private int paddleY;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private List<Brick> bricks;
        private int score;
        private int lives;
        private boolean levelCleared;

        public Engine() {
            reset();
        }

        public void reset() {
            paddleX = BOARD_WIDTH / 2;
            paddleY = BOARD_HEIGHT - 2;
            ballX = BOARD_WIDTH / 2;
            ballY = BOARD_HEIGHT - 3;
            ballVX = 1;
            ballVY = 1;
            bricks = new ArrayList<>();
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
            levelCleared = false;
        }

        public void addBrick(int x, int y, int durability) {
            bricks.add(new Brick(x, y, durability));
        }

        public void tick(Move move) {
            // 1) Paddle move
            handlePaddleMove(move);

            // 2) Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3) Bottom loss check
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4) Wall and paddle collisions
            handleWallCollision();
            handlePaddleCollision();

            // 5) Brick collision
            boolean brickRemoved = handleBrickCollision();

            // 6) Score update
            if (brickRemoved) {
                score += 100;
                levelCleared = bricks.isEmpty();
            }
        }

        private void handlePaddleMove(Move move) {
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
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY *= -1;
            }
        }

        private boolean handleBrickCollision() {
            for (Brick brick : bricks) {
                if (brick.isHit(ballX, ballY)) {
                    brick.hit();
                    if (brick.isDestroyed()) {
                        bricks.remove(brick);
                    }
                    return true;
                }
            }
            return false;
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = BOARD_WIDTH / 2;
            ballY = BOARD_HEIGHT - 3;
            ballVX = 1;
            ballVY = 1;
            paddleX = BOARD_WIDTH / 2;
            paddleY = BOARD_HEIGHT - 2;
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

        static class Brick {
            private final int x;
            private final int y;
            private int durability;

            Brick(int x, int y, int durability) {
                this.x = x;
                this.y = y;
                this.durability = durability;
            }

            boolean isHit(int ballX, int ballY) {
                return ballX == x && ballY == y;
            }

            void hit() {
                durability--;
            }

            boolean isDestroyed() {
                return durability <= 0;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}