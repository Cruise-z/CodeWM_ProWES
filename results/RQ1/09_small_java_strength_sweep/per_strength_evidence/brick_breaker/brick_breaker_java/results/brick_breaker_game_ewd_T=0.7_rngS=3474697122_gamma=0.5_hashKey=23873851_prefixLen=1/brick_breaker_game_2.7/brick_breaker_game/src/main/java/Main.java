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
        // No further actions to demonstrate the engine state after the tick
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int INITIAL_PADDLE_X = 5; // Center of the board at y=8
        private static final int INITIAL_BALL_X = 5;   // Safe default x position
        private static final int INITIAL_BALL_Y = 7;   // Safe default y position above paddle
        private static final int INITIAL_BALL_VX = 0;  // No horizontal velocity
        private static final int INITIAL_BALL_VY = -1; // Initial downward velocity
        private static final int INITIAL_SCORE = 0;
        private static final int INITIAL_LIVES = 3;

        private int paddleX;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private int score;
        private int lives;
        private boolean levelCleared;
        private final List<int[]> bricks; // List of [x, y, durability] for each brick

        public Engine() {
            this.bricks = new ArrayList<>();
            this.reset();
        }

        public void reset() {
            this.paddleX = INITIAL_PADDLE_X;
            this.ballX = INITIAL_BALL_X;
            this.ballY = INITIAL_BALL_Y;
            this.ballVX = INITIAL_BALL_VX;
            this.ballVY = INITIAL_BALL_VY;
            this.score = INITIAL_SCORE;
            this.lives = INITIAL_LIVES;
            this.levelCleared = false;
            this.bricks.clear(); // Clear any existing bricks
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
            if (x >= 0 && x < BOARD_WIDTH && y >= 0 && y < BOARD_HEIGHT) {
                this.bricks.add(new int[]{x, y, durability});
            }
        }

        public void tick(Move move) {
            // 1. Paddle move
            switch (move) {
                case LEFT:
                    if (this.paddleX > 0) {
                        this.paddleX--;
                    }
                    break;
                case RIGHT:
                    if (this.paddleX < BOARD_WIDTH - 1) {
                        this.paddleX++;
                    }
                    break;
                case NONE:
                    // Do nothing
                    break;
            }

            // 2. Ball motion
            this.ballX += this.ballVX;
            this.ballY += this.ballVY;

            // 3. Bottom loss check
            if (this.ballY >= BOARD_HEIGHT) {
                this.handleBottomLoss();
                return; // Exit tick early after handling bottom loss
            }

            // 4. Wall and paddle collisions
            this.handleWallCollision();
            this.handlePaddleCollision();

            // 5. Brick collisions
            this.handleBricks();

            // 6. Score update
            this.updateScore();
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

        private void handleBottomLoss() {
            this.lives--;
            if (this.lives <= 0) {
                this.reset();
            } else {
                this.repositionBallAndPaddleAfterLoss();
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            this.ballX = INITIAL_BALL_X;
            this.ballY = INITIAL_BALL_Y;
            this.ballVX = INITIAL_BALL_VX;
            this.ballVY = INITIAL_BALL_VY;
            this.paddleX = INITIAL_PADDLE_X;
        }

        private void handleWallCollision() {
            if (this.ballX <= 0 || this.ballX >= BOARD_WIDTH - 1) {
                this.ballVX = -this.ballVX;
            }
            if (this.ballY <= 0) {
                this.ballVY = -this.ballVY;
            }
        }

        private void handlePaddleCollision() {
            if (this.ballY == BOARD_HEIGHT - 2 && this.ballX >= this.paddleX && this.ballX <= this.paddleX + 2) {
                this.ballVY = -this.ballVY;
            }
        }

        private void handleBricks() {
            List<int[]> bricksToRemove = new ArrayList<>();
            int bricksRemoved = 0;
            for (int[] brick : this.bricks) {
                int brickX = brick[0];
                int brickY = brick[1];
                int brickDurability = brick[2];

                if (this.ballY == brickY && this.ballY == this.ballY + 1 &&
                    Math.abs(this.ballX - brickX) <= 1 &&
                    brickDurability > 0) {
                    brickDurability--;
                    if (brickDurability == 0) {
                        bricksToRemove.add(brick);
                        bricksRemoved++;
                    } else {
                        brick[2] = brickDurability; // Update durability
                    }
                    // Reverse vertical velocity on hit
                    this.ballVY = -this.ballVY;
                    break; // Assuming the ball can only hit one brick per tick
                }
            }

            this.bricks.removeAll(bricksToRemove);
            this.levelCleared = bricksRemoved > 0 && this.bricks.isEmpty();
        }

        private void updateScore() {
            if (this.levelCleared) {
                this.score += 100; // +100 points per brick removed
            }
        }
    }

    public enum Move {
        LEFT,
        RIGHT,
        NONE
    }
}