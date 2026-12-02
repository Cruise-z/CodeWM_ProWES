import java.util.ArrayList;
import java.util.List;

class Main {
    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int INITIAL_PADDLE_X = 4;
        private static final int INITIAL_PADDLE_Y = 8;
        private static final int INITIAL_BALL_X = 4;
        private static final int INITIAL_BALL_Y = 6;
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
            final int x;
            final int y;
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

        private boolean isPaddleCollision() {
            return ballY == paddleY && ballX >= paddleX - 1 && ballX <= paddleX + 2;
        }

        private boolean isBallAtTop() {
            return ballY == 0;
        }

        private boolean isBallAtBottom() {
            return ballY >= BOARD_HEIGHT;
        }

        private boolean isBallAtLeftEdge() {
            return ballX <= 0;
        }

        private boolean isBallAtRightEdge() {
            return ballX >= BOARD_WIDTH - 1;
        }

        private boolean isBallAtBrick(int x, int y) {
            for (Brick brick : bricks) {
                if (brick.x == x && brick.y == y && brick.durability > 0) {
                    return true;
                }
            }
            return false;
        }

        private int findBrickIndex(int x, int y) {
            for (int i = 0; i < bricks.size(); i++) {
                if (bricks.get(i).x == x && bricks.get(i).y == y && bricks.get(i).durability > 0) {
                    return i;
                }
            }
            return -1;
        }

        private void handlePaddleCollision() {
            if (isPaddleCollision()) {
                ballVY *= -1; // Reverse vertical velocity direction
            }
        }

        private void handleBrickCollision() {
            if (isBallAtBrick(ballX + ballVX, ballY + ballVY)) {
                // Determine exact collision point based on direction
                if (ballVY != 0) {
                    // Vertical wall collision
                    if (isBallAtBrick(ballX + ballVX, ballY) && ballVY != 0) {
                        ballVY *= -1; // Reverse vertical velocity direction
                    } else if (isBallAtBrick(ballX + ballVX, ballY + ballVY) && ballVY != 0) {
                        // Diagonal collision
                        ballVY *= -1; // Reverse vertical velocity direction
                    }
                }

                if (ballVX != 0) {
                    // Horizontal wall collision
                    if (isBallAtBrick(ballX, ballY + ballVY) && ballVX != 0) {
                        ballVX *= -1; // Reverse horizontal velocity direction
                    } else if (isBallAtBrick(ballX + ballVX, ballY) && ballVX != 0) {
                        // Diagonal collision
                        ballVX *= -1; // Reverse horizontal velocity direction
                    } else if (isBallAtBrick(ballX + ballVX, ballY + ballVY) && ballVX != 0) {
                        // Diagonal collision
                        ballVX *= -1; // Reverse horizontal velocity direction
                    }
                }

                // Remove brick and update score
                int brickIndex = findBrickIndex(ballX + ballVX, ballY + ballVY);
                if (brickIndex != -1) {
                    if (bricks.get(brickIndex).durability > 0) {
                        bricks.get(brickIndex).durability--;
                    }

                    if (bricks.get(brickIndex).durability == 0) {
                        bricks.remove(brickIndex);
                    }

                    score += 100; // Increase score for destroying a brick

                    if (getBrickCount() == 0) {
                        levelCleared = true; // Level is cleared if no bricks left after collision
                    }
                }
            }
        }

        private void handleWalls() {
            if (isBallAtTop()) {
                ballVY *= -1; // Reverse vertical velocity direction
            }
            if (isBallAtBottom()) {
                repositionBallAndPaddleAfterLoss(); // Decrement lives without calling public reset()
            }
            if (isBallAtLeftEdge()) {
                ballVX *= -1; // Reverse horizontal velocity direction
            }
            if (isBallAtRightEdge()) {
                ballVX *= -1; // Reverse horizontal velocity direction
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = INITIAL_BALL_X;
            ballY = INITIAL_BALL_Y;
            ballVX = INITIAL_BALL_VX;
            ballVY = INITIAL_BALL_VY;
            lives -= 1; // Decrement lives without calling public reset()
        }

        private void handlePaddle(Move move) {
            if (move.equals(Move.LEFT) && paddleX > 0) {
                paddleX--; // Move paddle left without going out of bounds
            }
            if (move.equals(Move.RIGHT) && paddleX < BOARD_WIDTH - 4) {
                paddleX++; // Move paddle right without going out of bounds
            }
        }

        private void handleMotion() {
            ballX += ballVX; // Advance ball position in X
            ballY += ballVY; // Advance ball position in Y
        }

        private boolean tickImpl(Move move) {
            levelCleared = false;

            if (lives <= 0) {
                return false;
            }

            handlePaddle(move);              // 1st: Handle Paddle Movement
            handleMotion();                    // 2nd: Handle Ball Motion
            if (isBallAtBottom()) {
                return false;
            }
            handleWalls();                     // 4th: Handle Walls Collision
            if (isBallAtBottom()) {
                return false;
            }
            handlePaddleCollision();           // 4th: Handle Paddle Collision
            if (isBallAtBottom()) {
                return false;
            }
            handleBrickCollision();            // 4th: Handle Bricks Collision
            if (isBallAtBottom()) {
                return false;
            }
            return true;
        }

        /**
         * Perform one tick in the game based on input Move.
         * Order in tick: [Paddle Movement], [Ball Motion], [Bottom Check],
         * [Wall, Paddle, Brick Collision Detection], Score Update, [Set LevelCleared]
         *
         * @param move the input Move from player (LEFT, RIGHT, NONE)
         */
        public void tick(Move move) {
            if (!tickImpl(move))
                repositionBallAndPaddleAfterLoss(); // 4th: Handle Life Loss and Reposition Ball & Paddle

            if (getBrickCount() == 0) {
                levelCleared = true;                  // 6th: Set if Level is cleared when no bricks left after collision
            }
        }
    }

    public static enum Move {
        LEFT,
        RIGHT,
        NONE
    }

    public static void main(String[] args) {}
}