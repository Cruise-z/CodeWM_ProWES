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
        // No further actions to demonstrate the engine state after one tick
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int INITIAL_LIVES = 3;
        private static final int BRICK_HIT_SCORE = 100;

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
            this.paddleX = BOARD_WIDTH / 2;
            this.ballX = BOARD_WIDTH / 2;
            this.ballY = BOARD_HEIGHT / 2;
            this.ballVX = 0;
            this.ballVY = -1;
            this.score = 0;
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
            movePaddle(move);
            moveBall();
            checkBottomLoss();
            checkCollisions();
        }

        private void movePaddle(Move move) {
            switch (move) {
                case LEFT:
                    if (paddleX > 0) {
                        paddleX--;
                    }
                    break;
                case RIGHT:
                    if (paddleX < BOARD_WIDTH - 1) {
                        paddleX++;
                    }
                    break;
                case NONE:
                    // No movement
                    break;
            }
        }

        private void moveBall() {
            this.ballX += this.ballVX;
            this.ballY += this.ballVY;

            // Handle wall collisions
            if (this.ballX < 0) {
                this.ballX = 0;
                this.ballVX = -this.ballVX;
            } else if (this.ballX >= BOARD_WIDTH) {
                this.ballX = BOARD_WIDTH - 1;
                this.ballVX = -this.ballVX;
            }

            if (this.ballY <= 0) {
                this.ballY = 0;
                this.ballVY = -this.ballVY;
            }
        }

        private void checkBottomLoss() {
            if (this.ballY >= BOARD_HEIGHT) {
                this.lives--;
                repositionBallAndPaddleAfterLoss();
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            this.ballX = BOARD_WIDTH / 2;
            this.ballY = BOARD_HEIGHT / 2;
            this.ballVX = 0;
            this.ballVY = -1;
            this.paddleX = BOARD_WIDTH / 2;
        }

        private void checkCollisions() {
            handlePaddleCollision();
            handleBricks();
        }

        private void handlePaddleCollision() {
            if (this.ballY == PADDLE_Y && Math.abs(this.ballX - this.paddleX) <= 1) {
                this.ballVY = -Math.abs(this.ballVY);
                this.ballY = PADDLE_Y - 1;
            }
        }

        private void handleBricks() {
            List<int[]> bricksToRemove = new ArrayList<>();
            for (int[] brick : this.bricks) {
                int brickX = brick[0];
                int brickY = brick[1];
                int brickDurability = brick[2];

                if (this.ballX == brickX && this.ballY == brickY) {
                    brickDurability--;
                    if (brickDurability <= 0) {
                        bricksToRemove.add(brick);
                        this.score += BRICK_HIT_SCORE;
                    } else {
                        brick[2] = brickDurability;
                    }
                    this.ballVY = -this.ballVY;
                    this.ballY = brickY - 1;
                    break;
                }
            }

            this.bricks.removeAll(bricksToRemove);
            if (!bricksToRemove.isEmpty() && this.bricks.isEmpty()) {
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
            return levelCleared;
        }

        public int getBrickCount() {
            return bricks.size();
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}