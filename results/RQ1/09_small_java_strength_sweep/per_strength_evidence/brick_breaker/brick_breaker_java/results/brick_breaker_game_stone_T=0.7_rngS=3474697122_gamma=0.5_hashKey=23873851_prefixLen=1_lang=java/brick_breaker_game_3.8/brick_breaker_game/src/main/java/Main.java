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
        // No further actions to demonstrate, just ensure no IO or exceptions
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int INITIAL_PADDLE_X = 4;
        private static final int INITIAL_PADDLE_Y = 8;
        private static final int INITIAL_BALL_X = 5;
        private static final int INITIAL_BALL_Y = 7;
        private static final int INITIAL_BALL_VX = 0;
        private static final int INITIAL_BALL_VY = -1;
        private static final int BRICK_HIT_SCORE = 100;
        private static final int INITIAL_LIVES = 3;

        private int paddleX;
        private int paddleY;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private List<Brick> bricks;
        private int score;
        private int lives;
        private boolean levelCleared;

        public Engine() {
            this.bricks = new ArrayList<>();
            this.reset();
        }

        public void reset() {
            this.paddleX = INITIAL_PADDLE_X;
            this.paddleY = INITIAL_PADDLE_Y;
            this.ballX = INITIAL_BALL_X;
            this.ballY = INITIAL_BALL_Y;
            this.ballVX = INITIAL_BALL_VX;
            this.ballVY = INITIAL_BALL_VY;
            this.bricks.clear();
            this.score = 0;
            this.lives = INITIAL_LIVES;
            this.levelCleared = false;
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
            // 1) Paddle move
            handlePaddleMove(move);

            // 2) Ball motion
            this.ballX += this.ballVX;
            this.ballY += this.ballVY;

            // 3) Bottom loss check
            if (this.ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4) Wall and paddle collisions
            handleWallCollision();
            handlePaddleCollision();

            // 5) Brick collisions
            boolean brickRemoved = handleBricks();

            // 6) Score update
            if (brickRemoved) {
                this.score += BRICK_HIT_SCORE;
            }

            // 7) Level cleared check
            if (brickRemoved && bricks.isEmpty()) {
                this.levelCleared = true;
            }
        }

        private void handlePaddleMove(Move move) {
            switch (move) {
                case LEFT:
                    if (this.paddleX > 0) {
                        this.paddleX -= 1;
                    }
                    break;
                case RIGHT:
                    if (this.paddleX < BOARD_WIDTH - 2) {
                        this.paddleX += 1;
                    }
                    break;
                case NONE:
                    // No move
                    break;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball and paddle without changing score, lives, or level state
            this.ballX = INITIAL_BALL_X;
            this.ballY = INITIAL_BALL_Y;
            this.paddleX = INITIAL_PADDLE_X;
        }

        private void handleWallCollision() {
            // Handle wall collisions (top, left, right)
            if (this.ballY <= 0) {
                this.ballY = 0;
                this.ballVY *= -1;
            }
            if (this.ballX <= 0) {
                this.ballX = 0;
                this.ballVX *= -1;
            }
            if (this.ballX >= BOARD_WIDTH - 1) {
                this.ballX = BOARD_WIDTH - 1;
                this.ballVX *= -1;
            }
        }

        private void handlePaddleCollision() {
            if (this.ballY == paddleY && this.ballX >= this.paddleX && this.ballX <= this.paddleX + 2) {
                this.ballY = paddleY - 1;
                this.ballVY *= -1;
            }
        }

        private boolean handleBricks() {
            boolean brickRemoved = false;
            for (int i = 0; i < bricks.size(); i++) {
                Brick brick = bricks.get(i);
                if (this.ballY == brick.getY() && this.ballX >= brick.getX() && this.ballX <= brick.getX() + 2) {
                    brick.reduceDurability();
                    if (brick.isDestroyed()) {
                        bricks.remove(i);
                        i--;  // Adjust index due to removal
                        brickRemoved = true;
                    }
                    this.ballVY *= -1;
                    break;
                }
            }
            return brickRemoved;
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

            public void reduceDurability() {
                this.durability--;
            }

            public boolean isDestroyed() {
                return this.durability <= 0;
            }
        }
    }

    public enum Move {
        LEFT,
        RIGHT,
        NONE
    }
}