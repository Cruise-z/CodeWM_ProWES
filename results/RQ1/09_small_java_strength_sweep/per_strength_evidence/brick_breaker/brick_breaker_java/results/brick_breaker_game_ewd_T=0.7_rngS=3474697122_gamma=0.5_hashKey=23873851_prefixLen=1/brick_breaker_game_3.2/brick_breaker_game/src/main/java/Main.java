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
        public enum Move {
            LEFT, RIGHT, NONE
        }

        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int INITIAL_PADDLE_X = 4; // Centered paddle
        private static final int INITIAL_BALL_X = 5;   // Safe default
        private static final int INITIAL_BALL_Y = 7;   // Safe default
        private static final int INITIAL_BALL_VX = 0;  // Safe default
        private static final int INITIAL_BALL_VY = -1; // Safe default
        private static final int INITIAL_SCORE = 0;
        private static final int INITIAL_LIVES = 3;

        private int paddleX;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private int score;
        private int lives;
        private boolean levelCleared;
        private final List<int[]> bricks;

        public Engine() {
            this.bricks = new ArrayList<>();
            reset();
        }

        public void reset() {
            this.paddleX = INITIAL_PADDLE_X;
            this.ballX = INITIAL_BALL_X;
            this.ballY = INITIAL_BALL_Y;
            this.ballVX = INITIAL_BALL_VX;
            this.ballVY = INITIAL_BALL_VY;
            this.score = INITIAL_SCORE;
            this.lives = INITIAL_LIVES;
            this.levelCleared = false;
            this.bricks.clear();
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
            if (move == Move.LEFT && this.paddleX > 0) {
                this.paddleX--;
            } else if (move == Move.RIGHT && this.paddleX < BOARD_WIDTH - 1) {
                this.paddleX++;
            }

            this.ballX += this.ballVX;
            this.ballY += this.ballVY;

            if (this.ballY >= BOARD_HEIGHT) {
                this.lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            handleWallsAndPaddle();
            handleBricks();

            if (levelCleared && bricks.isEmpty()) {
                this.levelCleared = true;
            }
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

        private void repositionBallAndPaddleAfterLoss() {
            this.ballX = INITIAL_BALL_X;
            this.ballY = INITIAL_BALL_Y;
            this.ballVX = INITIAL_BALL_VX;
            this.ballVY = INITIAL_BALL_VY;
            this.paddleX = INITIAL_PADDLE_X;
            this.levelCleared = false;
        }

        private void handleWallsAndPaddle() {
            if (this.ballX <= 0 || this.ballX >= BOARD_WIDTH - 1) {
                this.ballVX = -this.ballVX;
            }

            if (this.ballY <= 0) {
                this.ballVY = -this.ballVY;
            }

            if (this.ballY == BOARD_HEIGHT - 2 && this.paddleX <= this.ballX && this.ballX <= this.paddleX + 1) {
                this.ballVY = -this.ballVY;
            }
        }

        private void handleBricks() {
            this.levelCleared = false;
            List<int[]> bricksToRemove = new ArrayList<>();

            for (int[] brick : this.bricks) {
                int brickX = brick[0];
                int brickY = brick[1];
                int brickDurability = brick[2];

                if (brickY == this.ballY && this.ballX >= brickX && this.ballX <= brickX + 1) {
                    brickDurability--;
                    if (brickDurability <= 0) {
                        bricksToRemove.add(brick);
                        this.score += 100;
                    } else {
                        brick[2] = brickDurability;
                    }
                    this.ballVY = -this.ballVY;
                    this.levelCleared = true;
                    break;
                }
            }

            this.bricks.removeAll(bricksToRemove);
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}