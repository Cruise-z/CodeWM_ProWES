import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Create an instance of Engine and run a safe, no-IO demo
        Engine engine = new Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 4, 0, -1);
        engine.addBrick(5, 3, 1);
        engine.tick(Move.NONE);
        // Expected: Score=100, Lives=3, LevelCleared=true, BrickCount=0
    }

    public static class Engine {
        public static final int BOARD_WIDTH = 10;
        public static final int BOARD_HEIGHT = 10;
        public static final int PADDLE_Y = 8;
        public static final int PADDLE_WIDTH = 3;

        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private int paddleX;
        private int score;
        private int lives;
        private boolean levelCleared;
        private List<int[]> bricks;

        public Engine() {
            reset();
        }

        public void reset() {
            ballX = 5;
            ballY = 7;
            ballVX = 0;
            ballVY = -1;
            paddleX = 4;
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
            // 1. Paddle move
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            } else if (move == Move.RIGHT && paddleX < BOARD_WIDTH - PADDLE_WIDTH) {
                paddleX++;
            }

            // 2. Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3. Bottom loss check
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return; // Return early to avoid further collision checks
            }

            // 4. Wall and paddle collision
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
            if (ballY == PADDLE_Y && paddleX <= ballX && ballX < paddleX + PADDLE_WIDTH) {
                ballVY = -1; // Reflect upwards
            }

            // 5. Brick collision
            for (int i = 0; i < bricks.size(); ) {
                int[] brick = bricks.get(i);
                int bx = brick[0], by = brick[1];
                if (ballX == bx && ballY == by) {
                    bricks.remove(i);
                    score += 100;
                    levelCleared = bricks.isEmpty();
                    break;
                } else {
                    i++;
                }
            }

            // 6. Score update and level cleared flag
            // Handled in brick collision step above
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
            ballX = 5;
            ballY = 7;
            ballVX = 0;
            ballVY = -1;
            paddleX = 4;
            // Lives and levelCleared should not be modified here as per the architecture contract.
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}