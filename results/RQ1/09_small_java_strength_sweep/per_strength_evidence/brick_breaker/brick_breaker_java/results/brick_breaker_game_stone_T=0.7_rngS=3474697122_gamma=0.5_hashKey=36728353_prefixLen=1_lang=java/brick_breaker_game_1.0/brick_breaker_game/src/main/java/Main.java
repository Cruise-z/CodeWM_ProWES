import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();

        // Optional safe demo
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);

        // Example of checking game state
        System.out.println("Score: " + engine.getScore());
        System.out.println("Lives: " + engine.getLives());
        System.out.println("Level Cleared: " + engine.isLevelCleared());
        System.out.println("Brick Count: " + engine.getBrickCount());
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int BALL_START_X = 5;
        private static final int BALL_START_Y = 4;
        private static final int BALL_START_VX = 0;
        private static final int BALL_START_VY = -1;
        private static final int INITIAL_LIVES = 3;

        private int paddleX;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private List<int[]> bricks; // Each brick is represented as [x, y, durability]
        private int score;
        private int lives;
        private boolean levelCleared;

        public Engine() {
            reset();
        }

        public void reset() {
            paddleX = BOARD_WIDTH / 2;
            ballX = BALL_START_X;
            ballY = BALL_START_Y;
            ballVX = BALL_START_VX;
            ballVY = BALL_START_VY;
            bricks = new ArrayList<>();
            score = 0;
            lives = INITIAL_LIVES;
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
            // 1. Paddle move
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            } else if (move == Move.RIGHT && paddleX < BOARD_WIDTH - 1) {
                paddleX++;
            }

            // 2. Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3. Bottom loss check
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4. Wall and paddle collisions
            handleWallAndPaddle();

            // 5. Brick collision
            handleBricks();

            // 6. Score update
            updateScore();
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = BALL_START_X;
            ballY = BALL_START_Y;
            ballVX = BALL_START_VX;
            ballVY = BALL_START_VY;
            paddleX = BOARD_WIDTH / 2;
        }

        private void handleWallAndPaddle() {
            // Left wall
            if (ballX <= 0) {
                ballX = 0;
                ballVX = -ballVX;
            }
            // Right wall
            if (ballX >= BOARD_WIDTH - 1) {
                ballX = BOARD_WIDTH - 1;
                ballVX = -ballVX;
            }
            // Top wall
            if (ballY <= 0) {
                ballY = 0;
                ballVY = -ballVY;
            }
            // Paddle
            if (ballY == PADDLE_Y && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY = -ballVY;
            }
        }

        private void handleBricks() {
            boolean brickRemoved = false;
            for (int i = 0; i < bricks.size(); i++) {
                int[] brick = bricks.get(i);
                if (ballX == brick[0] && ballY == brick[1]) {
                    brick[2]--;
                    if (brick[2] <= 0) {
                        bricks.remove(i);
                        brickRemoved = true;
                        i--; // Adjust index after removal
                    }
                }
            }
            if (brickRemoved) {
                levelCleared = bricks.isEmpty();
            } else {
                levelCleared = false;
            }
        }

        private void updateScore() {
            int bricksRemoved = 0;
            for (int[] brick : bricks) {
                if (brick[2] <= 0) {
                    bricksRemoved++;
                }
            }
            score += bricksRemoved * 100;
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