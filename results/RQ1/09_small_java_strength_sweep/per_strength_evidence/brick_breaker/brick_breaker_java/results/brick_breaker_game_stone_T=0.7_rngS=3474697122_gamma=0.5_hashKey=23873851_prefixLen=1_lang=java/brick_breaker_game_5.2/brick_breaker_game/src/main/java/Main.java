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
        // No further actions to demonstrate, ensure no IO or exceptions
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int INITIAL_PADDLE_X = 5;
        private static final int INITIAL_PADDLE_Y = 8;
        private static final int INITIAL_BALL_X = 3;
        private static final int INITIAL_BALL_Y = 7;
        private static final int INITIAL_BALL_VX = 0;
        private static final int INITIAL_BALL_VY = 0;
        private static final int INITIAL_SCORE = 0;
        private static final int INITIAL_LIVES = 3;

        private int paddleX;
        private int paddleY;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private boolean levelCleared;
        private int score;
        private int lives;
        private final List<Brick> bricks;

        public Engine() {
            this.bricks = new ArrayList<>();
            reset();
        }

        public void reset() {
            this.paddleX = INITIAL_PADDLE_X;
            this.paddleY = INITIAL_PADDLE_Y;
            this.ballX = INITIAL_BALL_X;
            this.ballY = INITIAL_BALL_Y;
            this.ballVX = INITIAL_BALL_VX;
            this.ballVY = INITIAL_BALL_VY;
            this.score = INITIAL_SCORE;
            this.lives = INITIAL_LIVES;
            this.bricks.clear();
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
            movePaddle(move);
            moveBall();
            checkBottomCrossing();
            checkCollisions();
        }

        private void movePaddle(Move move) {
            switch (move) {
                case LEFT:
                    if (paddleX > 0) {
                        paddleX -= 1;
                    }
                    break;
                case RIGHT:
                    if (paddleX < BOARD_WIDTH - 2) {
                        paddleX += 1;
                    }
                    break;
                case NONE:
                    // Do nothing
                    break;
            }
        }

        private void moveBall() {
            this.ballX += this.ballVX;
            this.ballY += this.ballVY;
        }

        private void checkBottomCrossing() {
            if (this.ballY >= BOARD_HEIGHT) {
                this.lives -= 1;
                repositionBallAndPaddleAfterLoss();
                this.levelCleared = false;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            this.ballX = INITIAL_BALL_X;
            this.ballY = INITIAL_BALL_Y;
            this.ballVX = INITIAL_BALL_VX;
            this.ballVY = INITIAL_BALL_VY;
            this.paddleX = INITIAL_PADDLE_X;
        }

        private void checkCollisions() {
            checkWallsAndPaddle();
            checkBricks();
        }

        private void checkWallsAndPaddle() {
            // Check left and right walls
            if (this.ballX <= 0 || this.ballX >= BOARD_WIDTH - 1) {
                this.ballVX *= -1;
            }

            // Check top wall
            if (this.ballY <= 0) {
                this.ballVY *= -1;
            }

            // Check paddle collision
            if (this.ballY == paddleY && this.ballX >= this.paddleX && this.ballX < this.paddleX + 2) {
                this.ballVY *= -1;
            }
        }

        private void checkBricks() {
            boolean brickRemoved = false;
            for (int i = 0; i < bricks.size(); i++) {
                Brick brick = this.bricks.get(i);
                if (this.ballY == brick.getY() && this.ballY - 1 == brick.getY() + 1 &&
                    this.ballX >= brick.getX() && this.ballX < brick.getX() + 2) {
                    brick.durability--;
                    if (brick.durability == 0) {
                        this.bricks.remove(i);
                        this.score += 100;
                        brickRemoved = true;
                    }
                    this.ballVY *= -1;
                    break;
                }
            }
            if (brickRemoved && this.bricks.isEmpty()) {
                this.levelCleared = true;
            }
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
                return this.x;
            }

            public int getY() {
                return this.y;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}