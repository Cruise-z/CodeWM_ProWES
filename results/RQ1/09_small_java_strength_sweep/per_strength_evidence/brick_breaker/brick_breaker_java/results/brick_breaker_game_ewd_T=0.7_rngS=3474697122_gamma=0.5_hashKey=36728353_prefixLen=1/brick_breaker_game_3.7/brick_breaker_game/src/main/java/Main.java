import java.util.ArrayList;
import java.util.List;

public class Main {

    public static enum Move {
        LEFT, RIGHT, NONE
    }

    public static class Engine {

        private final int boardWidth = 10;
        private final int boardHeight = 10;

        private int paddleX = 5; // Center of the board
        private final int paddleY = 8;

        private int ballX = 5;   // Center of the board, above paddle
        private int ballY = 7;
        private int ballVX = 0;  // Initial velocity, not moving
        private int ballVY = 1;  // Ball moves down initially

        private final List<int[]> bricks = new ArrayList<>(); // Each brick is represented as [x, y, durability]
        private int score = 0;
        private int lives = 3;
        private boolean levelCleared = false;

        public Engine() {
            reset();
        }

        public void reset() {
            paddleX = 5;
            score = 0;
            lives = 3;
            levelCleared = false;
            bricks.clear();
            // Ball is set above the paddle in a default position
            ballX = 5;
            ballY = 7;
            ballVX = 0;
            ballVY = 1;
        }

        public void setBall(int x, int y, int vx, int vy) {
            this.ballX = x;
            this.ballY = y;
            this.ballVX = vx;
            this.ballVY = vy;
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
            } else if (move == Move.RIGHT && paddleX < boardWidth - 1) {
                paddleX++;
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
            if (ballX < 0) {  // Left wall
                ballX = 0;
                ballVX = -ballVX;
            } else if (ballX >= boardWidth) {  // Right wall
                ballX = boardWidth - 1;
                ballVX = -ballVX;
            } else if (ballY == 0) {  // Top wall
                ballVY = -ballVY;
            } else if (ballY == paddleY && ballX >= paddleX && ballX < paddleX + 3) {  // Paddle
                ballVY = -ballVY;  // Reverse vertical direction
                if (ballX == paddleX) {  // Hit on left edge
                    ballVX = -Math.abs(ballVX);
                } else if (ballX == paddleX + 2) {  // Hit on right edge
                    ballVX = Math.abs(ballVX);
                }
            }

            // 5. Brick collision
            List<int[]> bricksToRemove = new ArrayList<>();
            for (int[] brick : bricks) {
                int bx = brick[0];
                int by = brick[1];
                int durability = brick[2];

                if (ballX == bx && ballY == by && durability > 0) {
                    durability--;
                    if (durability <= 0) {
                        bricksToRemove.add(brick);
                    } else {
                        brick[2] = durability;
                    }

                    score += 100;

                    // Reverse direction
                    if (ballX == bx || ballX == bx + 1) {  // Hit on side
                        ballVX = -ballVX;
                    } else {  // Hit on top/bottom
                        ballVY = -ballVY;
                    }

                    break;  // Assume ball hits only one brick per tick
                }
            }

            bricks.removeAll(bricksToRemove);

            // 6. Level completion check
            if (bricks.isEmpty()) {
                levelCleared = true;
            } else {
                levelCleared = false;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball above paddle in a default position
            ballX = paddleX;
            ballY = paddleY - 1;
            ballVX = 0;
            ballVY = 1;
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
        // Start a safe, no-IO demo
        Engine engine = new Engine();

        // Example of resetting game and running a tick
        engine.reset();

        // Example of deterministic brick-hit scenario
        engine.addBrick(5, 3, 1);  // One brick at (5,3)
        engine.setBall(5, 4, 0, -1);  // Ball at (5,4) with velocity (0,-1)
        engine.tick(Move.NONE);  // One tick

        System.out.println("After brick hit - Score: " + engine.getScore() +
                           ", Lives: " + engine.getLives() +
                           ", Level Cleared: " + engine.isLevelCleared() +
                           ", Brick Count: " + engine.getBrickCount());

        // Example of deterministic bottom-crossing scenario
        engine.reset();  // New game
        engine.clearBricks();  // No bricks
        engine.setBall(5, 9, 0, 1);  // Ball at (5,9) with velocity (0,+1)
        engine.tick(Move.NONE);  // One tick

        System.out.println("After ball drop - Score: " + engine.getScore() +
                           ", Lives: " + engine.getLives() +
                           ", Level Cleared: " + engine.isLevelCleared());
    }
}