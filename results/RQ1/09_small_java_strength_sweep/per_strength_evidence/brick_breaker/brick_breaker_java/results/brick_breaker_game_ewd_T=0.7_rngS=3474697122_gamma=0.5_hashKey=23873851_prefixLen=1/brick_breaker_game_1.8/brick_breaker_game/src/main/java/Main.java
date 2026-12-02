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
            this.ballY = BOARD_HEIGHT - 3;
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
            levelCleared = false;
            movePaddle(move);
            moveBall();
            checkBottomCrossing();
            handleWallCollisions();
            handlePaddleCollision();
            handleBricks();
            updateScoreAndLives();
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
            ballX += ballVX;
            ballY += ballVY;
        }

        private void checkBottomCrossing() {
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }
        }

        private void handleWallCollisions() {
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX = -ballVX;
            }
            if (ballY <= 0) {
                ballVY = -ballVY;
            }
        }

        private void handlePaddleCollision() {
            if (ballY == PADDLE_Y && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY = -ballVY;
            }
        }

        private void handleBricks() {
            List<int[]> bricksToRemove = new ArrayList<>();
            for (int[] brick : bricks) {
                int brickX = brick[0];
                int brickY = brick[1];
                int durability = brick[2];
                if (ballX == brickX && ballY == brickY) {
                    durability--;
                    if (durability <= 0) {
                        bricksToRemove.add(brick);
                        levelCleared = bricks.isEmpty();
                    } else {
                        brick[2] = durability;
                    }
                    ballVY = -ballVY;
                    break;
                }
            }
            bricks.removeAll(bricksToRemove);
        }

        private void updateScoreAndLives() {
            if (bricks.isEmpty() && levelCleared) {
                score += BRICK_HIT_SCORE * bricks.size();
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            if (lives > 0) {
                setBall(BOARD_WIDTH / 2, BOARD_HEIGHT - 3, 0, -1);
                paddleX = BOARD_WIDTH / 2;
            }
        }
    }

    public enum Move {
        LEFT,
        RIGHT,
        NONE
    }
}