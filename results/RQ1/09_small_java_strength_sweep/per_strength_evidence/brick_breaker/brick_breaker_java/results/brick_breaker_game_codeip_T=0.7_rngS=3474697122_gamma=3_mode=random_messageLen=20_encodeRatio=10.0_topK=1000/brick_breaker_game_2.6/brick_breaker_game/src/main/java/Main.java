import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Safe, no-IO demo that returns normally without exceptions
        Engine engine = new Engine();
        engine.reset();
        engine.tick(Move.NONE);
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int INITIAL_LIVES = 3;

        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private int paddleX;
        private int score;
        private int lives;
        private boolean levelCleared;
        private List<int[]> bricks; // Each brick represented as [x, y, durability]

        public Engine() {
            reset();
        }

        public void reset() {
            ballX = BOARD_WIDTH / 2;
            ballY = BOARD_HEIGHT - 3;
            ballVX = 0;
            ballVY = 1;
            paddleX = BOARD_WIDTH / 2;
            score = 0;
            lives = INITIAL_LIVES;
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
                levelCleared = false;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4) Wall and paddle collisions
            handleWallAndPaddle();

            // 5) Brick collision
            handleBricks();

            // 6) Score update and level cleared check
            if (bricks.isEmpty()) {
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

        private void handlePaddleMove(Move move) {
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            } else if (move == Move.RIGHT && paddleX < BOARD_WIDTH - 1) {
                paddleX++;
            }
        }

        private void handleWallAndPaddle() {
            // Handle left and right walls
            if (ballX < 0) {
                ballX = 0;
                ballVX *= -1;
            } else if (ballX >= BOARD_WIDTH) {
                ballX = BOARD_WIDTH - 1;
                ballVX *= -1;
            }

            // Handle top wall
            if (ballY <= 0) {
                ballY = 0;
                ballVY *= -1;
            }

            // Handle paddle collision
            if (ballY == PADDLE_Y && Math.abs(ballX - paddleX) <= 1) {
                ballVY *= -1;
            }
        }

        private void handleBricks() {
            for (int i = 0; i < bricks.size(); ) {
                int[] brick = bricks.get(i);
                int brickX = brick[0];
                int brickY = brick[1];
                int durability = brick[2];

                if (ballX == brickX && ballY == brickY) {
                    bricks.remove(i);
                    score += 100;
                    ballVY *= -1; // Bounce the ball after hitting a brick
                } else {
                    i++;
                }
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = BOARD_WIDTH / 2;
            ballY = BOARD_HEIGHT - 3;
            ballVX = 0;
            ballVY = 1;
            paddleX = BOARD_WIDTH / 2;
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}