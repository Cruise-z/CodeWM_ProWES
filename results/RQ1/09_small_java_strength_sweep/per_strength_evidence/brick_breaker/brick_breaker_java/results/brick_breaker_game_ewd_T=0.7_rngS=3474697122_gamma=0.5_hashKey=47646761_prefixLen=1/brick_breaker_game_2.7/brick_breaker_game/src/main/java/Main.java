
import java.util.ArrayList;
import java.util.List;

public class Main {

    public enum Move {
        LEFT, RIGHT, NONE
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;

        private int paddleX;
        private static final int PADDLE_Y = 8;

        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;

        private final List<Brick> bricks;
        private int score;
        private int lives;
        private boolean levelCleared;

        public Engine() {
            bricks = new ArrayList<>();
            reset();
        }

        public void reset() {
            paddleX = BOARD_WIDTH / 2 - 1; // Center the paddle
            ballX = BOARD_WIDTH / 2 - 1;   // Start the ball centered
            ballY = PADDLE_Y - 1;          // One cell above the paddle
            ballVX = 0;
            ballVY = -1;                   // Move upwards initially

            bricks.clear();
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
            bricks.add(new Brick(x, y, durability));
        }

        public void tick(Move move) {
            // 1. Paddle movement
            switch (move) {
                case LEFT:
                    paddleX = Math.max(0, paddleX - 1);
                    break;
                case RIGHT:
                    paddleX = Math.min(BOARD_WIDTH - 2, paddleX + 1);
                    break;
                default: // NONE
                    break;
            }

            // 2. Ball movement
            int nextBallX = ballX + ballVX;
            int nextBallY = ballY + ballVY;

            // 3. Bottom loss check
            if (nextBallY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4. Wall and paddle collision handling
            if (nextBallX < 0 || nextBallX > BOARD_WIDTH - 1) {
                ballVX *= -1; // Reverse horizontal direction on hitting left/right walls
            }
            if (nextBallY < 0) {
                ballVY *= -1; // Reverse vertical direction on hitting top wall
            }
            if (nextBallY == PADDLE_Y && nextBallX >= paddleX && nextBallX <= paddleX + 1) {
                ballVY *= -1; // Reverse vertical direction on hitting paddle
            }

            // Update ball position
            ballX = nextBallX;
            ballY = nextBallY;

            // 5. Brick collision handling
            boolean brickRemovedInThisTick = false;
            for (int i = bricks.size() - 1; i >= 0; i--) {
                Brick brick = bricks.get(i);
                if (brick.collidesWith(ballX, ballY)) {
                    brick.durability--;

                    if (brick.durability <= 0) {
                        bricks.remove(brick);
                        brickRemovedInThisTick = true;
                        score += 100;
                    }
                }
            }

            // 6. Level completion check and score update
            if (brickRemovedInThisTick && bricks.isEmpty()) {
                levelCleared = true;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball centered and slightly above the paddle
            ballX = paddleX + 1;
            ballY = PADDLE_Y - 1;
            ballVY = -1; // Move upwards after losing a life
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

        private static class Brick {
            int x;
            int y;
            int durability;

            Brick(int x, int y, int durability) {
                this.x = x;
                this.y = y;
                this.durability = durability;
            }

            boolean collidesWith(int ballX, int ballY) {
                return ballX == x && ballY == y;
            }
        }
    }

    public static void main(String[] args) {
        // Safe, no-IO demo
        Engine engine = new Engine();

        // Example setup for a safe demo
        engine.reset();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);
        System.out.println("Score: " + engine.getScore()); // Expected output: 100
        System.out.println("Lives: " + engine.getLives()); // Expected output: 3
        System.out.println("Bricks: " + engine.getBrickCount()); // Expected output: 0
        System.out.println("Level Cleared: " + engine.isLevelCleared()); // Expected output: true
    }
}