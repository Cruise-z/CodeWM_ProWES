import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Safe, no-IO demo
        Engine engine = new Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 4, 0, -1);
        engine.addBrick(5, 3, 1);
        engine.tick(Move.NONE);
        // No further actions to demonstrate the engine state after one tick
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int INITIAL_LIVES = 3;
        private static final int BRICK_HIT_SCORE = 100;

        private int paddleX;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private int score;
        private int lives;
        private boolean levelCleared;
        private final List<Brick> bricks;

        public Engine() {
            this.bricks = new ArrayList<>();
            reset();
        }

        public void reset() {
            this.paddleX = BOARD_WIDTH / 2;
            this.ballX = BOARD_WIDTH / 2;
            this.ballY = BOARD_HEIGHT / 2;
            this.ballVX = 0;
            this.ballVY = 0;
            this.score = 0;
            this.lives = INITIAL_LIVES;
            this.levelCleared = false;
            this.bricks.clear();
        }

        public void setBall(int x, int y, int vx, int vy) {
            this.ballX = x;
            this.ballY = y;
            this.ballVX = vx;
            this.ballVY = vy;
        }

        public void clearBricks() {
            this.bricks.clear();
        }

        public void addBrick(int x, int y, int durability) {
            bricks.add(new Brick(x, y, durability));
        }

        public void tick(Move move) {
            movePaddle(move);
            moveBall();
            checkBottomCrossing();
            checkCollisions();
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
            this.ballX += this.ballVX;
            this.ballY += this.ballVY;

            // Handle horizontal walls
            if (this.ballX < 0) {
                this.ballX = 0;
                this.ballVX *= -1;
            } else if (this.ballX >= BOARD_WIDTH) {
                this.ballX = BOARD_WIDTH - 1;
                this.ballVX *= -1;
            }

            // Handle top wall
            if (this.ballY < 0) {
                this.ballY = 0;
                this.ballVY *= -1;
            }
        }

        private void checkBottomCrossing() {
            if (this.ballY >= BOARD_HEIGHT) {
                this.lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            this.ballX = BOARD_WIDTH / 2;
            this.ballY = BOARD_HEIGHT / 2;
            this.ballVX = 0;
            this.ballVY = 0;
            this.paddleX = BOARD_WIDTH / 2;
        }

        private void checkCollisions() {
            checkPaddleCollision();
            checkBricksCollisions();
        }

        private void checkPaddleCollision() {
            if (this.ballY == PADDLE_Y && Math.abs(this.ballX - this.paddleX) <= 1) {
                this.ballVY *= -1;
            }
        }

        private void checkBricksCollisions() {
            boolean brickRemoved = false;
            for (int i = 0; i < bricks.size(); i++) {
                Brick brick = bricks.get(i);
                if (brick.getX() == this.ballX && brick.getY() == this.ballY) {
                    brick.reduceDurability();
                    if (brick.isDestroyed()) {
                        bricks.remove(i);
                        i--; // Adjust index after removal
                        brickRemoved = true;
                    }
                    this.ballVY *= -1;
                    this.score += BRICK_HIT_SCORE;
                    break;
                }
            }
            this.levelCleared = brickRemoved && bricks.isEmpty();
        }

        public int getScore() {
            return this.score;
        }

        public int getLives() {
            return this.lives;
        }

        public boolean isLevelCleared() {
            return this.levelCleared;
        }

        public int getBrickCount() {
            return this.bricks.size();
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

            public void reduceDurability() {
                this.durability--;
            }

            public boolean isDestroyed() {
                return this.durability <= 0;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}