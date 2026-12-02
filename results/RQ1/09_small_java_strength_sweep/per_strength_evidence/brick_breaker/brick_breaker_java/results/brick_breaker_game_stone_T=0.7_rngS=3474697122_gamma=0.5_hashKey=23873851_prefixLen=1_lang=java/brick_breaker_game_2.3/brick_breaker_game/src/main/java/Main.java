import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Safe, no-IO demo
        Engine engine = new Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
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
            checkWallCollisions();
            checkPaddleCollision();
            checkBricksCollisions();
        }

        private void checkWallCollisions() {
            if (this.ballX <= 0 || this.ballX >= BOARD_WIDTH - 1) {
                this.ballVX *= -1;
            }
            if (this.ballY <= 0) {
                this.ballVY *= -1;
            }
        }

        private void checkPaddleCollision() {
            if (this.ballY == PADDLE_Y && this.ballX >= paddleX && this.ballX <= paddleX + 1) {
                this.ballVY *= -1;
            }
        }

        private void checkBricksCollisions() {
            boolean brickRemoved = false;
            for (int i = 0; i < bricks.size(); i++) {
                Brick brick = bricks.get(i);
                if (this.ballY == brick.y && this.ballX == brick.x) {
                    brick.durability--;
                    if (brick.durability <= 0) {
                        bricks.remove(i);
                        i--;
                        this.score += BRICK_HIT_SCORE;
                        brickRemoved = true;
                    }
                    this.ballVY *= -1;
                    break;
                }
            }
            this.levelCleared = brickRemoved && bricks.isEmpty();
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
            int x;
            int y;
            int durability;

            public Brick(int x, int y, int durability) {
                this.x = x;
                this.y = y;
                this.durability = durability;
            }
        }
    }

    public enum Move {
        LEFT,
        RIGHT,
        NONE
    }
}