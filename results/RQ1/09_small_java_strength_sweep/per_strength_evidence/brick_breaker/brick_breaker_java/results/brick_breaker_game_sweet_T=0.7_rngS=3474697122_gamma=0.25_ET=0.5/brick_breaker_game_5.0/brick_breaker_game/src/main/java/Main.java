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
        private static final int INITIAL_BRICK_HITS_TO_DESTROY = 1;
        private static final int SCORE_PER_BRICK = 100;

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

        private void initDefaults() {
            boardWidth = BOARD_WIDTH;
            boardHeight = BOARD_HEIGHT;
            paddleX = INITIAL_PAD_X;
            paddleY = INITIAL_PAD_Y;
            ballX = INITIAL_BALL_X;
            ballY = INITIAL_BALL_Y;
            ballVX = INITIAL_BALL_VX;
            ballVY = INITIAL_BALL_VY;
            bricks = new ArrayList<>();
            score = INITIAL_SCORE;
            lives = INITIAL_LIVES;
            levelCleared = false;
        }

        public void reset() {
            initDefaults();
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
            applyPaddleMove(move);
            applyBallMotion();
            applyBottomCrossingCheck();
            applyCollisions();
            applyBrickRemoval();
            applyScoreUpdate();
            applyLevelCompletedCheck();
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

        private void applyBallMotion() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private void applyBottomCrossingCheck() {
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
            paddleX = INITIAL_PAD_X;
            paddleY = INITIAL_PAD_Y;
        }

        private void applyCollisions() {
            handleWallCollision();
            handlePaddleCollision();
        }

        private void handleWallCollision() {
            if (ballX <= 0 || ballX >= boardWidth - 1) {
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

        private void applyBrickRemoval() {
            for (Brick brick : bricks) {
                if (brick.isHit(ballX, ballY)) {
                    brick.hit();
                    if (brick.isDestroyed()) {
                        bricks.remove(brick);
                    }
                }
            }
        }

        private void applyScoreUpdate() {
            score += (getBrickCountAtStartOfTick - bricks.size()) * SCORE_PER_BRICK;
        }

        private void applyLevelCompletedCheck() {
            levelCleared = (getBrickCountAtStartOfTick - bricks.size() > 0) && bricks.isEmpty();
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
            private int hitsRemaining;

            public Brick(int x, int y, int durability) {
                this.x = x;
                this.y = y;
                this.hitsRemaining = durability;
            }

            public boolean isHit(int ballX, int ballY) {
                return this.x == ballX && this.y == ballY;
            }

            public void hit() {
                hitsRemaining--;
            }

            public boolean isDestroyed() {
                return hitsRemaining <= 0;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}