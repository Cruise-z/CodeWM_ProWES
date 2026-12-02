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
            ballX = 5;
            ballY = 5;
            ballVX = 0;
            ballVY = 0;
            paddleX = 5;
            score = 0;
            lives = 3;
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
            // 1) Paddle move
            movePaddle(move);

            // 2) Ball motion
            moveBall();

            // 3) Bottom loss check
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4) Wall and paddle collisions
            handleWallAndPaddleCollisions();

            // 5) Brick collision and removal
            int bricksRemoved = handleBricksCollision();

            // 6) Score update
            score += bricksRemoved * SCORE_PER_BRICK;
            levelCleared = bricksRemoved > 0 && bricks.isEmpty();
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

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = 5;
            ballY = 5;
            ballVX = 0;
            ballVY = 0;
            paddleX = 5;
        }

        private void handleWallAndPaddleCollisions() {
            // Left and right walls
            if (ballX < 0) {
                ballX = 0;
                ballVX = -ballVX;
            } else if (ballX >= BOARD_WIDTH) {
                ballX = BOARD_WIDTH - 1;
                ballVX = -ballVX;
            }

            // Top wall
            if (ballY < 0) {
                ballY = 0;
                ballVY = -ballVY;
            }

            // Paddle collision
            if (ballY == PADDLE_Y && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY = -ballVY;
            }
        }

        private int handleBricksCollision() {
            int bricksRemoved = 0;
            for (int i = bricks.size() - 1; i >= 0; i--) {
                Brick brick = bricks.get(i);
                if (ballX == brick.getX() && ballY == brick.getY()) {
                    brick.decreaseDurability();
                    if (brick.isDestroyed()) {
                        bricks.remove(i);
                        bricksRemoved++;
                    }
                    ballVY = -ballVY;
                    break;
                }
            }
            return bricksRemoved;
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

            public void decreaseDurability() {
                if (durability > 0) {
                    durability--;
                }
            }

            public boolean isDestroyed() {
                return durability == 0;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}