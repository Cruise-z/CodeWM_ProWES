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
            ballVX = 1; // Example velocity
            ballVY = -1;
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
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            } else if (move == Move.RIGHT && paddleX < 9) {
                paddleX++;
            }

            // 2. Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3. Bottom loss check
            if (ballY >= 10) {
                lives--;
                if (lives == 0) {
                    // Game Over scenario can be handled here if needed
                }
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4. Wall and paddle collisions
            handleWallAndPaddle();

            // 5. Brick collision
            handleBricks();

            // 6. Score update
            updateScore();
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

        private void handleWallAndPaddle() {
            // Left wall collision
            if (ballX <= 0) {
                ballX = 1;
                ballVX *= -1;
            }
            // Right wall collision
            if (ballX >= 9) {
                ballX = 8;
                ballVX *= -1;
            }
            // Top wall collision
            if (ballY <= 0) {
                ballY = 1;
                ballVY *= -1;
            }
            // Paddle collision
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballY = paddleY - 1;
                ballVY *= -1;
            }
        }

        private void handleBricks() {
            boolean brickRemoved = false;
            for (int i = bricks.size() - 1; i >= 0; i--) {
                Brick brick = bricks.get(i);
                if (ballY == brick.y && Math.abs(ballX - brick.x) <= 1) {
                    brick.durability--;
                    if (brick.durability <= 0) {
                        bricks.remove(i);
                        brickRemoved = true;
                    }
                }
            }
            if (bricks.isEmpty() && brickRemoved) {
                levelCleared = true;
            }
        }

        private void updateScore() {
            if (!bricks.isEmpty()) {
                for (Brick brick : bricks) {
                    if (brick.durability <= 0) {
                        score += 100;
                    }
                }
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball above paddle
            ballX = paddleX + 1;
            ballY = paddleY - 1;
            // Reset ball velocity
            ballVX = 1;
            ballVY = -1;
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

    public enum Move {
        LEFT, RIGHT, NONE
    }

    public static void main(String[] args) {
        Engine engine = new Engine();
        // Optional safe demo
        engine.reset();
        engine.setBall(5, 4, 0, -1);
        engine.addBrick(5, 3, 1);
        engine.tick(Move.NONE);
        // No IO, no exception
    }
}