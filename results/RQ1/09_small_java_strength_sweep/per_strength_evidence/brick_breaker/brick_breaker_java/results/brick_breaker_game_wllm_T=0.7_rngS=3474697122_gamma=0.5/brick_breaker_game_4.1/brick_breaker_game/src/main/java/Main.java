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

        public void tick(Main.Move move) {
            levelCleared = false;
            if (move != Main.Move.NONE) {
                movePaddle(move);
            }
            advanceBall();
            if (ballY >= BOARD_HEIGHT) {
                repositionBallAndPaddleAfterLoss();
                return;
            }
            handleCollisionsWithWalls();
            handleCollisionsWithPaddle();
            handleCollisionsWithBricks();
        }

        private void movePaddle(Main.Move move) {
            if (move == Main.Move.LEFT) {
                if (paddleX > 0) {
                    paddleX--;
                }
            } else if (move == Main.Move.RIGHT) {
                if (paddleX < BOARD_WIDTH - 2) {
                    paddleX++;
                }
            }
        }

        private void advanceBall() {
            ballX += ballVX;
            ballY += ballVY;
            if (ballVY != 0) {
                ballVY *= -1; // Simple vertical bounce
            }
        }

        private void handleCollisionsWithWalls() {
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX *= -1; // Horizontal bounce
            }
            if (ballY <= 0) {
                ballVY *= -1; // Top wall bounce
            }
        }

        private void handleCollisionsWithPaddle() {
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 2) {
                ballVY *= -1; // Paddle bounce
            }
        }

        private void handleCollisionsWithBricks() {
            for (Brick brick : new ArrayList<>(bricks)) {
                if (brick.isHit(ballX, ballY)) {
                    if (brick.decreaseDurability()) {
                        bricks.remove(brick);
                        score += 100;
                    }
                    if (bricks.isEmpty()) {
                        levelCleared = true;
                    }
                }
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            lives--;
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

    public static class Brick {
        private final int x;
        private final int y;
        private int durability;

        public Brick(int x, int y, int durability) {
            this.x = x;
            this.y = y;
            this.durability = durability;
        }

        public boolean isHit(int ballX, int ballY) {
            return ballX == x && ballY == y;
        }

        public boolean decreaseDurability() {
            if (durability > 0) {
                durability--;
            }
            return durability == 0;
        }
    }

    public static enum Move {
        LEFT,
        RIGHT,
        NONE
    }

    public static void main(String[] args) {
        // No-IO Demo for testing purposes
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.setBall(5, 4, 0, -1); // Setup a collision with one brick
        engine.addBrick(5, 3, 1);

        engine.tick(Move.NONE); // Perform one tick

        // Expected: getScore = 100, getLives = 3, isLevelCleared = true, getBrickCount = 0
        System.out.println("Score: " + engine.getScore());
        System.out.println("Lives: " + engine.getLives());
        System.out.println("Level Cleared: " + engine.isLevelCleared());
        System.out.println("Brick Count: " + engine.getBrickCount());

        engine.reset(); // Prepare new scenario
        engine.setBall(5, 9, 0, 1); // Setup a case for life loss due to bottom crossing

        engine.tick(Move.NONE); // Perform one tick

        // Expected: getScore = 0, getLives = 2, isLevelCleared = false
        System.out.println("Score: " + engine.getScore());
        System.out.println("Lives: " + engine.getLives());
        System.out.println("Level Cleared: " + engine.isLevelCleared());
        System.out.println("Brick Count: " + engine.getBrickCount());
    }
}