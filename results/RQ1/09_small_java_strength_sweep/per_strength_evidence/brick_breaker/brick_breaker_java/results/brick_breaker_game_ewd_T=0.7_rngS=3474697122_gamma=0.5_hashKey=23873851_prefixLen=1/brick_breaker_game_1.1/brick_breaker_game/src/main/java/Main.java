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
        // Return normally without IO or exceptions
    }

    public enum Move {
        LEFT,
        RIGHT,
        NONE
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
            this.paddleX = BOARD_WIDTH / 2;
            this.ballX = BOARD_WIDTH / 2;
            this.ballY = BOARD_HEIGHT / 2;
            this.ballVX = 1;
            this.ballVY = 1;
            this.score = 0;
            this.lives = INITIAL_LIVES;
            this.levelCleared = false;
            this.bricks = new ArrayList<>();
        }

        public void reset() {
            this.paddleX = BOARD_WIDTH / 2;
            this.ballX = BOARD_WIDTH / 2;
            this.ballY = BOARD_HEIGHT / 2;
            this.ballVX = 1;
            this.ballVY = 1;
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
            this.bricks.add(new Brick(x, y, durability));
        }

        public void tick(Move move) {
            movePaddle(move);
            moveBall();
            if (handleBottomLoss()) {
                return;
            }
            handleWallAndPaddle();
            handleBricks();
            updateScore();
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

        private boolean handleBottomLoss() {
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return true;
            }
            return false;
        }

        private void repositionBallAndPaddleAfterLoss() {
            this.paddleX = BOARD_WIDTH / 2;
            this.ballX = BOARD_WIDTH / 2;
            this.ballY = BOARD_HEIGHT / 2;
        }

        private void handleWallAndPaddle() {
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX = -ballVX;
            }
            if (ballY <= 0) {
                ballVY = -ballVY;
            }
            if (ballY == PADDLE_Y && Math.abs(ballX - paddleX) <= 1) {
                ballVY = -ballVY;
            }
        }

        private void handleBricks() {
            levelCleared = false;
            boolean brickRemoved = false;
            for (int i = bricks.size() - 1; i >= 0; i--) {
                Brick brick = bricks.get(i);
                if (brick.getX() == ballX && brick.getY() == ballY) {
                    brick.reduceDurability();
                    if (brick.isDestroyed()) {
                        bricks.remove(i);
                        brickRemoved = true;
                    }
                }
            }
            if (bricks.isEmpty() && brickRemoved) {
                levelCleared = true;
            }
        }

        private void updateScore() {
            if (!bricks.isEmpty() && bricks.stream().noneMatch(brick -> !brick.isDestroyed())) {
                score += BRICK_HIT_SCORE * bricks.size();
            }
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

            public void reduceDurability() {
                durability--;
            }

            public boolean isDestroyed() {
                return durability <= 0;
            }
        }
    }
}