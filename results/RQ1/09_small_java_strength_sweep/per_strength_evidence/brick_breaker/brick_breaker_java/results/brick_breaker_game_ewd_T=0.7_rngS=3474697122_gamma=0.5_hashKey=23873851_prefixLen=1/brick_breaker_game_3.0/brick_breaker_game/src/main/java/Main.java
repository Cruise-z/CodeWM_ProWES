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
        // No further actions to demonstrate the engine state after the tick
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int INITIAL_PADDLE_X = 5; // Center of the board at y=8
        private static final int INITIAL_BALL_X = 5;   // Safe default x position
        private static final int INITIAL_BALL_Y = 7;   // Safe default y position above paddle
        private static final int INITIAL_BALL_VX = 0;  // No horizontal velocity
        private static final int INITIAL_BALL_VY = -1; // Initial upwards velocity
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
            this.bricks.clear(); // Reset any existing bricks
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
            this.bricks.add(new int[]{x, y, durability});
        }

        public void tick(Move move) {
            this.movePaddle(move);
            this.moveBall();
            this.checkBottomCrossing();
            this.handleWallCollisions();
            this.handleBricks();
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

        private void movePaddle(Move move) {
            switch (move) {
                case LEFT:
                    if (this.paddleX > 0) {
                        this.paddleX -= 1;
                    }
                    break;
                case RIGHT:
                    if (this.paddleX < BOARD_WIDTH - 1) {
                        this.paddleX += 1;
                    }
                    break;
                case NONE:
                    // No movement needed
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
                this.repositionBallAndPaddleAfterLoss();
                this.levelCleared = false; // Do not set level cleared on life loss
                return; // Exit tick early after handling bottom crossing
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            this.ballX = INITIAL_BALL_X;
            this.ballY = INITIAL_BALL_Y;
            this.ballVX = INITIAL_BALL_VX;
            this.ballVY = INITIAL_BALL_VY;
            this.paddleX = INITIAL_PADDLE_X;
        }

        private void handleWallCollisions() {
            if (this.ballX <= 0 || this.ballX >= BOARD_WIDTH - 1) {
                this.ballVX = -this.ballVX;
            }

            if (this.ballY <= 0) {
                this.ballVY = -this.ballVY;
            }

            if (this.ballY == BOARD_HEIGHT - 2) { // One row above paddle
                int paddleLeft = this.paddleX;
                int paddleRight = this.paddleX + 2; // Assuming paddle width of 3 cells
                if (this.ballX >= paddleLeft && this.ballX <= paddleRight) {
                    this.ballVY = -this.ballVY;
                    // Adjust ball x-velocity based on where it hits the paddle
                    if (this.ballX < paddleX) {
                        this.ballVX = -1;
                    } else if (this.ballX > paddleX) {
                        this.ballVX = 1;
                    } else {
                        this.ballVX = 0;
                    }
                }
            }
        }

        private void handleBricks() {
            List<int[]> bricksToRemove = new ArrayList<>();

            for (int[] brick : this.bricks) {
                int brickX = brick[0];
                int brickY = brick[1];
                int brickDurability = brick[2];

                if (brickY == this.ballY && this.ballX >= brickX && this.ballX < brickX + 2) {
                    // Collision detected
                    brickDurability--;
                    if (brickDurability <= 0) {
                        bricksToRemove.add(brick);
                    } else {
                        brick[2] = brickDurability; // Update durability
                    }
                    // Reverse vertical ball direction upon collision with brick
                    this.ballVY = -this.ballVY;
                    // Increment score for breaking a brick
                    this.score += 100;
                }
            }

            this.bricks.removeAll(bricksToRemove);

            if (bricks.isEmpty() && !bricksToRemove.isEmpty()) {
                this.levelCleared = true;
            } else {
                this.levelCleared = false;
            }
        }
    }

    public enum Move {
        LEFT,
        RIGHT,
        NONE
    }
}