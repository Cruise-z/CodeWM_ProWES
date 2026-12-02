import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // No IO or external interaction
        Engine engine = new Engine();
        engine.reset();

        // Optional safe demo: clearBricks(), setBall(safe), tick(NONE)
        engine.clearBricks();
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);

        // No IO or external interaction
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
        private List<Brick> bricks;
        private int score;
        private int lives;
        private boolean levelCleared;

        public Engine() {
            initDefaults();
        }

        public void reset() {
            initDefaults();
            score = INITIAL_SCORE;
            lives = INITIAL_LIVES;
            levelCleared = false;
            paddleX = BOARD_WIDTH / 2; // Center the paddle initially
            ballX = INITIAL_BALL_X;
            ballY = INITIAL_BALL_Y;
            ballVX = INITIAL_BALL_VX;
            ballVY = INITIAL_BALL_VY;
            bricks.clear();
        }

        private void initDefaults() {
            boardWidth = BOARD_WIDTH;
            boardHeight = BOARD_HEIGHT;
            paddleY = INITIAL_PADDLE_Y;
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
            applyPaddleMove(move);
            advanceBall();
            handleBottomCrossing();
            handleCollisions();
            updateScoreAndLevel();
        }

        private void applyPaddleMove(Move move) {
            switch (move) {
                case LEFT:
                    paddleX = Math.max(0, paddleX - 1);
                    break;
                case RIGHT:
                    paddleX = Math.min(boardWidth - 1, paddleX + 1);
                    break;
                case NONE:
                    // No movement
                    break;
            }
        }

        private void advanceBall() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private void handleBottomCrossing() {
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = INITIAL_BALL_X;
            ballY = INITIAL_BALL_Y;
            ballVX = INITIAL_BALL_VX;
            ballVY = INITIAL_BALL_VY;
            paddleX = BOARD_WIDTH / 2; // Center the paddle initially
        }

        private void handleCollisions() {
            handleWallCollision();
            handlePaddleCollision();
            handleBrickCollision();
        }

        private void handleWallCollision() {
            if (ballX <= 0 || ballX >= boardWidth - 1) {
                ballVX *= -1; // Horizontal collision
            }
            if (ballY <= 0) {
                ballVY *= -1; // Top collision
            }
        }

        private void handlePaddleCollision() {
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY *= -1; // Paddle collision
            }
        }

        private void handleBrickCollision() {
            for (Brick brick : bricks) {
                if (isBallCollidingWithBrick(brick)) {
                    brick.hit();
                    if (brick.isDestroyed()) {
                        bricks.remove(brick);
                        levelCleared = bricks.isEmpty();
                    }
                    ballVY *= -1; // Vertical collision after breaking a brick
                    break;
                }
            }
        }

        private boolean isBallCollidingWithBrick(Brick brick) {
            return ballX == brick.getX() && ballY == brick.getY();
        }

        private void updateScoreAndLevel() {
            score += (levelCleared ? 100 : 0);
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

            public int getX() {
                return x;
            }

            public int getY() {
                return y;
            }

            public void hit() {
                durability--;
            }

            public boolean isDestroyed() {
                return durability <= 0;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}