import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        // Optional safe demo
        engine.setBall(5, 5, 1, -1);
        engine.tick(Move.NONE);
        // Return normally without exceptions
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int BALL_DEFAULT_X = 5;
        private static final int BALL_DEFAULT_Y = 5;
        private static final int BALL_DEFAULT_VX = 1;
        private static final int BALL_DEFAULT_VY = -1;
        private static final int INITIAL_SCORE = 0;
        private static final int INITIAL_LIVES = 3;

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
            ballX = BALL_DEFAULT_X;
            ballY = BALL_DEFAULT_Y;
            ballVX = BALL_DEFAULT_VX;
            ballVY = BALL_DEFAULT_VY;
            bricks = new ArrayList<>();
            score = INITIAL_SCORE;
            lives = INITIAL_LIVES;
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
            levelCleared = false;
            movePaddle(move);
            moveBall();
            checkBottomLoss();
            handleWallAndPaddleCollisions();
            handleBricks();
            updateScoreAndLevel();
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
                    // No movement
                    break;
            }
        }

        private void moveBall() {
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

        private void handleWallAndPaddleCollisions() {
            // Left wall collision
            if (ballX <= 0) {
                ballVX = -ballVX;
                ballX = 0;
            }
            // Right wall collision
            if (ballX >= BOARD_WIDTH - 1) {
                ballVX = -ballVX;
                ballX = BOARD_WIDTH - 1;
            }
            // Top wall collision
            if (ballY <= 0) {
                ballVY = -ballVY;
                ballY = 0;
            }
            // Paddle collision
            if (ballY == PADDLE_Y && Math.abs(ballX - paddleX) <= 1) {
                ballVY = -ballVY;
            }
        }

        private void handleBricks() {
            List<Brick> bricksToRemove = new ArrayList<>();
            for (Brick brick : bricks) {
                if (brick.getX() == ballX && brick.getY() == ballY) {
                    brick.decreaseDurability();
                    if (brick.getDurability() == 0) {
                        bricksToRemove.add(brick);
                    }
                    ballVY = -ballVY;
                    break;
                }
            }
            bricks.removeAll(bricksToRemove);
            if (!bricksToRemove.isEmpty()) {
                levelCleared = bricks.isEmpty();
            }
        }

        private void updateScoreAndLevel() {
            for (Brick brick : bricks) {
                if (brick.getDurability() == 0) {
                    score += 100;
                }
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = BALL_DEFAULT_X;
            ballY = BALL_DEFAULT_Y;
            ballVX = BALL_DEFAULT_VX;
            ballVY = BALL_DEFAULT_VY;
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

            public void decreaseDurability() {
                if (durability > 0) {
                    durability--;
                }
            }
        }
    }
}