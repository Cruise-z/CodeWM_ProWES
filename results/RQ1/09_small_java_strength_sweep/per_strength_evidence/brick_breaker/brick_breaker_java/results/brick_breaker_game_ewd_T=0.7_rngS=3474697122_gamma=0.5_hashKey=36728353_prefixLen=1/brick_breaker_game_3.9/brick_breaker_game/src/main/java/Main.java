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
            if (ballY == paddleY && ballX >= paddleX - 1 && ballX <= paddleX + 1) {
                ballVY = -ballVY; // Reverse vertical direction on collision
                ballVX += (ballX - paddleX) * -0.5; // Adjust horizontal velocity based on hit point
                if (ballVX == 0) {
                    ballVX = 1; // Ensure movement in x
                }
            }

            // 5. Brick collision
            for (int i = 0; i < bricks.size(); i++) {
                int[] brick = bricks.get(i);
                if (ballX == brick[0] && ballY == brick[1]) {
                    if (--brick[2] <= 0) {
                        bricks.remove(i); // Remove brick if durability drops to zero
                    }
                    score += 100; // Increase score for hitting a brick
                    levelCleared = bricks.isEmpty(); // Check if all bricks are gone
                    if (levelCleared) break; // No need to check other bricks in this tick
                }
            }

            // 6. Score update
            // Already updated score and levelCleared in the brick collision section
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
            // Reposition ball above paddle in the center
            ballX = paddleX;
            ballY = paddleY - 1;
            // Ensure a downwards motion after loss
            if (ballVY >= 0) {
                ballVY = -ballVY;
            }
            // Ensure horizontal motion after loss
            if (ballVX == 0) {
                ballVX = 1;
            }
            // Do not alter score, lives, or levelCleared here
        }
    }

    public static void main(String[] args) {
        // Start a simple demo
        Engine engine = new Engine();
        engine.reset();

        // Example of deterministic brick_hit fixture:
        engine.addBrick(5, 3, 1); // One brick at (5,3) with durability 1
        engine.setBall(5, 4, 0, -1); // Ball at (5,4) with velocity (0,-1)
        engine.tick(Move.NONE); // Perform one tick with no movement

        System.out.printf("After brick hit tick:\n");
        System.out.printf("Score: %d\n", engine.getScore());
        System.out.printf("Lives: %d\n", engine.getLives());
        System.out.printf("Brick Count: %d\n", engine.getBrickCount());
        System.out.printf("Level Cleared: %b\n", engine.isLevelCleared());

        engine.reset();

        // Example of deterministic bottom-crossing fixture:
        engine.clearBricks(); // No bricks on board
        engine.setBall(5, 9, 0, 1); // Ball at (5,9) with velocity (0,+1)
        engine.tick(Move.NONE); // Perform one tick with no movement

        System.out.printf("After ball drop tick:\n");
        System.out.printf("Lives: %d\n", engine.getLives());
        System.out.printf("Score: %d\n", engine.getScore());
        System.out.printf("Brick Count: %d\n", engine.getBrickCount());
        System.out.printf("Level Cleared: %b\n", engine.isLevelCleared());
    }
}