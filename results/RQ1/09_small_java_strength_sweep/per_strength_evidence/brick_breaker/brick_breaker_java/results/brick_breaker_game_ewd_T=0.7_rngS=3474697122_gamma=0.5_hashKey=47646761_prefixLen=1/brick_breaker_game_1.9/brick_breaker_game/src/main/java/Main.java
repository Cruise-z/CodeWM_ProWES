
import java.util.ArrayList;
import java.util.List;

public class Main {

    public enum Move {
        LEFT, RIGHT, NONE
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;

        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private int paddleX;
        private int score;
        private int lives;
        private boolean levelCleared;
        private List<Brick> bricks;

        public Engine() {
            reset();
        }

        public void reset() {
            ballX = 5;
            ballY = 5;
            ballVX = 1;
            ballVY = 1;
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

            // 5. Brick collisions
            int removedBricks = handleBricks();

            // 6. Score update
            score += removedBricks * 100;
            if (removedBricks > 0 && bricks.isEmpty()) {
                levelCleared = true;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = 5;
            ballY = 5;
            ballVX = 1;
            ballVY = 1;
            paddleX = 5;
        }

        private void handleWallAndPaddle() {
            // Left wall
            if (ballX <= 0) {
                ballX = 0;
                ballVX *= -1;
            }
            // Right wall
            if (ballX >= BOARD_WIDTH - 1) {
                ballX = BOARD_WIDTH - 1;
                ballVX *= -1;
            }
            // Top wall
            if (ballY <= 0) {
                ballY = 0;
                ballVY *= -1;
            }
            // Paddle collision
            if (ballY == PADDLE_Y && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY *= -1;
            }
        }

        private int handleBricks() {
            int removedBricks = 0;
            for (int i = bricks.size() - 1; i >= 0; i--) {
                Brick brick = bricks.get(i);
                if (brick.isHit(ballX, ballY)) {
                    brick.durability--;
                    if (brick.durability <= 0) {
                        bricks.remove(i);
                        removedBricks++;
                    }
                }
            }
            return removedBricks;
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

            boolean isHit(int ballX, int ballY) {
                return ballX == x && ballY == y;
            }
        }
    }

    public static void main(String[] args) {
        // Safe, no-IO demo
        Engine engine = new Engine();
        engine.reset();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);
        engine.getScore();
        engine.getLives();
        engine.isLevelCleared();
        engine.getBrickCount();
    }
}