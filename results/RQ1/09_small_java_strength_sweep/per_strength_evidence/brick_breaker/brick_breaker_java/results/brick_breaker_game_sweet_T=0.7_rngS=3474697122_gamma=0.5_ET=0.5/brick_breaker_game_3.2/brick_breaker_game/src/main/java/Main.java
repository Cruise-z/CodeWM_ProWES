import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Start a safe, no-IO demo and return normally without exceptions
        Engine engine = new Engine();
        engine.reset();

        // Optional safe demo: clearBricks(), setBall(safe), tick(NONE)
        engine.clearBricks();
        engine.setBall(5, 4, 0, -1);
        engine.addBrick(5, 3, 1);
        engine.tick(Move.NONE);

        // Example of getting the score and lives for demonstration
        System.out.println("Score: " + engine.getScore());
        System.out.println("Lives: " + engine.getLives());
        System.out.println("Brick Count: " + engine.getBrickCount());
        System.out.println("Level Cleared: " + engine.isLevelCleared());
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
        private List<int[]> bricks; // Each brick is represented as an array [x, y, durability]

        public Engine() {
            bricks = new ArrayList<>();
            reset();
        }

        public void reset() {
            ballX = BOARD_WIDTH / 2;
            ballY = BOARD_HEIGHT - 2;
            ballVX = 0;
            ballVY = -1;
            paddleX = (BOARD_WIDTH / 2) - 1; // Paddle centered
            score = 0;
            lives = INITIAL_LIVES;
            levelCleared = false;
            bricks.clear();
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
            levelCleared = false;

            // 1) Move the paddle
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            } else if (move == Move.RIGHT && paddleX < BOARD_WIDTH - 2) {
                paddleX++;
            }

            // 2) Advance the ball
            ballX += ballVX;
            ballY += ballVY;

            // 3) Handle bottom-crossing life loss
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4) Handle wall collisions
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX *= -1;
            }
            if (ballY <= 0) {
                ballVY *= -1;
            }

            // 5) Handle paddle collision
            if (ballY == PADDLE_Y && ballX >= paddleX && ballX < paddleX + 2) {
                ballVY *= -1;
            }

            // 6) Handle brick collisions
            List<int[]> bricksToRemove = new ArrayList<>();
            for (int[] brick : bricks) {
                int brickX = brick[0];
                int brickY = brick[1];
                int durability = brick[2];

                if (ballX == brickX && ballY == brickY) {
                    if (durability > 1) {
                        brick[2]--; // Reduce brick durability
                    } else {
                        bricksToRemove.add(brick);
                    }
                    levelCleared = bricks.size() == 1; // Check if this tick clears the level
                    score += 100;
                    break;
                }
            }
            bricks.removeAll(bricksToRemove);

            // 7) Check if all bricks are removed in this tick
            if (bricks.isEmpty()) {
                levelCleared = true;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = BOARD_WIDTH / 2;
            ballY = BOARD_HEIGHT - 2;
            ballVX = 0;
            ballVY = -1;
            paddleX = (BOARD_WIDTH / 2) - 1; // Paddle centered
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