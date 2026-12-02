import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        // Optional safe demo
        engine.setBall(5, 5, 1, -1);
        engine.tick(Move.NONE);
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int BALL_DEFAULT_X = 5;
        private static final int BALL_DEFAULT_Y = 7;
        private static final int BALL_DEFAULT_VX = 0;
        private static final int BALL_DEFAULT_VY = -1;

        private int paddleX;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private List<int[]> bricks;
        private int score;
        private int lives;
        private boolean levelCleared;

        public Engine() {
            reset();
        }

        public void reset() {
            paddleX = BOARD_WIDTH / 2;
            ballX = BALL_DEFAULT_X;
            ballY = BALL_DEFAULT_Y;
            ballVX = BALL_DEFAULT_VX;
            ballVY = BALL_DEFAULT_VY;
            bricks = new ArrayList<>();
            score = 0;
            lives = 3;
            levelCleared = false;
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
            bricks.add(new int[]{x, y, durability});
        }

        public void tick(Move move) {
            movePaddle(move);
            moveBall();
            checkBottomLoss();
            handleWallAndPaddleCollisions();
            handleBricks();
            updateScoreAndLevelState();
        }

        private void movePaddle(Move move) {
            switch (move) {
                case LEFT:
                    if (paddleX > 0) paddleX--;
                    break;
                case RIGHT:
                    if (paddleX < BOARD_WIDTH - 1) paddleX++;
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

        private void checkBottomLoss() {
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                if (lives > 0) {
                    repositionBallAndPaddleAfterLoss();
                }
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = BALL_DEFAULT_X;
            ballY = BALL_DEFAULT_Y;
            ballVX = BALL_DEFAULT_VX;
            ballVY = BALL_DEFAULT_VY;
            paddleX = BOARD_WIDTH / 2;
        }

        private void handleWallAndPaddleCollisions() {
            // Left wall collision
            if (ballX <= 0) {
                ballVX = Math.abs(ballVX);
            }
            // Right wall collision
            if (ballX >= BOARD_WIDTH - 1) {
                ballVX = -Math.abs(ballVX);
            }
            // Top wall collision
            if (ballY <= 0) {
                ballVY = Math.abs(ballVY);
            }
            // Paddle collision
            if (ballY == PADDLE_Y && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY = -Math.abs(ballVY);
            }
        }

        private void handleBricks() {
            List<int[]> remainingBricks = new ArrayList<>();
            for (int[] brick : bricks) {
                int brickX = brick[0];
                int brickY = brick[1];
                int durability = brick[2];
                if (ballX >= brickX && ballX <= brickX && ballY == brickY) {
                    durability--;
                    if (durability > 0) {
                        remainingBricks.add(new int[]{brickX, brickY, durability});
                    } else {
                        score += 100;
                        levelCleared = bricks.size() == 1;
                    }
                } else {
                    remainingBricks.add(brick);
                }
            }
            bricks = remainingBricks;
        }

        private void updateScoreAndLevelState() {
            // No additional updates needed beyond brick collision handling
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
        LEFT,
        RIGHT,
        NONE
    }
}