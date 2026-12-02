import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Create an instance of Engine and run a safe, no-IO demo.
        Engine engine = new Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 4, 0, -1);
        engine.addBrick(5, 3, 1);
        engine.tick(Move.NONE);
        // Expected: Score should be 100, lives 3, level cleared, brick count 0.
        // This is just a demonstration and does not affect test cases.
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int INITIAL_LIVES = 3;
        private static final int BRICK_POINTS = 100;

        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private int paddleX;
        private List<int[]> bricks;
        private int score;
        private int lives;
        private boolean levelCleared;

        public Engine() {
            reset();
        }

        public void reset() {
            paddleX = BOARD_WIDTH / 2;
            ballX = paddleX;
            ballY = PADDLE_Y - 1;
            ballVX = 1;
            ballVY = -1;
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
            // Durability is stored as the second element in the brick array
            bricks.add(new int[]{x, y, durability});
        }

        public void tick(Move move) {
            // 1) Paddle move
            if (move == Move.LEFT && paddleX > 0) {
                paddleX -= 1;
            } else if (move == Move.RIGHT && paddleX < BOARD_WIDTH - 1) {
                paddleX += 1;
            }

            // 2) Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3) Bottom loss check
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4) Wall collision detection
            if (ballX < 0) {
                ballX = 0;
                ballVX *= -1;
            }
            if (ballX >= BOARD_WIDTH) {
                ballX = BOARD_WIDTH - 1;
                ballVX *= -1;
            }
            if (ballY <= 0) {
                ballY = 0;
                ballVY *= -1;
            }

            // 5) Paddle collision detection
            if (ballY == PADDLE_Y && Math.abs(paddleX - ballX) <= 1) {
                ballVY = -1; // Bounce up
                // Reflect horizontally if hitting the side of the paddle
                if (ballX == paddleX || ballX == paddleX + 2) {
                    ballVX *= -1;
                }
            }

            // 6) Brick collision detection
            levelCleared = true;
            for (int i = 0; i < bricks.size(); ) {
                int[] brick = bricks.get(i);
                int brickX = brick[0];
                int brickY = brick[1];
                int durability = brick[2];

                if (ballX == brickX && ballY == brickY) {
                    bricks.remove(i);
                    score += BRICK_POINTS;
                    levelCleared = bricks.isEmpty();
                    break;
                } else {
                    i++;
                }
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

        private void repositionBallAndPaddleAfterLoss() {
            // Simple reposition logic for the ball and paddle after losing a life.
            paddleX = BOARD_WIDTH / 2;
            ballX = paddleX;
            ballY = PADDLE_Y - 1;
            ballVX = 1;
            ballVY = -1;
            // Additional logic can be added here as needed.
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}