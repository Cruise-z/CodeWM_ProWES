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
            this.paddleX = INITIAL_PADDLE_X;
            this.paddleY = INITIAL_PADDLE_Y;
            this.ballX = INITIAL_BALL_X;
            this.ballY = INITIAL_BALL_Y;
            this.ballVX = INITIAL_BALL_VX;
            this.ballVY = INITIAL_BALL_VY;
            this.score = 0;
            this.lives = INITIAL_LIVES;
            this.levelCleared = false;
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
            levelCleared = false;
            movePaddle(move);
            moveBall();
            checkBottomLoss();
            if (lives > 0) {
                handleWallCollisions();
                handlePaddleCollisions();
                handleBricksCollisions();
            }
        }

        private void movePaddle(Move move) {
            switch (move) {
                case LEFT:
                    if (paddleX > 0) {
                        paddleX -= 1;
                    }
                    break;
                case RIGHT:
                    if (paddleX < BOARD_WIDTH - 2) {
                        paddleX += 1;
                    }
                    break;
                case NONE:
                    // Do nothing
                    break;
            }
        }

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private void checkBottomLoss() {
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            this.paddleX = INITIAL_PADDLE_X;
            this.paddleY = INITIAL_PADDLE_Y;
            this.ballX = INITIAL_BALL_X;
            this.ballY = INITIAL_BALL_Y;
            this.ballVX = INITIAL_BALL_VX;
            this.ballVY = INITIAL_BALL_VY;
        }

        private void handleWallCollisions() {
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX = -ballVX;
            }
            if (ballY <= 0) {
                ballVY = -ballVY;
            }
        }

        private void handlePaddleCollisions() {
            if (ballY == paddleY && Math.abs(paddleX + 0.5 - ballX) < 0.5) {
                ballVY = -Math.abs(ballVY);
            }
        }

        private void handleBricksCollisions() {
            boolean brickRemoved = false;
            for (int i = 0; i < bricks.size(); i++) {
                int[] brick = bricks.get(i);
                int brickX = brick[0];
                int brickY = brick[1];
                int brickDurability = brick[2];

                if (brickY == ballY && Math.abs(brickX + 0.5 - ballX) < 0.5) {
                    brickDurability--;
                    if (brickDurability <= 0) {
                        bricks.remove(i);
                        i--;  // Adjust index due to removal
                        score += BRICK_HIT_SCORE;
                        brickRemoved = true;
                    } else {
                        bricks.set(i, new int[]{brickX, brickY, brickDurability});
                    }
                    ballVY = -Math.abs(ballVY);
                }
            }
            if (brickRemoved && bricks.isEmpty()) {
                levelCleared = true;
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