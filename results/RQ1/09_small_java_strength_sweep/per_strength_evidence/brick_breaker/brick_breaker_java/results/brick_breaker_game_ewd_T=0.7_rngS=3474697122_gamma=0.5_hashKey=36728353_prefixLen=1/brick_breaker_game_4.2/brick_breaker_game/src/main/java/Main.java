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
        private int ballVY = 0;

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

        public int getScore() {
            return score;
        }

        public int getLives() {
            return lives;
        }

        public int getBrickCount() {
            return bricks.size();
        }

        public boolean isLevelCleared() {
            return levelCleared;
        }

        public void tick(Move move) {
            // 1. Paddle move
            movePaddle(move);

            // 2. Ball motion
            moveBall();

            // 3. Bottom loss check
            if (ballY >= 10) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                if (!bricks.isEmpty()) {
                    levelCleared = false;
                }
                return;
            }

            // 4. Wall and paddle collisions
            handleWallAndPaddle();

            // 5. Brick collision/removal
            List<int[]> bricksToRemove = new ArrayList<>();
            for (int[] brick : bricks) {
                if (ballX == brick[0] && ballY == brick[1]) {
                    if (--brick[2] <= 0) {
                        bricksToRemove.add(brick);
                    }
                    score += 100;
                }
            }
            bricks.removeAll(bricksToRemove);

            // 6. Score update and level completion check
            if (!bricksToRemove.isEmpty() && bricks.isEmpty()) {
                levelCleared = true;
            }
        }

        private void movePaddle(Move move) {
            if (move == Move.LEFT) {
                if (paddleX > 0) {
                    paddleX--;
                }
            } else if (move == Move.RIGHT) {
                if (paddleX < boardWidth - 1) {
                    paddleX++;
                }
            }
            // Move.NONE does nothing
        }

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;

            // Handle left/right boundary reflection
            if (ballX < 0 || ballX >= boardWidth) {
                ballVX = -ballVX;
            }

            // Handle top boundary reflection
            if (ballY < 0) {
                ballVY = -ballVY;
            }
        }

        private void handleWallAndPaddle() {
            // Handle paddle collision
            if (ballY == paddleY && ballX == paddleX) {
                ballVY = -ballVY;
            } else if (ballY == paddleY && ballX == paddleX + ballVX) {
                ballVY = -ballVY;
            } else if (ballY == paddleY - ballVY && ballX == paddleX) {
                ballVY = -ballVY;
            } else if (ballY == paddleY - ballVY && ballX == paddleX + ballVX) {
                ballVY = -ballVY;
            }

            // Handle left/right boundary reflection again after potential paddle bounce
            if (ballX < 0 || ballX >= boardWidth) {
                ballVX = -ballVX;
            }

            // Handle top boundary reflection again after potential paddle bounce
            if (ballY < 0) {
                ballVY = -ballVY;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball to initial position with a default upward motion
            setBall(5, 9, 0, -1);
            // Reposition paddle back to initial position
            paddleX = 5;
            // No need to touch lives, score, or levelCleared here
        }
    }

    public static void main(String[] args) {
        // Start a safe no-IO demo
        Engine engine = new Engine();
        engine.addBrick(5, 3, 1); // One brick in center
        engine.setBall(5, 4, 0, -1); // Ball positioned above brick moving downward
        engine.tick(Move.NONE); // Perform one tick with no movement

        System.out.println("Score: " + engine.getScore());
        System.out.println("Lives: " + engine.getLives());
        System.out.println("Brick Count: " + engine.getBrickCount());
        System.out.println("Level Cleared: " + engine.isLevelCleared());
        System.out.println("Ball position: (" + engine.ballX + ", " + engine.ballY + ")");

        engine.reset(); // Reset game
    }
}