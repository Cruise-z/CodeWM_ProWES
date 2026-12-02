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
            if (durability > 0 && x >= 0 && x < BOARD_WIDTH && y >= 0 && y < BOARD_HEIGHT) {
                bricks.add(new Brick(x, y, durability));
            }
        }

        public void tick(Move move) {
            paddleMove(move);
            ballMotion();
            if (bottomCross()) {
                return;
            }
            wallAndPaddleCollisions();
            brickCollisions();
            scoreUpdate();
            checkLevelCleared();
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

        private void paddleMove(Move move) {
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            } else if (move == Move.RIGHT && paddleX < BOARD_WIDTH - PADDLE_WIDTH) {
                paddleX++;
            }
        }

        private void ballMotion() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private boolean bottomCross() {
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return true;
            }
            return false;
        }

        private void wallAndPaddleCollisions() {
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX *= -1; // Reflect off left or right wall
            }
            if (ballY <= 0) {
                ballVY *= -1; // Reflect off top wall
            }
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + PADDLE_WIDTH - 1) {
                ballVY *= -1; // Reflect off paddle
            }
        }

        private void brickCollisions() {
            for (int i = bricks.size() - 1; i >= 0; i--) {
                Brick brick = bricks.get(i);
                if (ballY == brick.y && ballX >= brick.x && ballX <= brick.x + BRICK_WIDTH - 1) {
                    bricks.remove(i);
                    ballVY *= -1; // Reflect off brick
                }
            }
        }

        private void scoreUpdate() {
            score += (BRICK_HIT_SCORE * (PREVIOUS_BRICK_COUNT - bricks.size()));
        }

        private void checkLevelCleared() {
            if (bricks.isEmpty() && PREVIOUS_BRICK_COUNT > 0) {
                levelCleared = true;
            } else {
                levelCleared = false;
            }
            PREVIOUS_BRICK_COUNT = bricks.size();
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = 5; // Reset ball above paddle
            ballY = 7;
            ballVX = 1; // Example velocity
            ballVY = -1;
            paddleX = 5; // Reset paddle to center
        }

        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_WIDTH = 3;
        private static final int BRICK_WIDTH = 1;
        private static final int BRICK_HIT_SCORE = 100;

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
        private int PREVIOUS_BRICK_COUNT = 0;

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
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        // Optional safe demo: can be extended with more game logic if needed
        engine.setBall(5, 9, 0, 1);
        engine.tick(Move.NONE);
    }
}