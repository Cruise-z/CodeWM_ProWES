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
        // Expected: score=100, lives=3, levelCleared=true, brickCount=0
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int BRICK_POINTS = 100;

        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private int paddleX;
        private int score;
        private int lives;
        private boolean levelCleared;
        private List<int[]> bricks; // Each brick is represented as [x, y, durability]

        public Engine() {
            reset();
        }

        public void reset() {
            ballX = BOARD_WIDTH / 2;
            ballY = BOARD_HEIGHT / 2;
            ballVX = 1;
            ballVY = 1;
            paddleX = BOARD_WIDTH / 2;
            score = 0;
            lives = 3;
            levelCleared = false;
            bricks = new ArrayList<>();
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
            // 1) Paddle move
            handlePaddleMove(move);

            // 2) Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3) Bottom loss check
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4) Wall and paddle collisions
            handleWallCollisions();
            handlePaddleCollision();

            // 5) Brick collision
            handleBrickCollision();

            // 6) Score update and level cleared check
            updateScoreAndLevelCleared();
        }

        private void handlePaddleMove(Move move) {
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            } else if (move == Move.RIGHT && paddleX < BOARD_WIDTH - 1) {
                paddleX++;
            }
        }

        private void handleWallCollisions() {
            if (ballX < 0) {
                ballX = 0;
                ballVX *= -1;
            } else if (ballX >= BOARD_WIDTH) {
                ballX = BOARD_WIDTH - 1;
                ballVX *= -1;
            }

            if (ballY < 0) {
                ballY = 0;
                ballVY *= -1;
            }
        }

        private void handlePaddleCollision() {
            if (ballY == PADDLE_Y && ballX >= paddleX && ballX < paddleX + 3) {
                ballVY *= -1;
            }
        }

        private void handleBrickCollision() {
            for (int i = 0; i < bricks.size(); i++) {
                int[] brick = bricks.get(i);
                int brickX = brick[0];
                int brickY = brick[1];
                int durability = brick[2];

                if (ballX >= brickX && ballX < brickX + 1 && ballY == brickY) {
                    bricks.remove(i);
                    ballVY *= -1;
                    break;
                }
            }
        }

        private void updateScoreAndLevelCleared() {
            if (bricks.isEmpty()) {
                levelCleared = true;
            }

            for (int i = 0; i < bricks.size(); i++) {
                int[] brick = bricks.get(i);
                if (ballX >= brick[0] && ballX < brick[0] + 1 && ballY == brick[1]) {
                    bricks.remove(i);
                    score += BRICK_POINTS;
                    levelCleared = bricks.isEmpty();
                    break;
                }
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = BOARD_WIDTH / 2;
            ballY = BOARD_HEIGHT / 2;
            ballVX = 1;
            ballVY = 1;
            paddleX = BOARD_WIDTH / 2;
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