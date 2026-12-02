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
        // No further actions to demonstrate, just ensure no IO or exceptions
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int INITIAL_PADDLE_X = 4;
        private static final int INITIAL_PADDLE_Y = 8;
        private static final int INITIAL_BALL_X = 5;
        private static final int INITIAL_BALL_Y = 7;
        private static final int INITIAL_BALL_VX = 0;
        private static final int INITIAL_BALL_VY = -1;
        private static final int BRICK_HIT_SCORE = 100;
        private static final int INITIAL_LIVES = 3;

        private int paddleX;
        private int paddleY;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private List<int[]> bricks;
        private int score;
        private int lives;
        private boolean levelCleared;

        public Engine() {
            this.bricks = new ArrayList<>();
            this.reset();
        }

        public void reset() {
            this.paddleX = INITIAL_PADDLE_X;
            this.paddleY = INITIAL_PADDLE_Y;
            this.ballX = INITIAL_BALL_X;
            this.ballY = INITIAL_BALL_Y;
            this.ballVX = INITIAL_BALL_VX;
            this.ballVY = INITIAL_BALL_VY;
            this.bricks.clear();
            this.score = 0;
            this.lives = INITIAL_LIVES;
            this.levelCleared = false;
        }

        public void setBall(int x, int y, int vx, int vy) {
            this.ballX = x;
            this.ballY = y;
            this.ballVX = vx;
            this.ballVY = vy;
        }

        public void clearBricks() {
            this.bricks.clear();
        }

        public void addBrick(int x, int y, int durability) {
            this.bricks.add(new int[]{x, y, durability});
        }

        public void tick(Move move) {
            this.movePaddle(move);
            this.moveBall();
            this.handleBottomLoss();
            this.handleWallCollisions();
            this.handleBricks();
        }

        private void movePaddle(Move move) {
            switch (move) {
                case LEFT:
                    if (this.paddleX > 0) {
                        this.paddleX -= 1;
                    }
                    break;
                case RIGHT:
                    if (this.paddleX < BOARD_WIDTH - 1) {
                        this.paddleX += 1;
                    }
                    break;
                case NONE:
                    // Do nothing
                    break;
            }
        }

        private void moveBall() {
            this.ballX += this.ballVX;
            this.ballY += this.ballVY;
        }

        private void handleBottomLoss() {
            if (this.ballY >= BOARD_HEIGHT) {
                this.lives -= 1;
                if (this.lives <= 0) {
                    this.reset();
                } else {
                    this.repositionBallAndPaddleAfterLoss();
                }
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            this.ballX = INITIAL_BALL_X;
            this.ballY = INITIAL_BALL_Y;
            this.ballVX = INITIAL_BALL_VX;
            this.ballVY = INITIAL_BALL_VY;
        }

        private void handleWallCollisions() {
            if (this.ballX <= 0 || this.ballX >= BOARD_WIDTH - 1) {
                this.ballVX *= -1;
            }
            if (this.ballY <= 0) {
                this.ballVY *= -1;
            }
            if (this.checkPaddleCollision()) {
                this.ballVY *= -1;
            }
        }

        private boolean checkPaddleCollision() {
            return this.ballY == this.paddleY && Math.abs(this.ballX - this.paddleX) <= 1;
        }

        private void handleBricks() {
            this.levelCleared = false;
            List<int[]> bricksToRemove = new ArrayList<>();

            for (int[] brick : this.bricks) {
                if (this.checkBrickCollision(brick)) {
                    bricksToRemove.add(brick);
                }
            }

            for (int[] brick : bricksToRemove) {
                this.bricks.remove(brick);
                this.score += BRICK_HIT_SCORE;
            }

            if (bricksToRemove.size() > 0 && this.bricks.isEmpty()) {
                this.levelCleared = true;
            }
        }

        private boolean checkBrickCollision(int[] brick) {
            int brickX = brick[0];
            int brickY = brick[1];

            if (this.ballY == brickY && this.ballY == brickY - 1) {
                if (Math.abs(this.ballX - brickX) <= 1) {
                    brick[2] -= 1;
                    if (brick[2] <= 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        public int getScore() {
            return this.score;
        }

        public int getLives() {
            return this.lives;
        }

        public boolean isLevelCleared() {
            return this.levelCleared;
        }

        public int getBrickCount() {
            return this.bricks.size();
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}