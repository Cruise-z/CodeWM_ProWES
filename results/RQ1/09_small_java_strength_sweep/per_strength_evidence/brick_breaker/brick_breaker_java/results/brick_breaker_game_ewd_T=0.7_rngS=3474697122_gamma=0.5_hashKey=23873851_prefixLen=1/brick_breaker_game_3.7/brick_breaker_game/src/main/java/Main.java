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

    public static enum Move {
        LEFT,
        RIGHT,
        NONE
    }

    public static class Engine {

        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int INITIAL_PADDLE_X = 5;
        private static final int INITIAL_PADDLE_Y = 8;
        private static final int INITIAL_BALL_X = 5;
        private static final int INITIAL_BALL_Y = 7;
        private static final int INITIAL_BALL_VX = 0;
        private static final int INITIAL_BALL_VY = -1;
        private static final int INITIAL_SCORE = 0;
        private static final int INITIAL_LIVES = 3;
        private static final int BRICK_HIT_POINTS = 100;

        private int paddleX;
        private final int paddleY = INITIAL_PADDLE_Y;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private final List<int[]> bricks;
        private int score;
        private int lives;
        private boolean levelCleared;

        public Engine() {
            this.bricks = new ArrayList<>();
            this.reset();
        }

        public void reset() {
            this.paddleX = INITIAL_PADDLE_X;
            this.ballX = INITIAL_BALL_X;
            this.ballY = INITIAL_BALL_Y;
            this.ballVX = INITIAL_BALL_VX;
            this.ballVY = INITIAL_BALL_VY;
            this.bricks.clear();
            this.score = INITIAL_SCORE;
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
            this.handlePaddleMove(move);
            this.moveBall();
            this.checkBottomLoss();
            this.handleWallCollisions();
            this.handleBricksCollisions();
            this.updateScore();
        }

        public int getScore() {
            return score;
        }

        public int getLives() {
            return lives;
        }

        public boolean isLevelCleared() {
            return levelCleared && bricks.isEmpty();
        }

        public int getBrickCount() {
            return bricks.size();
        }

        private void handlePaddleMove(Move move) {
            if (move == Move.LEFT && this.paddleX > 0) {
                this.paddleX -= 1;
            } else if (move == Move.RIGHT && this.paddleX < BOARD_WIDTH - 2) {
                this.paddleX += 1;
            }
        }

        private void moveBall() {
            this.ballX += this.ballVX;
            this.ballY += this.ballVY;
        }

        private void checkBottomLoss() {
            if (this.ballY >= BOARD_HEIGHT) {
                this.lives -= 1;
                this.repositionBallAndPaddleAfterLoss();
                return; // Do not proceed further if the ball falls below bottom boundary
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            this.ballX = INITIAL_BALL_X;
            this.ballY = INITIAL_BALL_Y;
            this.ballVX = INITIAL_BALL_VX;
            this.ballVY = INITIAL_BALL_VY;
            this.paddleX = INITIAL_PADDLE_X;
        }

        private void handleWallCollisions() {
            if (this.ballX <= 0 || this.ballX >= BOARD_WIDTH - 1) {
                this.ballVX = -this.ballVX;
            }

            if (this.ballY <= 0) {
                this.ballVY = -this.ballVY;
            }

            if (this.ballY == paddleY && this.ballX >= this.paddleX && this.ballX <= this.paddleX + 2) {
                this.ballVY = -Math.abs(this.ballVY);
            }
        }

        private void handleBricksCollisions() {
            List<int[]> bricksToRemove = new ArrayList<>();

            for (int[] brick : this.bricks) {
                int brickX = brick[0];
                int brickY = brick[1];

                if (this.ballX >= brickX && this.ballX <= brickX + 2 && this.ballY == brickY) {
                    brick[2] -= 1;
                    if (brick[2] <= 0) {
                        bricksToRemove.add(brick);
                    }
                    this.ballVY *= -1;
                    break; // Handle one collision per tick
                }
            }

            this.bricks.removeAll(bricksToRemove);
            this.levelCleared = !bricks.isEmpty();
        }

        private void updateScore() {
            if (levelCleared && bricks.isEmpty()) {
                this.score += this.getBrickCount() * BRICK_HIT_POINTS;
            }
        }
    }
}