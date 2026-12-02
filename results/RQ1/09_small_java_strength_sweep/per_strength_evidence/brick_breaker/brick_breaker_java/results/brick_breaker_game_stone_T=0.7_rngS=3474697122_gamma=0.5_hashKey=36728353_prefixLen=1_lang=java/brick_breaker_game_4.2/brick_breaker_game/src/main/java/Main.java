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
        private static final int BRICK_HIT_SCORE = 100;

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
            lives = 3;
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

            // 4. Wall and Paddle collisions
            handleWallAndPaddle();

            // 5. Brick collision
            handleBricks();

            // 6. Score update
            updateScore();

            // 7. Level completion check
            if (bricks.isEmpty()) {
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
        }

        private void repositionBallAndPaddleAfterLoss() {
            paddleX = BOARD_WIDTH / 2;
            ballX = paddleX;
            ballY = PADDLE_Y - 1;
            ballVX = BALL_START_VX;
            ballVY = BALL_START_VY;
            levelCleared = false;
        }

        private void handleWallAndPaddle() {
            // Handle left/right walls
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX = -ballVX;
            }

            // Handle top walls
            if (ballY <= 0) {
                ballVY = -ballVY;
            }

            // Handle paddle collision
            if (ballY == PADDLE_Y && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY = -ballVY;
            }
        }

        private void handleBricks() {
            for (int i = 0; i < bricks.size(); i++) {
                Brick brick = bricks.get(i);
                if (ballX == brick.getX() && ballY == brick.getY() && brick.isIntact()) {
                    score += BRICK_HIT_SCORE;
                    levelCleared = true;
                    bricks.remove(brick);
                    break;
                }
            }
            if (bricks.isEmpty()) {
                levelCleared = true;
            }
        }

        private void updateScore() {
            // Update the score only after handling bricks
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

            public boolean isIntact() {
                return durability > 0;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}