import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        
        // Optional safe demo: clearBricks(), setBall(safe), tick(NONE)
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);

        // Getters for demonstration purposes
        int score = engine.getScore();
        int lives = engine.getLives();
        boolean levelCleared = engine.isLevelCleared();
        int brickCount = engine.getBrickCount();

        // Normally, we would assert these in a test, but for demonstration:
        System.out.println("Score: " + score + ", Lives: " + lives + ", Level Cleared: " + levelCleared + ", Brick Count: " + brickCount);
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int DEFAULT_PADDLE_X = 5;
        private static final int DEFAULT_PADDLE_Y = 8;
        private static final int DEFAULT_BALL_X = 5;
        private static final int DEFAULT_BALL_Y = 7;
        private static final int DEFAULT_BALL_VX = 0;
        private static final int DEFAULT_BALL_VY = 1;
        private static final int SCORE_PER_BRICK = 100;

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
            paddleX = DEFAULT_PADDLE_X;
            score = 0;
            lives = 3;
            levelCleared = false;
            bricks = new ArrayList<>();
            setBall(DEFAULT_BALL_X, DEFAULT_BALL_Y, DEFAULT_BALL_VX, DEFAULT_BALL_VY);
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
            
            movePaddle(move);
            moveBall();
            
            if (checkBottomBoundaryLoss()) {
                return;
            }
            
            handleWallAndPaddleCollisions();
            handleBricks();

            repositionBallAndPaddleIfLevelCleared();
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
                default:
                    // Do nothing
                    break;
            }
        }

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private boolean checkBottomBoundaryLoss() {
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                if (lives > 0) {
                    repositionBallAndPaddleAfterLoss();
                }
                return true;
            }
            return false;
        }

        private void handleWallAndPaddleCollisions() {
            handleLeftRightTopWallCollision();
            handlePaddleCollision();
        }

        private void handleLeftRightTopWallCollision() {
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX *= -1;
            }
            if (ballY <= 0) {
                ballVY *= -1;
            }
        }

        private void handlePaddleCollision() {
            if (ballY == DEFAULT_PADDLE_Y && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY *= -1;
            }
        }

        private void handleBricks() {
            List<Brick> removedBricks = new ArrayList<>();
            for (Brick brick : bricks) {
                if (brick.getX() == ballX && brick.getY() == ballY) {
                    if (brick.decrementDurability() <= 0) {
                        removedBricks.add(brick);
                        score += SCORE_PER_BRICK;
                    }
                    ballVY *= -1;
                    break;
                }
            }
            bricks.removeAll(removedBricks);

            if (bricks.isEmpty()) {
                levelCleared = true;
            }
        }

        private void repositionBallAndPaddleIfLevelCleared() {
            if (levelCleared) {
                reset();
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            setBall(DEFAULT_BALL_X, DEFAULT_BALL_Y, DEFAULT_BALL_VX, DEFAULT_BALL_VY);
            paddleX = DEFAULT_PADDLE_X;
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

            public int getX() {
                return x;
            }

            public int getY() {
                return y;
            }

            public int decrementDurability() {
                return --durability;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}