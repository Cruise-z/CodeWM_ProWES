import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        // Optional safe demo
        engine.setBall(5, 5, 1, 0); // Example initial ball setup
        engine.tick(Move.NONE);
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int BALL_INIT_X = 5;
        private static final int BALL_INIT_Y = 5;
        private static final int BALL_INIT_VX = 1;
        private static final int BALL_INIT_VY = 0;
        private static final int DEFAULT_LIVES = 3;
        private static final int DEFAULT_SCORE = 0;
        private static final int DEFAULT_BRICK_SCORE = 100;

        private int paddleX;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private int score;
        private int lives;
        private boolean levelCleared;
        private List<Brick> bricks;

        public Engine() {
            reset();
        }

        public void reset() {
            paddleX = (BOARD_WIDTH - 1) / 2; // Center of the board
            ballX = BALL_INIT_X;
            ballY = BALL_INIT_Y;
            ballVX = BALL_INIT_VX;
            ballVY = BALL_INIT_VY;
            score = DEFAULT_SCORE;
            lives = DEFAULT_LIVES;
            levelCleared = false;
            bricks = new ArrayList<>();
        }

        public void setBall(int x, int y, int vx, int vy) {
            if (x >= 0 && x < BOARD_WIDTH && y >= 0 && y < BOARD_HEIGHT) {
                ballX = x;
                ballY = y;
                ballVX = vx;
                ballVY = vy;
            }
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
            // 1) Paddle movement
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            } else if (move == Move.RIGHT && paddleX < BOARD_WIDTH - 1) {
                paddleX++;
            }

            // 2) Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3) Bottom loss check
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                if (lives > 0) {
                    repositionBallAndPaddleAfterLoss();
                }
                return;
            }

            // 4) Wall collision
            handleWallAndPaddleCollisions();

            // 5) Brick collision
            boolean brickRemoved = handleBricks();

            // 6) Score update and level check
            if (brickRemoved) {
                if (bricks.isEmpty()) {
                    levelCleared = true;
                }
            }
        }

        private void handleBricks() {
            boolean brickRemoved = false;
            for (int i = 0; i < bricks.size(); i++) {
                Brick brick = bricks.get(i);
                if (bricks.get(i).isColliding(ballX, ballY)) {
                    score += DEFAULT_BRICK_SCORE;
                    bricks.remove(i);
                    ballVY *= -1; // Reverse direction
                    brickRemoved = true;
                }
            }
            return brickRemoved;
        }

        private void handleWallAndPaddleCollisions() {
            // Left Wall
            if (ballX <= 0) {
                ballVX *= -1;
                ballX = 0;
            }
            // Right Wall
            if (ballX >= BOARD_WIDTH - 1) {
                ballVX *= -1;
                ballX = BOARD_WIDTH - 1;
            }
            // Top Wall
            if (ballY <= 0) {
                ballVY *= -1;
                ballY = 0;
            }
            // Paddle Collision
            if (ballY == PADDLE_Y && Math.abs(paddleX - ballX) <= 1) {
                ballVY *= -1;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            paddleX = (BOARD_WIDTH - 1) / 2;
            ballX = BALL_INIT_X;
            ballY = BALL_INIT_Y;
            ballVX = BALL_INIT_VX;
            ballVY = BALL_INIT_VY;
            levelCleared = false;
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
            private int x;
            private int y;
            private int durability;

            public Brick(int x, int y, int durability) {
                this.x = x;
                this.y = y;
                this.durability = durability;
            }

            public boolean isColliding(int ballX, int ballY) {
                return this.x == ballX && this.y == ballY;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}