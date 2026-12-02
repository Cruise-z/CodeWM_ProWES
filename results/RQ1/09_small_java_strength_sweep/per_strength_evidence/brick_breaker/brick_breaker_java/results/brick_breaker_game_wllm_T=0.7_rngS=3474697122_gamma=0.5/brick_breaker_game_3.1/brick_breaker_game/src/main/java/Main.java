import java.util.ArrayList;
import java.util.List;

public class Main {
    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int INITIAL_PADDLE_X = 4;
        private static final int INITIAL_PADDLE_Y = 8;
        private static final int INITIAL_BALL_X = 4;
        private static final int INITIAL_BALL_Y = 7;
        private static final int INITIAL_BALL_VX = 0;
        private static final int INITIAL_BALL_VY = 1;

        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private int paddleX;
        private int paddleY;
        private int score;
        private int lives;
        private boolean levelCleared;
        private final List<Brick> bricks;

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

        public Engine() {
            bricks = new ArrayList<>();
            reset();
        }

        public void reset() {
            ballX = INITIAL_BALL_X;
            ballY = INITIAL_BALL_Y;
            ballVX = INITIAL_BALL_VX;
            ballVY = INITIAL_BALL_VY;
            paddleX = INITIAL_PADDLE_X;
            paddleY = INITIAL_PADDLE_Y;
            score = 0;
            lives = 3;
            levelCleared = false;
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
            levelCleared = false;

            // 1) Move the paddle
            switch (move) {
                case LEFT:
                    paddleX = Math.max(0, paddleX - 1);
                    break;
                case RIGHT:
                    paddleX = Math.min(BOARD_WIDTH - 1, paddleX + 1);
                    break;
                case NONE:
                    // No movement
                    break;
            }

            // 2) Move the ball
            ballX += ballVX;
            ballY += ballVY;

            // 3) Check for bottom boundary and lose life if necessary
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4) Handle walls, ceiling, and paddle collisions
            handleWalls();
            if (handlePaddleCollision()) {
                return;
            }

            // 5) Handle brick collisions
            List<Brick> bricksToRemove = new ArrayList<>();
            for (Brick brick : bricks) {
                if (handleBrickCollision(brick)) {
                    bricksToRemove.add(brick);
                }
            }
            if (!bricksToRemove.isEmpty()) {
                bricks.removeAll(bricksToRemove);
                score += bricksToRemove.size() * 100;
                levelCleared = bricks.isEmpty();
            }
        }

        private void handleWalls() {
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX *= -1; // Reflect off the walls
            }
            if (ballY <= 0) {
                ballVY *= -1; // Reflect off the ceiling
            }
        }

        private boolean handlePaddleCollision() {
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 2) {
                ballVY *= -1; // Reflect off the paddle
                return true;
            }
            return false;
        }

        private boolean handleBrickCollision(Brick brick) {
            if (ballY == brick.y && ballX >= brick.x && ballX <= brick.x + 2) {
                if (brick.durability > 0) {
                    brick.durability--;
                }
                if (brick.durability == 0) {
                    return true; // Brick removed
                }
            }
            return false;
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = INITIAL_BALL_X;
            ballY = INITIAL_BALL_Y;
            ballVX = INITIAL_BALL_VX;
            ballVY = INITIAL_BALL_VY;
            paddleX = INITIAL_PADDLE_X;
            paddleY = INITIAL_PADDLE_Y;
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

    public enum Move {
        LEFT,
        RIGHT,
        NONE
    }

    public static void main(String[] args) {
        // No-IO demo path
        Engine engine = new Engine();
        engine.reset();
        engine.setBall(5, 4, 0, -1);
        engine.addBrick(5, 3, 1);
        engine.tick(Move.NONE);
        // Expected: score=100, lives=3, levelCleared=true, brickCount=0

        engine.reset();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Move.NONE);
        // Expected: lives=2, score=0, levelCleared=false
    }
}