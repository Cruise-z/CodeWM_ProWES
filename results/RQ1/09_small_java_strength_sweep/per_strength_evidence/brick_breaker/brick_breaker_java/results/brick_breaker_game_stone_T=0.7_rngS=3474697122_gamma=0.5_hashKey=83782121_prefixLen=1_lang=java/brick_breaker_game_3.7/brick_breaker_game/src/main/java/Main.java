import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        // Optional safe demo
        engine.setBall(5, 5, 1, -1);
        engine.tick(Move.NONE);
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int BALL_RADIUS = 1;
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
            initializeGame();
        }

        public void reset() {
            initializeGame();
        }

        private void initializeGame() {
            paddleX = BOARD_WIDTH / 2;
            ballX = BOARD_WIDTH / 2;
            ballY = BOARD_HEIGHT / 2;
            ballVX = 1;
            ballVY = -1;
            bricks = new ArrayList<>();
            score = 0;
            lives = 3;
            levelCleared = false;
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
            updateBallPosition();
            checkBottomLoss();
            handleCollisionsWithWallsAndPaddle();
            handleCollisionsWithBricks();
            updateScore();
        }

        private void movePaddle(Move move) {
            switch (move) {
                case LEFT:
                    if (paddleX > 0) paddleX--;
                    break;
                case RIGHT:
                    if (paddleX < BOARD_WIDTH - 1) paddleX++;
                    break;
                case NONE:
                    // Do nothing
                    break;
            }
        }

        private void updateBallPosition() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private void checkBottomLoss() {
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                if (lives > 0) {
                    repositionBallAndPaddleAfterLoss();
                }
            }
        }

        private void handleCollisionsWithWallsAndPaddle() {
            if (ballX - BALL_RADIUS < 0 || ballX + BALL_RADIUS >= BOARD_WIDTH) {
                ballVX *= -1;
            }
            if (ballY - BALL_RADIUS < 0) {
                ballVY *= -1;
            }
            if (ballY + BALL_RADIUS >= PADDLE_Y && Math.abs(paddleX - ballX) <= BALL_RADIUS) {
                ballVY *= -1;
            }
        }

        private void handleCollisionsWithBricks() {
            List<Brick> bricksToRemove = new ArrayList<>();
            for (Brick brick : bricks) {
                if (Math.abs(brick.getX() - ballX) <= BALL_RADIUS && Math.abs(brick.getY() - ballY) <= BALL_RADIUS) {
                    brick.setDurability(brick.getDurability() - 1);
                    if (brick.getDurability() <= 0) {
                        bricksToRemove.add(brick);
                    }
                    ballVY *= -1;
                }
            }
            bricks.removeAll(bricksToRemove);
            if (!bricksToRemove.isEmpty()) {
                levelCleared = bricks.size() == 0;
            }
        }

        private void updateScore() {
            for (Brick brick : bricks) {
                if (brick.getDurability() <= 0) {
                    score += BRICK_HIT_SCORE;
                }
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            paddleX = BOARD_WIDTH / 2;
            ballX = BOARD_WIDTH / 2;
            ballY = BOARD_HEIGHT / 2;
            ballVX = 1;
            ballVY = -1;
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

            public int getX() {
                return x;
            }

            public int getY() {
                return y;
            }

            public int getDurability() {
                return durability;
            }

            public void setDurability(int durability) {
                this.durability = durability;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}