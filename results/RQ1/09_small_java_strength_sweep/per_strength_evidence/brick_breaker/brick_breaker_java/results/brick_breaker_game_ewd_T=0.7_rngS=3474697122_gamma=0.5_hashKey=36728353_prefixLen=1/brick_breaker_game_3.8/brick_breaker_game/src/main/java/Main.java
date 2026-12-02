import java.util.ArrayList;
import java.util.List;

public class Main {

    public static enum Move {
        LEFT, RIGHT, NONE
    }

    public static class Engine {

        private final int boardWidth = 10;
        private final int boardHeight = 10;

        private int paddleX = 5; // Center of the board (10x10)
        private final int paddleY = 8; // Paddle always at y=8
        private int ballX = 5;
        private int ballY = 9;
        private int ballVX = 0;
        private int ballVY = -1;
        private List<int[]> bricks; // Each brick is represented as an int array [x, y, durability]
        private int score;
        private int lives;
        private boolean levelCleared;

        public Engine() {
            reset();
        }

        public void reset() {
            paddleX = 5;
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
            if (move == Move.LEFT) {
                if (paddleX > 0) {
                    paddleX -= 1;
                }
            } else if (move == Move.RIGHT) {
                if (paddleX < boardWidth - 1) {
                    paddleX += 1;
                }
            }

            // 2. Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3. Bottom loss check
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4. Wall and paddle collisions
            if (ballX < 0 || ballX >= boardWidth) {
                ballVX = -ballVX;
            }
            if (ballY < 0) {
                ballVY = -ballVY;
            }
            if (ballY == paddleY && ballX >= paddleX && ballX < paddleX + 3) { // Assuming paddle width = 3
                ballVY = -ballVY;
            }

            // 5. Brick collision/removal
            boolean brickRemovedInTick = handleBricks();

            // 6. Score update
            if (brickRemovedInTick && bricks.isEmpty()) {
                levelCleared = true;
            }
        }

        private boolean handleBricks() {
            for (int i = 0; i < bricks.size(); i++) {
                int[] brick = bricks.get(i);
                if (ballX == brick[0] && ballY == brick[1]) {
                    if (--brick[2] <= 0) {
                        bricks.remove(i);
                    }
                    score += 100;
                    return true; // Indicating a brick was removed in this tick
                }
            }
            return false;
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball above the paddle and reset its velocity
            ballX = paddleX + 1;
            ballY = paddleY - 1;
            ballVX = 0;
            ballVY = -1;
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

    public static void main(String[] args) {
        // No-IO demo
        Engine engine = new Engine();
        engine.reset();

        // Example tick to show usage:
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);

        System.out.println("Score: " + engine.getScore());
        System.out.println("Lives: " + engine.getLives());
        System.out.println("Brick Count: " + engine.getBrickCount());
        System.out.println("Level Cleared: " + engine.isLevelCleared());
    }
}