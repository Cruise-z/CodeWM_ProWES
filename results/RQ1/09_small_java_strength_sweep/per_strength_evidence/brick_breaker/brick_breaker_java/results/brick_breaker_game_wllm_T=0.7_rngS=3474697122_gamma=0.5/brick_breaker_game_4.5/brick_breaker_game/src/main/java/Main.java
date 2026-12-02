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
            if (isBallAtBottom() || !isPaddleCollision()) return;

            ballVY *= -1;

            if (ballVX <= 0) {
                if (ballX < paddleX) ballVX--; 
                else if (ballX < paddleX + 2) ballVX++;
            }
        }

        private void handleBricks() {
            if (isBallAtBottom() || isBallAtTop()) return;

            if (isBallAtBrick(ballX + ballVX, ballY + ballVY)) {
                int brickIndex = findBrickIndex(ballX + ballVX, ballY + ballVY);
                if (brickIndex != -1) {
                    Brick brick = bricks.get(brickIndex);
                    if (brick.durability > 0) {
                        brick.durability--;
                        score += 100;
                    }

                    if (brick.durability <= 0) bricks.remove(brickIndex);

                    if (getBrickCount() == 0) levelCleared = true;

                    ballVY *= -1;
                }
            }
        }

        private void handleWalls() {
            if (isBallAtTop()) {
                ballVY *= -1;
            }
            if (isBallAtBottom() || isBallAtLeftEdge() || isBallAtRightEdge()) {
                if (isBallAtBottom() || isBallAtTop()) ballVY *= -1;
                if (isBallAtBottom() || isBallAtLeftEdge()) ballVX *= -1;

                if (isBallAtBottom()) {
                    lives -= 1;
                    if (lives <= 0) reset();
                    else repositionBallAndPaddleAfterLoss();
                }
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = INITIAL_BALL_X;
            ballY = INITIAL_BALL_Y;
            ballVX = INITIAL_BALL_VX;
            ballVY = INITIAL_BALL_VY;
            paddleX = INITIAL_PADDLE_X;
            levelCleared = false;
            bricks.clear();
        }

        private void advanceBallPosition() {
            ballX += ballVX;
            ballY += ballVY;

            if (ballY >= BOARD_HEIGHT && ballVY >= 0) lives -= 1;

            if (lives <= 0) reset();
        }

        private void handlePaddleControl(Move move) {
            switch (move) {
                case LEFT:
                    if (paddleX - 1 >= 0) paddleX -= 1;
                    break;
                case RIGHT:
                    if (paddleX + 2 < BOARD_WIDTH) paddleX += 1;
                    break;
                case NONE:
                    // No movement needed
                    break;
            }
        }

        private boolean tickImpl(Move move) {
            if (lives <= 0) reset();

            levelCleared = false;
            handlePaddleControl(move);
            advanceBallPosition();
            if (isBallAtBottom() || isBallAtTop()) {
                handleWalls();
                return false;
            }
            handlePaddleCollision();
            if (isBallAtBottom() || isBallAtTop()) {
                return false;
            }
            handleBricks();
            if (isBallAtBottom() || isBallAtTop()) {
                return false;
            }
            return getBrickCount() == 0;
        }

        public void tick(Move move) {
            levelCleared = tickImpl(move) && bricks.isEmpty();
        }
    }

    public static enum Move {
        LEFT,
        RIGHT,
        NONE
    }

    public static void main(String[] args) {
        // Optional safe demo that can be run without IO or external interaction
        Engine engine = new Engine();
        engine.reset();

        // Example of adding bricks and setting ball position, then doing a tick
        engine.addBrick(5, 3, 1);         // One brick durable at (5, 3)
        engine.setBall(5, 4, 0, -1);      // Place ball at (5, 4), moving upwards vertically
        engine.tick(Move.NONE);           // Perform one tick

        // Output some game states to verify correct behavior
        System.out.println("Score: " + engine.getScore());
        System.out.println("Lives: " + engine.getLives());
        System.out.println("Bricks: " + engine.getBrickCount());
        System.out.println("Level Clear: " + engine.isLevelCleared());
    }
}