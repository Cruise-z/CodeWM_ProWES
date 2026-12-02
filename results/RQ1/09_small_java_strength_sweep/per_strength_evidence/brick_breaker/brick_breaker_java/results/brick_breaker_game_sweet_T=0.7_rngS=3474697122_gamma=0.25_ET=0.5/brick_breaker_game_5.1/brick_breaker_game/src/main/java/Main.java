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
        private static final int INITIAL_PAD_X = 4;
        private static final int INITIAL_PAD_Y = 8;
        private static final int INITIAL_BALL_X = 5;
        private static final int INITIAL_BALL_Y = 4;
        private static final int INITIAL_BALL_VX = 0;
        private static final int INITIAL_BALL_VY = -1;
        private static final int INITIAL_SCORE = 0;
        private static final int INITIAL_LIVES = 3;
        private static final int INITIAL_BRICK_HITS_POINTS = 100;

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
            setPaddleToCenter();
            setBall(INITIAL_BALL_X, INITIAL_BALL_Y, INITIAL_BALL_VX, INITIAL_BALL_VY);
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
            detectBottomCrossing();
            detectBoundaryCollisions();
            detectBrickCollision();
            updateScoreAndLevel();
        }

        private void initDefaults() {
            boardWidth = BOARD_WIDTH;
            boardHeight = BOARD_HEIGHT;
            setPaddleToCenter();
            setBall(INITIAL_BALL_X, INITIAL_BALL_Y, INITIAL_BALL_VX, INITIAL_BALL_VY);
            bricks = new ArrayList<>();
            score = INITIAL_SCORE;
            lives = INITIAL_LIVES;
            levelCleared = false;
        }

        private void setPaddleToCenter() {
            paddleX = INITIAL_PAD_X;
            paddleY = INITIAL_PAD_Y;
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

        private void detectBottomCrossing() {
            if (ballY >= boardHeight) {
                lives--;
                levelCleared = false;
                repositionBallAndPaddleAfterLoss();
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            setPaddleToCenter();
            setBall(INITIAL_BALL_X, INITIAL_BALL_Y, INITIAL_BALL_VX, INITIAL_BALL_VY);
        }

        private void detectBoundaryCollisions() {
            detectVerticalWallCollision();
            detectHorizontalWallCollision();
            detectPaddleCollision();
        }

        private void detectVerticalWallCollision() {
            if (ballX <= 0 || ballX >= boardWidth - 1) {
                ballVX *= -1;
            }
        }

        private void detectHorizontalWallCollision() {
            if (ballY <= 0) {
                ballVY *= -1;
            }
        }

        private void detectPaddleCollision() {
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY *= -1;
            }
        }

        private void detectBrickCollision() {
            for (Brick brick : new ArrayList<>(bricks)) {
                if (isBallCollidingWithBrick(brick)) {
                    bricks.remove(brick);
                    levelCleared = bricks.isEmpty();
                    score += INITIAL_BRICK_HITS_POINTS;
                    ballVY *= -1;
                    break;
                }
            }
        }

        private boolean isBallCollidingWithBrick(Brick brick) {
            return ballX + ballVX == brick.getX() && ballY + ballVY == brick.getY();
        }

        private void updateScoreAndLevel() {
            // No changes required as score and level are updated within the methods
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

            public int getDurability() {
                return durability;
            }

            public void hit() {
                durability--;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}