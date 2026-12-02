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
                ballVY = -ballVY; // Reverse vertical direction on hit with paddle
                ballVX = paddleX - ballX == 0 ? 0 : paddleX - ballX < 0 ? 1 : -1; // Adjust horizontal speed
            }

            // 5. Brick collision
            for (int i = 0; i < bricks.size(); i++) {
                int[] brick = bricks.get(i);
                int bx = brick[0];
                int by = brick[1];
                int durability = brick[2];

                if (ballX == bx && ballY == by && durability > 0) {
                    durability--;
                    if (durability == 0) {
                        bricks.remove(i);
                    } else {
                        brick[2] = durability;
                        i--; // Account for the removed brick in the loop
                    }

                    score += 100;

                    if (bricks.isEmpty()) {
                        levelCleared = true;
                        return;
                    }

                    break; // Assume ball can only destroy one brick per tick
                }
            }

            // 6. Score update is handled in collision section
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball to above paddle in center
            ballX = paddleX;
            ballY = paddleY - 1;
            // Reverse vertical direction
            ballVY = -ballVY;
            // Ensure no horizontal velocity
            ballVX = 0;

            // Level not cleared on life loss
            levelCleared = false;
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
        // Run a simple demo
        Engine engine = new Engine();

        engine.addBrick(5, 3, 1); // One brick in the center
        engine.setBall(5, 4, 0, -1); // Ball positioned above brick moving downward

        System.out.println("Initial state: Lives = " + engine.getLives() +
                           ", Score = " + engine.getScore() +
                           ", Bricks remaining = " + engine.getBrickCount());
        engine.tick(Move.NONE); // Ball hits the brick and bounces

        System.out.println("After brick hit tick: Lives = " + engine.getLives() +
                           ", Score = " + engine.getScore() +
                           ", Bricks remaining = " + engine.getBrickCount());

        engine.addBrick(5, 3, 1); // Re-add the brick
        engine.setBall(5, 9, 0, 1); // Ball positioned at the bottom ready to drop
        System.out.println("Ball ready to drop: Lives = " + engine.getLives() +
                           ", Score = " + engine.getScore() +
                           ", Bricks remaining = " + engine.getBrickCount());
        engine.tick(Move.NONE); // Ball falls off screen

        System.out.println("After ball drop tick: Lives = " + engine.getLives() +
                           ", Score = " + engine.getScore() +
                           ", Bricks remaining = " + engine.getBrickCount());
    }
}