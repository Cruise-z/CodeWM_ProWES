import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        
        // Optional safe demo
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int SCORE_INCREMENT = 100;
        private static final int INITIAL_LIVES = 3;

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
            paddleX = BOARD_WIDTH / 2;
            ballX = BOARD_WIDTH / 2;
            ballY = PADDLE_Y - 1;
            ballVX = 0;
            ballVY = -1;
            score = 0;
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
        }

        public void addBrick(int x, int y, int durability) {
            bricks.add(new Brick(x, y, durability));
        }

        public void tick(Move move) {
            movePaddle(move);
            moveBall();
            checkBottomBoundaryLoss();
            handleWallAndPaddleCollisions();
            handleBricks();
            updateScore();
        }

        private void movePaddle(Move move) {
            switch (move) {
                case LEFT:
                    paddleX = Math.max(0, paddleX - 1);
                    break;
                case RIGHT:
                    paddleX = Math.min(BOARD_WIDTH - 1, paddleX + 1);
                    break;
                case NONE:
                    // Do nothing
                    break;
            }
        }

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private void checkBottomBoundaryLoss() {
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                if (lives > 0) {
                    repositionBallAndPaddleAfterLoss();
                }
                levelCleared = false;
            }
        }

        private void handleWallAndPaddleCollisions() {
            handleLeftRightWallCollision();
            handleTopWallCollision();
            handlePaddleCollision();
        }

        private void handleLeftRightWallCollision() {
            if (ballX < 0 || ballX >= BOARD_WIDTH) {
                ballVX = -ballVX;
            }
        }

        private void handleTopWallCollision() {
            if (ballY < 0) {
                ballVY = -ballVY;
            }
        }

        private void handlePaddleCollision() {
            if (ballY == PADDLE_Y && Math.abs(ballX - paddleX) <= 1) {
                ballVY = -ballVY;
            }
        }

        private void handleBricks() {
            List<Brick> bricksToRemove = new ArrayList<>();
            for (Brick brick : bricks) {
                if (brick.getX() == ballX && brick.getY() == ballY) {
                    brick.reduceDurability();
                    if (brick.getDurability() <= 0) {
                        bricksToRemove.add(brick);
                        levelCleared = bricks.isEmpty();
                    }
                    ballVY = -ballVY;
                    break;
                }
            }
            bricks.removeAll(bricksToRemove);
        }

        private void updateScore() {
            int previousBrickCount = bricks.size();
            handleBricks();
            int bricksRemoved = previousBrickCount - bricks.size();
            score += bricksRemoved * SCORE_INCREMENT;
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = BOARD_WIDTH / 2;
            ballY = PADDLE_Y - 1;
            ballVX = 0;
            ballVY = -1;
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

            public int getDurability() {
                return durability;
            }

            public void reduceDurability() {
                durability--;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}