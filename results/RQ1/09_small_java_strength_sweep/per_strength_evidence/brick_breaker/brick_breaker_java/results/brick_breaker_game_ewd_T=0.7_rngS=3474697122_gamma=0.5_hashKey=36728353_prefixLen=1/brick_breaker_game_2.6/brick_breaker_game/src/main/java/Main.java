import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();

        // Optional safe demo
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);

        // No IO, no System.exit, no exceptions by contract
    }

    public static enum Move {
        LEFT, RIGHT, NONE
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;

        private int paddleX;
        private int paddleY = 8;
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
            paddleX = 4; // Center of the board
            paddleY = 8;
            ballX = 5;
            ballY = 7;
            ballVX = 0;
            ballVY = 1;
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
            // 1) Paddle move
            movePaddle(move);

            // 2) Ball motion
            moveBall();

            // 3) Bottom loss check
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4) Wall and paddle collisions
            handleWallAndPaddle();

            // 5) Brick collision/removal
            boolean brickRemoved = handleBricks();

            // 6) Score update
            if (brickRemoved) {
                score += 100;
            }

            // Level cleared state
            if (brickRemoved && bricks.isEmpty()) {
                levelCleared = true;
            } else {
                levelCleared = false;
            }
        }

        private void movePaddle(Move move) {
            if (move == Move.LEFT) {
                paddleX = Math.max(paddleX - 1, 0);
            } else if (move == Move.RIGHT) {
                paddleX = Math.min(paddleX + 1, BOARD_WIDTH - 1);
            }
        }

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;

            // Handle wall reflections
            if (ballX < 0 || ballX >= BOARD_WIDTH) {
                ballVX = -ballVX;
            }
            if (ballY < 0) {
                ballVY = -ballVY;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball to initial state
            ballX = 5;
            ballY = 7;
            ballVX = 0;
            ballVY = 1;
            // Paddle returns to center
            paddleX = 4;
            paddleY = 8;
        }

        private void handleWallAndPaddle() {
            // Top wall reflection
            if (ballY == 0) {
                ballVY = -ballVY;
            }

            // Paddle collision
            if (ballY == paddleY && ballX >= paddleX && ballX < paddleX + 3) {
                ballVY = -ballVY;
            }
        }

        private boolean handleBricks() {
            for (int i = 0; i < bricks.size(); i++) {
                int[] brick = bricks.get(i);
                int brickX = brick[0];
                int brickY = brick[1];
                int durability = brick[2];

                if (ballX == brickX && ballY == brickY) {
                    durability--;
                    if (durability <= 0) {
                        bricks.remove(i);
                    } else {
                        brick[2] = durability;
                    }
                    return true; // Brick was removed
                }
            }
            return false; // No brick was removed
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
}