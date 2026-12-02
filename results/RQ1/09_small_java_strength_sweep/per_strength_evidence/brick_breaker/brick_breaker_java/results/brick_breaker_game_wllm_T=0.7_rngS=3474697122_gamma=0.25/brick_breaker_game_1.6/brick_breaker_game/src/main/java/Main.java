
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Safe, no-IO demo
        Engine engine = new Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 4, 0, -1);
        engine.addBrick(5, 3, 1);
        engine.tick(Move.NONE);
        
        // No IO or external interaction
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int INITIAL_LIVES = 3;
        private static final int INITIAL_SCORE = 0;
        private static final int BRICK_POINT = 100;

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
            paddleX = BOARD_WIDTH / 2;
            ballX = BOARD_WIDTH / 2;
            ballY = BOARD_HEIGHT - 2;
            ballVX = 0;
            ballVY = -1;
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
        }

        public void addBrick(int x, int y, int durability) {
            bricks.add(new Brick(x, y, durability));
        }

        public void tick(Move move) {
            movePaddle(move);
            moveBall();
            checkBottomCrossing();
            handleCollisions();
            updateScore();
            checkLevelCleared();
        }

        private void movePaddle(Move move) {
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

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private void checkBottomCrossing() {
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = BOARD_WIDTH / 2;
            ballY = BOARD_HEIGHT - 2;
            ballVX = 0;
            ballVY = -1;
        }

        private void handleCollisions() {
            handleWallCollisions();
            handlePaddleCollision();
            handleBrickCollisions();
        }

        private void handleWallCollisions() {
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX *= -1;
            }
            if (ballY <= 0) {
                ballVY *= -1;
            }
        }

        private void handlePaddleCollision() {
            if (ballY == PADDLE_Y && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY *= -1;
            }
        }

        private void handleBrickCollisions() {
            for (Brick brick : new ArrayList<>(bricks)) {
                if (brick.isHit(ballX, ballY)) {
                    brick.durability--;
                    if (brick.durability <= 0) {
                        bricks.remove(brick);
                    }
                }
            }
        }

        private void updateScore() {
            score += (BRICK_POINT * (INITIAL_BRICK_COUNT - bricks.size()));
        }

        private void checkLevelCleared() {
            levelCleared = bricks.isEmpty();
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

        private static final int INITIAL_BRICK_COUNT = 1;

        private static class Brick {
            int x;
            int y;
            int durability;

            public Brick(int x, int y, int durability) {
                this.x = x;
                this.y = y;
                this.durability = durability;
            }

            public boolean isHit(int ballX, int ballY) {
                return ballX == x && ballY == y;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}