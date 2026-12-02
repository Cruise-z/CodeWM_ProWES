import java.util.ArrayList;
import java.util.List;

public class Main {
    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int DEFAULT_BALL_X = 5;
        private static final int DEFAULT_BALL_Y = 9;
        private static final int DEFAULT_BALL_VX = 0;
        private static final int DEFAULT_BALL_VY = -1;

        private int boardWidth;
        private int boardHeight;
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
            boardWidth = BOARD_WIDTH;
            boardHeight = BOARD_HEIGHT;
            paddleX = boardWidth / 2; // Center the paddle
            ballX = DEFAULT_BALL_X;
            ballY = DEFAULT_BALL_Y;
            ballVX = DEFAULT_BALL_VX;
            ballVY = DEFAULT_BALL_VY;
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
            levelCleared = false;

            // 1) Paddle move
            if (move == Move.LEFT) {
                if (paddleX > 0) {
                    paddleX--;
                }
            } else if (move == Move.RIGHT) {
                if (paddleX < boardWidth - 1) {
                    paddleX++;
                }
            }

            // 2) Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3) Bottom loss check (ballY >= 10) decrements lives and returns without calling public reset(),
            // only private repositioning
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4) Wall (left/right/top) and paddle collisions
            handleWallAndPaddle();

            // 5) Brick collision/removal
            handleBricks();

            // 6) Score update (+100 per removed brick in this tick)
            if (levelCleared) {
                score += 100 * (boardWidth * boardHeight - getBrickCount());
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = DEFAULT_BALL_X;
            ballY = DEFAULT_BALL_Y;
            ballVX = DEFAULT_BALL_VX;
            ballVY = DEFAULT_BALL_VY;
            paddleX = boardWidth / 2; // Center the paddle
        }

        private void handleWallAndPaddle() {
            if (ballX <= 0 || ballX >= boardWidth - 1) {
                ballVX *= -1; // Reverse horizontal direction
            }
            if (ballY <= 0) {
                ballVY *= -1; // Reverse vertical direction
            }
            if (ballY == PADDLE_Y && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY *= -1; // Reverse vertical direction
            }
        }

        private void handleBricks() {
            List<int[]> removedBricks = new ArrayList<>();
            for (int[] brick : bricks) {
                if (ballX == brick[0] && ballY == brick[1]) {
                    if (brick[2] > 0) {
                        brick[2]--; // Decrease durability
                    }
                    if (brick[2] == 0) {
                        removedBricks.add(brick);
                    }
                }
            }
            bricks.removeAll(removedBricks);
            if (!removedBricks.isEmpty()) {
                levelCleared = bricks.isEmpty();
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
    }

    public enum Move {
        LEFT,
        RIGHT,
        NONE
    }

    public static void main(String[] args) {
        // Safe, no-IO demo that returns normally without exceptions
        Engine engine = new Engine();
        engine.reset();
        engine.setBall(5, 4, 0, -1); // Setup a deterministic test case for a brick hit
        engine.addBrick(5, 3, 1); // Add a single brick at (5, 3) with durability 1
        engine.tick(Move.NONE); // Perform one tick to trigger the brick hit and score update

        // Output to verify the expected results
        System.out.println("Score: " + engine.getScore()); // Expected: 100
        System.out.println("Lives: " + engine.getLives()); // Expected: 3
        System.out.println("Level Cleared: " + engine.isLevelCleared()); // Expected: true
        System.out.println("Brick Count: " + engine.getBrickCount()); // Expected: 0
    }
}