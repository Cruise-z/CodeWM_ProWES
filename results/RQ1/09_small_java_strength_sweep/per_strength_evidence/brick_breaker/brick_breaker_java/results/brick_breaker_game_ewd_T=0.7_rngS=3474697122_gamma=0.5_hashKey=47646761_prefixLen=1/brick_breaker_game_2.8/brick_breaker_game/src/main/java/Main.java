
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
            ballVX = -1;                   // Move diagonally left-up initially
            ballVY = -1;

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
            // 1. Paddle move
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            } else if (move == Move.RIGHT && paddleX < BOARD_WIDTH - 1) {
                paddleX++;
            }

            // 2. Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3. Bottom loss check
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4. Wall and paddle collisions
            handleWallAndPaddle();

            // 5. Brick collision/removal
            boolean brickRemoved = handleBricks();
            if (brickRemoved && bricks.isEmpty()) {
                levelCleared = true;
            }

            // 6. Score update
            if (brickRemoved) {
                score += 100;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = paddleX;
            ballY = PADDLE_Y - 1;
            ballVX = -1;  // Reset to initial direction
            ballVY = -1;
        }

        private void handleWallAndPaddle() {
            // Left and right walls
            if (ballX < 0 || ballX >= BOARD_WIDTH) {
                ballVX *= -1;  // Reverse horizontal direction
            }
            // Top wall
            if (ballY < 0) {
                ballVY *= -1;  // Reverse vertical direction
            }
            // Paddle collision
            if (ballY == PADDLE_Y && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY *= -1;  // Reverse vertical direction
            }
        }

        private boolean handleBricks() {
            boolean brickRemoved = false;
            for (int i = 0; i < bricks.size(); i++) {
                Brick brick = bricks.get(i);
                if (brick.getX() == ballX && brick.getY() == ballY) {
                    brick.setDurability(brick.getDurability() - 1);
                    if (brick.getDurability() <= 0) {
                        bricks.remove(brick);
                        brickRemoved = true;
                        break;  // Only remove one brick per tick
                    }
                }
            }
            return brickRemoved;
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

            int getDurability() {
                return durability;
            }

            void setDurability(int durability) {
                this.durability = durability;
            }
        }
    }

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();

        // Safe demo: clear bricks, add one brick, set ball, and tick
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);

        System.out.println("Score: " + engine.getScore());             // Expected: 100
        System.out.println("Lives: " + engine.getLives());             // Expected: 3
        System.out.println("Is level cleared? " + engine.isLevelCleared()); // Expected: true
        System.out.println("Bricks remaining: " + engine.getBrickCount()); // Expected: 0
    }
}