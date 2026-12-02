import java.util.ArrayList;
import java.util.List;

public class Main {

    public static class Engine {
        private int boardWidth = 10;
        private int boardHeight = 10;
        private int paddleX = 4;
        private int paddleY = 8;
        private int ballX = 4;
        private int ballY = 4;
        private int ballVX = 0;
        private int ballVY = 0;
        private List<int[]> bricks = new ArrayList<>();
        private int score = 0;
        private int lives = 3;
        private boolean levelCleared = false;

        public Engine() {
            // Constructor initializes the engine
        }

        public void reset() {
            paddleX = 4;
            paddleY = 8;
            ballX = 4;
            ballY = 4;
            ballVX = 0;
            ballVY = 0;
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
            bricks.add(new int[]{x, y, durability});
        }

        public void tick(Move move) {
            // 1. Move the paddle
            switch (move) {
                case LEFT:
                    if (paddleX > 0) {
                        paddleX--;
                    }
                    break;
                case RIGHT:
                    if (paddleX < boardWidth - 1) {
                        paddleX++;
                    }
                    break;
                case NONE:
                    break;
            }

            // 2. Move the ball
            ballX += ballVX;
            ballY += ballVY;

            // 3. Check for bottom loss
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4. Handle collisions with walls
            if (ballX < 0) {
                ballX = 0;
                ballVX *= -1;
            }
            if (ballX >= boardWidth) {
                ballX = boardWidth - 1;
                ballVX *= -1;
            }
            if (ballY < 0) {
                ballY = 0;
                ballVY *= -1;
            }

            // 5. Handle collisions with paddle
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY *= -1;
            }

            // 6. Handle collisions with bricks
            levelCleared = false;
            for (int i = 0; i < bricks.size(); i++) {
                int[] brick = bricks.get(i);
                int brickX = brick[0];
                int brickY = brick[1];
                int brickDurability = brick[2];

                if (ballY == brickY && ballX >= brickX && ballX <= brickX + 1) {
                    brickDurability--;
                    if (brickDurability <= 0) {
                        bricks.remove(i);
                        i--; // Adjust index after removal
                        score += 100;
                    } else {
                        bricks.set(i, new int[]{brickX, brickY, brickDurability});
                    }
                    ballVY *= -1;
                    levelCleared = bricks.isEmpty();
                    break;
                }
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

        private void repositionBallAndPaddleAfterLoss() {
            ballX = 4;
            ballY = 4;
            ballVX = 0;
            ballVY = 0;
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }

    public static void main(String[] args) {
        // Safe, no-IO demo
        Engine engine = new Engine();
        engine.reset();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);
        engine.tick(Move.NONE); // Additional ticks to ensure level cleared is set correctly
        System.out.println("Score: " + engine.getScore());
        System.out.println("Lives: " + engine.getLives());
        System.out.println("Bricks: " + engine.getBrickCount());
        System.out.println("Level Cleared: " + engine.isLevelCleared());
    }
}