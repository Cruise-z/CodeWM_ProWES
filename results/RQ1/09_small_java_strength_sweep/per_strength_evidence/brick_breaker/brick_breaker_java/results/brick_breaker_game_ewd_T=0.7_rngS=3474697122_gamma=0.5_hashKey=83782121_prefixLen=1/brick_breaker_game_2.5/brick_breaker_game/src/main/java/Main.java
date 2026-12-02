import java.util.ArrayList;
import java.util.List;

public class Main {

    public static class Engine {
        public Engine() {
            reset();
        }

        public void reset() {
            score = 0;
            lives = 3;
            levelCleared = false;
            paddleX = 5; // Centered paddle at y=8
            paddleY = 8;
            ballX = 5; // Default ball position
            ballY = 7; // Above paddle
            ballVX = 0; // No initial horizontal velocity
            ballVY = -1; // Moves up initially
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
            bricks.add(new Brick(x, y, durability));
        }

        public void tick(Move move) {
            // 1. Paddle move
            movePaddle(move);
            // 2. Ball motion
            ballX += ballVX;
            ballY += ballVY;
            // 3. Bottom loss check
            if (ballY >= 10) {
                lives--;
                if (lives >= 0) {
                    repositionBallAndPaddleAfterLoss();
                }
                return; // Do not proceed with further checks if ball goes out of bounds
            }
            // 4. Wall and paddle collisions
            handleWallAndPaddle();
            // 5. Brick collision
            boolean brickRemoved = handleBricks();
            // 6. Score update
            if (brickRemoved && bricks.isEmpty()) {
                levelCleared = true;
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

        private void movePaddle(Move move) {
            switch (move) {
                case LEFT:
                    if (paddleX > 0) {
                        paddleX--;
                    }
                    break;
                case RIGHT:
                    if (paddleX < 9) {
                        paddleX++;
                    }
                    break;
                case NONE:
                    // No movement
                    break;
            }
        }

        private void handleWallAndPaddle() {
            // Left wall collision
            if (ballX <= 0) {
                ballVX *= -1;
                ballX = 0;
            }
            // Right wall collision
            if (ballX >= 9) {
                ballVX *= -1;
                ballX = 9;
            }
            // Top wall collision
            if (ballY <= 0) {
                ballVY *= -1;
                ballY = 0;
            }
            // Paddle collision
            if (ballY == 8 && Math.abs(ballX - paddleX) <= 1) {
                ballVY *= -1;
                ballY = 7; // Just above paddle
            }
        }

        private boolean handleBricks() {
            boolean brickRemoved = false;
            for (int i = bricks.size() - 1; i >= 0; i--) {
                Brick brick = bricks.get(i);
                if (ballY == brick.y && Math.abs(ballX - brick.x) <= 1) {
                    // Ball hit brick
                    brick.durability--;
                    score += 100;
                    if (brick.durability <= 0) {
                        bricks.remove(i);
                        brickRemoved = true;
                    }
                    ballVY *= -1; // Reverse ball direction
                    ballY--; // Move ball above the brick
                    break;
                }
            }
            return brickRemoved;
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball above paddle
            ballX = paddleX;
            ballY = 7;
            // Reset ball velocity
            ballVX = 0;
            ballVY = -1;
        }

        private int score;
        private int lives;
        private boolean levelCleared;
        private int paddleX;
        private int paddleY;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private List<Brick> bricks = new ArrayList<>();
    }

    public enum Move { LEFT, RIGHT, NONE }

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        // Optional safe demo
        engine.setBall(5, 4, 0, -1);
        engine.addBrick(5, 3, 1);
        engine.tick(Move.NONE);
    }

    private static class Brick {
        public int x;
        public int y;
        public int durability;

        public Brick(int x, int y, int durability) {
            this.x = x;
            this.y = y;
            this.durability = durability;
        }
    }
}