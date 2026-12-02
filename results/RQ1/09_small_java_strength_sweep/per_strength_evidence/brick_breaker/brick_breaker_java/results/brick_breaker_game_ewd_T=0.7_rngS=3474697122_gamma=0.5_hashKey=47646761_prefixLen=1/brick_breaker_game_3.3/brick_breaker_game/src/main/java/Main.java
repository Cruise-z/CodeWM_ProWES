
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
            ballVX = -1;                   // Move diagonally left-up
            ballVY = -1;                   // Move diagonally left-up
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
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            } else if (move == Move.RIGHT && paddleX < BOARD_WIDTH - 2) {
                paddleX++;
            }

            // 2. Ball movement
            int newBallX = ballX + ballVX;
            int newBallY = ballY + ballVY;

            // 3. Bottom boundary crossing
            if (newBallY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4. Wall collisions
            if (newBallX < 0 || newBallX >= BOARD_WIDTH) {
                ballVX *= -1;  // Reverse horizontal direction
            }
            if (newBallY < 0) {
                ballVY *= -1;  // Reverse vertical direction
            }

            // Paddle collision
            if (newBallY == PADDLE_Y && newBallX >= paddleX && newBallX <= paddleX + 1) {
                ballVY *= -1;  // Reverse vertical direction due to collision with paddle
            }

            // 5. Brick collision handling
            Brick hitBrick = null;
            for (Brick brick : bricks) {
                if (newBallX >= brick.getX() && newBallX < brick.getX() + brick.getWidth() &&
                    newBallY >= brick.getY() && newBallY < brick.getY() + brick.getHeight()) {
                    hitBrick = brick;
                    brick.decreaseDurability();
                    break;
                }
            }
            if (hitBrick != null) {
                score += 100;
                bricks.remove(hitBrick);
                levelCleared = bricks.isEmpty();
            }

            // 6. Update ball position
            ballX = newBallX;
            ballY = newBallY;
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball and paddle to default after losing a life
            ballX = BOARD_WIDTH / 2 - 1;   // Start the ball centered
            ballY = PADDLE_Y - 1;          // One cell above the paddle
            ballVX = -1;                   // Move diagonally left-up
            ballVY = -1;                   // Move diagonally left-up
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

    static class Brick {
        private final int x;
        private final int y;
        private int durability;

        Brick(int x, int y, int durability) {
            this.x = x;
            this.y = y;
            this.durability = durability;
        }

        int getX() {
            return x;
        }

        int getY() {
            return y;
        }

        int getWidth() {
            return 1;  // Assuming bricks are single cells width for simplicity
        }

        int getHeight() {
            return 1;  // Assuming bricks are single cells height for simplicity
        }

        void decreaseDurability() {
            if (durability > 0) {
                durability--;
            }
            if (durability == 0) {
                // Handle brick removal if needed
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

        // Perform a tick with no paddle movement
        engine.tick(Move.NONE);

        // Print some state information for demonstration (not part of the requirements)
        System.out.println("Score: " + engine.getScore());
        System.out.println("Lives: " + engine.getLives());
        System.out.println("Is level cleared? " + engine.isLevelCleared());
        System.out.println("Bricks remaining: " + engine.getBrickCount());
    }
}