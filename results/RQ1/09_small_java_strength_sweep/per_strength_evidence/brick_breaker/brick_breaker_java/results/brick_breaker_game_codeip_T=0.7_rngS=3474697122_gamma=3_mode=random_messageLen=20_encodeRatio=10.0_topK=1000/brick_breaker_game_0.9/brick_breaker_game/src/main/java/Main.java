import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        // Optional safe demo
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int SCORE_INCREMENT = 100;
        private static final int INITIAL_LIVES = 3;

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
            ballY = 7;
            ballVX = 0;
            ballVY = -1;
            paddleX = 4;
            score = 0;
            lives = INITIAL_LIVES;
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
            handlePaddleMove(move);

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
            handleWallCollisions();
            handlePaddleCollision();

            // 5. Brick collision/removal
            boolean brickRemoved = handleBrickCollisions();

            // 6. Score update
            if (brickRemoved) {
                score += SCORE_INCREMENT;
            }

            // 7. Level cleared check
            levelCleared = brickRemoved && bricks.isEmpty();
        }

        private void handlePaddleMove(Move move) {
            switch (move) {
                case LEFT:
                    paddleX = Math.max(paddleX - 1, 0);
                    break;
                case RIGHT:
                    paddleX = Math.min(paddleX + 1, BOARD_WIDTH - 1);
                    break;
                case NONE:
                    break;
            }
        }

        private void handleWallCollisions() {
            if (ballX < 0) {
                ballX = 0;
                ballVX *= -1;
            }
            if (ballX >= BOARD_WIDTH) {
                ballX = BOARD_WIDTH - 1;
                ballVX *= -1;
            }
            if (ballY < 0) {
                ballY = 0;
                ballVY *= -1;
            }
        }

        private void handlePaddleCollision() {
            if (ballY == PADDLE_Y && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY *= -1;
            }
        }

        private boolean handleBrickCollisions() {
            for (int i = 0; i < bricks.size(); i++) {
                Brick brick = bricks.get(i);
                if (ballX == brick.x && ballY == brick.y) {
                    brick.durability--;
                    if (brick.durability <= 0) {
                        bricks.remove(brick);
                        return true;
                    }
                }
            }
            return false;
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = 5;
            ballY = 7;
            ballVX = 0;
            ballVY = -1;
            paddleX = 4;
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

        public static class Brick {
            int x;
            int y;
            int durability;

            Brick(int x, int y, int durability) {
                this.x = x;
                this.y = y;
                this.durability = durability;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}