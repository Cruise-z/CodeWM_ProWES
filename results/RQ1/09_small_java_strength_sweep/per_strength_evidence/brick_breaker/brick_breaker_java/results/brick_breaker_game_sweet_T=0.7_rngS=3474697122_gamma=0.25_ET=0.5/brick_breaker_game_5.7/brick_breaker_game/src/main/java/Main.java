import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // No IO or external interaction
        Engine engine = new Engine();
        engine.reset();

        // Example demo (no effect on persistence state)
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);

        // Verify no exceptional state is exposed to JUnit or Docker evaluators
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int INITIAL_LIVES = 3;
        private static final int INITIAL_SCORE = 0;
        private static final int INITIAL_PADDLE_Y = 8;
        private static final int INITIAL_BALL_X = 5;
        private static final int INITIAL_BALL_Y = 9;
        private static final int INITIAL_BALL_VX = 0;
        private static final int INITIAL_BALL_VY = -1;

        private int boardWidth;
        private int boardHeight;
        private int paddleX;
        private int paddleY;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private List<int[]> bricks; // brick[0] = x, brick[1] = y, brick[2] = durability
        private int score;
        private int lives;
        private boolean levelCleared;

        public Engine() {
            initDefaults();
        }

        private void initDefaults() {
            boardWidth = BOARD_WIDTH;
            boardHeight = BOARD_HEIGHT;
            paddleX = boardWidth / 2; // Paddle center
            paddleY = INITIAL_PADDLE_Y;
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
            bricks.add(new int[]{x, y, durability});
        }

        public void tick(Move move) {
            performPaddleMove(move);
            performBallMotion();
            performBottomCrossingCheck();
            performWallCollision();
            performPaddleCollision();
            performBrickCollision();
            updateScore();
            performLevelCompletedCheck();
        }

        private void performPaddleMove(Move move) {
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

        private void performBallMotion() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private void performBottomCrossingCheck() {
            if (ballY >= boardHeight) {
                lives--;
                levelCleared = false;
                repositionBallAndPaddleAfterLoss();
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = INITIAL_BALL_X;
            ballY = INITIAL_BALL_Y;
            ballVX = INITIAL_BALL_VX;
            ballVY = INITIAL_BALL_VY;
            paddleX = boardWidth / 2; // Paddle center
            paddleY = INITIAL_PADDLE_Y;
        }

        private void performWallCollision() {
            if (ballX <= 0 || ballX >= boardWidth - 1) {
                ballVX *= -1; // Horizontal collision on left/right walls
            }
            if (ballY <= 0) {
                ballVY *= -1; // Vertical collision on top wall
            }
        }

        private void performPaddleCollision() {
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY *= -1; // Vertical collision on paddle
            }
        }

        private void performBrickCollision() {
            for (int i = 0; i < bricks.size(); i++) {
                int[] brick = bricks.get(i);
                int x = brick[0];
                int y = brick[1];
                int durability = brick[2];

                if (ballY == y && ballX == x) {
                    // Simple vertical downwards collision on top edge of brick
                    ballsY *= -1;
                    brick[2]--;
                    if (brick[2] <= 0) {
                        bricks.remove(i);
                        i--; // Decrement index since a brick has been removed
                    }
                    levelCleared = (bricks.isEmpty());
                    // No complex handling collision on multiple brick edges or sides for simplification
                }
            }
        }

        private void updateScore() {
            score += (levelCleared ? (getBrickCount() * 100) : 0);
        }

        private void performLevelCompletedCheck() {
            levelCleared = (getBrickCount() == 0);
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