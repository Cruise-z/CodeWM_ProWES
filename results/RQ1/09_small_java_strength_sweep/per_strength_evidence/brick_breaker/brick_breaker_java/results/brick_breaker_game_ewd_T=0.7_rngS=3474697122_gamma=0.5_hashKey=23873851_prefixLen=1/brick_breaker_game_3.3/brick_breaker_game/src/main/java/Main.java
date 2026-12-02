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
            return levelCleared;
        }

        public int getBrickCount() {
            return bricks.size();
        }

        private void handlePaddleMove(Move move) {
            switch (move) {
                case LEFT:
                    if (this.paddleX > 0) {
                        this.paddleX -= 1;
                    }
                    break;
                case RIGHT:
                    if (this.paddleX < BOARD_WIDTH - 2) { // -2 for the width of the paddle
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

        private void checkBottomLoss() {
            if (this.ballY >= BOARD_HEIGHT) {
                this.lives--;
                this.repositionBallAndPaddleAfterLoss();
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            this.ballX = INITIAL_BALL_X;
            this.ballY = INITIAL_BALL_Y;
            this.ballVX = INITIAL_BALL_VX;
            this.ballVY = INITIAL_BALL_VY;
        }

        private void handleWallCollisions() {
            if (this.ballX < 0 || this.ballX >= BOARD_WIDTH) {
                this.ballVX = -this.ballVX;
            }
            if (this.ballY <= 0) {
                this.ballVY = -this.ballVY;
            }
            if (this.ballY == paddleY && this.ballX >= this.paddleX && this.ballX < this.paddleX + 2) { // Assuming paddle width is 2
                this.ballVY = -this.ballVY;
            }
        }

        private void handleBricksCollisions() {
            List<int[]> bricksToRemove = new ArrayList<>();

            for (int[] brick : this.bricks) {
                int brickX = brick[0];
                int brickY = brick[1];

                if (this.ballY == brickY && this.ballX == brickX) {
                    brick[2]--; // Decrease durability
                    if (brick[2] <= 0) {
                        bricksToRemove.add(brick);
                    }
                    // Reverse the direction of the ball after collision
                    this.ballVY = -this.ballVY;
                    this.ballVX = -this.ballVX;
                    break; // Assume ball breaks only one brick in a single move
                }
            }

            this.bricks.removeAll(bricksToRemove);
            if (!bricksToRemove.isEmpty() && this.bricks.isEmpty()) {
                this.levelCleared = true;
            }
        }

        private void updateScore() {
            if (this.levelCleared) {
                this.score += this.bricks.size() * BRICK_HIT_POINTS;
            }
        }
    }
}