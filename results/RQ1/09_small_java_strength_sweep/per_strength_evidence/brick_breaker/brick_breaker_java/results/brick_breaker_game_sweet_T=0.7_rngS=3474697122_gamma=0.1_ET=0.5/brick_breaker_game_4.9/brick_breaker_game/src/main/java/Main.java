import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();

        // Example demo ticks
        engine.setBall(5, 4, 0, -1);
        engine.addBrick(5, 3, 1);
        engine.tick(Move.NONE); // Brick hit and remove, score becomes 100, level cleared

        engine.reset();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Move.NONE); // Ball drops, lives decrement to 2
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int INITIAL_LIVES = 3;
        private static final int INITIAL_SCORE = 0;
        private static final int INITIAL_PADDLE_Y = 8;
        private static final int INITIAL_BALL_X = 5;
        private static final int INITIAL_BALL_Y = 9;
        private static final int INITIAL_BALL_VX = 0;
        private static final int INITIAL_BALL_VY = -1;

        private int paddleX;
        private int paddleY;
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
            paddleX = BOARD_WIDTH / 2;
            paddleY = INITIAL_PADDLE_Y;
            ballX = INITIAL_BALL_X;
            ballY = INITIAL_BALL_Y;
            ballVX = INITIAL_BALL_VX;
            ballVY = INITIAL_BALL_VY;
            score = INITIAL_SCORE;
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
            levelCleared = false;
        }

        public void addBrick(int x, int y, int durability) {
            bricks.add(new Brick(x, y, durability));
        }

        public void tick(Move move) {
            handlePaddleMove(move);
            moveBall();
            handleBottomLoss();
            handleWallsAndPaddleCollision();
            handleBricks();
            updateScore();
        }

        private void handlePaddleMove(Move move) {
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
                    // No movement
                    break;
            }
        }

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private void handleBottomLoss() {
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                levelCleared = false;
                repositionBallAndPaddleAfterLoss();
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = INITIAL_BALL_X;
            ballY = INITIAL_BALL_Y;
            ballVX = INITIAL_BALL_VX;
            ballVY = INITIAL_BALL_VY;
            paddleX = BOARD_WIDTH / 2;
            paddleY = INITIAL_PADDLE_Y;
        }

        private void handleWallsAndPaddleCollision() {
            // Handle ball collision with top wall
            if (ballY <= 0) {
                ballVY = -ballVY;
            }

            // Handle ball collision with left and right walls
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX = -ballVX;
            }

            // Handle ball collision with paddle
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY = -ballVY;
            }
        }

        private void handleBricks() {
            for (int i = 0; i < bricks.size(); i++) {
                Brick brick = bricks.get(i);
                if (brick.isHit(ballX, ballY)) {
                    brick.hit();
                    if (brick.isDestroyed()) {
                        bricks.remove(i);
                        levelCleared = bricks.isEmpty();
                    }
                    // Reverse Y velocity on hit
                    ballVY = -ballVY;
                    break;
                }
            }
        }

        private void updateScore() {
            for (Brick brick : bricks) {
                if (brick.isRemovedThisTick()) {
                    score += 100;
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

        private static class Brick {
            private final int x;
            private final int y;
            private int durability;
            private boolean removedThisTick;

            public Brick(int x, int y, int durability) {
                this.x = x;
                this.y = y;
                this.durability = durability;
                this.removedThisTick = false;
            }

            public boolean isHit(int ballX, int ballY) {
                return ballX == x && ballY == y;
            }

            public void hit() {
                durability--;
                if (durability <= 0) {
                    removedThisTick = true;
                }
            }

            public boolean isDestroyed() {
                return durability <= 0;
            }

            public boolean isRemovedThisTick() {
                return removedThisTick;
            }
        }
    }

    public enum Move {
        LEFT,
        RIGHT,
        NONE
    }
}