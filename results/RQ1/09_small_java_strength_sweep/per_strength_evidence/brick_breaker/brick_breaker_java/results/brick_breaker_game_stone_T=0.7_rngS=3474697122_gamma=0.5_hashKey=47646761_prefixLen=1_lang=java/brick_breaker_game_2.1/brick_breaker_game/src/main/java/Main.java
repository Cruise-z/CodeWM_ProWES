import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        // Safe demo: clear bricks, set ball, tick with no move
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Move.NONE);
        // No IO, no exception
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int PADDLE_WIDTH = 1;
        private static final int INITIAL_LIVES = 3;
        private static final int BRICK_POINTS = 100;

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
            bricks = new ArrayList<>();
            reset();
        }

        public void reset() {
            paddleX = BOARD_WIDTH / 2;
            ballX = BOARD_WIDTH / 2;
            ballY = PADDLE_Y - 1;
            ballVX = 1;
            ballVY = -1;
            bricks.clear();
            score = 0;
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
            // 1. Paddle move
            movePaddle(move);

            // 2. Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3. Bottom loss check
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4. Wall collisions
            handleWallCollisions();

            // 5. Paddle collisions
            handlePaddleCollisions();

            // 6. Brick collisions
            handleBricksCollisions();

            // 7. Level completion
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
                    if (paddleX < BOARD_WIDTH - PADDLE_WIDTH) {
                        paddleX++;
                    }
                    break;
                case NONE:
                    // Do nothing
                    break;
            }
        }

        private void handleWallCollisions() {
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX *= -1;
            }
            if (ballY <= 0) {
                ballVY *= -1;
            }
        }

        private void handlePaddleCollisions() {
            if (ballY == PADDLE_Y && ballX >= paddleX && ballX < paddleX + PADDLE_WIDTH) {
                ballVY *= -1;
            }
        }

        private void handleBricksCollisions() {
            Brick hitBrick = null;
            for (Brick brick : bricks) {
                if (brick.getX() <= ballX && ballX < brick.getX() + 1 &&
                    brick.getY() <= ballY && ballY < brick.getY() + 1) {
                    brick.decreaseDurability();
                    if (brick.getDurability() <= 0) {
                        hitBrick = brick;
                        score += BRICK_POINTS;
                    }
                    ballVY *= -1;
                    break;
                }
            }
            if (hitBrick != null) {
                bricks.remove(hitBrick);
                if (bricks.isEmpty()) {
                    levelCleared = true;
                }
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            paddleX = BOARD_WIDTH / 2;
            ballX = BOARD_WIDTH / 2;
            ballY = PADDLE_Y - 1;
            ballVX = 1;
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

            public void decreaseDurability() {
                durability--;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}