import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();

        // Run a simple demo without input/output
        engine.tick(Move.NONE);
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int BALL_START_X = 5;
        private static final int BALL_START_Y = 7;
        private static final int BALL_START_VX = 0;
        private static final int BALL_START_VY = -1;
        private static final int SCORE_INCREMENT = 100;
        private static final int DEFAULT_LIVES = 3;

        private int paddleX;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private List<Brick> bricks;
        private int score;
        private int lives;
        private boolean levelCleared;

        public Engine() {
            reset();
        }

        public void reset() {
            paddleX = BOARD_WIDTH / 2;
            ballX = BALL_START_X;
            ballY = BALL_START_Y;
            ballVX = BALL_START_VX;
            ballVY = BALL_START_VY;
            bricks = new ArrayList<>();
            score = 0;
            lives = DEFAULT_LIVES;
            levelCleared = false;
        }

        public void setBall(int x, int y, int vx, int vy) {
            this.ballX = x;
            this.ballY = y;
            this.ballVX = vx;
            this.ballVY = vy;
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
            moveBall();

            // 3. Bottom loss check
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4. Wall, top, and paddle collisions
            handleWallAndPaddle();

            // 5. Brick collision
            List<Brick> collidedBricks = new ArrayList<>();
            for (Brick brick : bricks) {
                if (ballX == brick.getX() && ballY == brick.getY()) {
                    if (brick.hit() <= 0) {
                        collidedBricks.add(brick);
                    }
                    ballVY *= -1;
                    break;
                }
            }
            bricks.removeAll(collidedBricks);

            // 6. Score update
            score += SCORE_INCREMENT * collidedBricks.size();
            if (!collidedBricks.isEmpty() && bricks.isEmpty()) {
                levelCleared = true;
            }
        }

        private void movePaddle(Move move) {
            switch (move) {
                case LEFT:
                    if (paddleX > 0) {
                        paddleX--;
                    }
                    break;
                case RIGHT:
                    if (paddleX < BOARD_WIDTH - 1) {
                        paddleX++;
                    }
                    break;
                case NONE:
                    break;
            }
        }

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;

            // Handle left/right boundary
            if (ballX < 0 || ballX >= BOARD_WIDTH) {
                ballVX *= -1;
            }

            // Handle top boundary
            if (ballY < 0) {
                ballVY *= -1;
            }
        }

        private void handleWallAndPaddle() {
            // Handle left/right boundary again in case of ballVX changes
            if (ballX < 0 || ballX >= BOARD_WIDTH) {
                ballVX *= -1;
            }

            // Handle paddle collision
            if (ballY == PADDLE_Y && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY *= -1;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball to start position
            setBall(BALL_START_X, BALL_START_Y, BALL_START_VX, BALL_START_VY);

            // Reposition paddle to start position
            paddleX = BOARD_WIDTH / 2;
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

            public Brick(int x, int y, int durability) {
                this.x = x;
                this.y = y;
                this.durability = durability;
            }

            public int getX() {
                return x;
            }

            public int getY() {
                return y;
            }

            public int hit() {
                return --durability;
            }
        }
    }

    public enum Move {
        LEFT,
        RIGHT,
        NONE
    }
}