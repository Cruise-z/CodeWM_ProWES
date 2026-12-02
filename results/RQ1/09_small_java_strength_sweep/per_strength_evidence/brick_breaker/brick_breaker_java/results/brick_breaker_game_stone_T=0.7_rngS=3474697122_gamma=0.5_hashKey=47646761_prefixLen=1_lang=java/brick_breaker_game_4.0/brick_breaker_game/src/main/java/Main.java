import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        engine.tick(Move.NONE);
        // Safe, no-IO demo: clear bricks, set ball to safe default, perform a tick
        engine.clearBricks();
        engine.setBall(5, 5, 1, 1);
        engine.tick(Move.NONE);
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int PADDLE_WIDTH = 5;
        private static final int BRICK_POINTS = 100;

        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private int paddleX;
        private int paddleY;
        private int score;
        private int lives;
        private boolean levelCleared;
        private final List<Brick> bricks;

        public Engine() {
            this.bricks = new ArrayList<>();
            reset();
        }

        public void reset() {
            ballX = BOARD_WIDTH / 2;
            ballY = PADDLE_Y - 1;
            ballVX = 1;
            ballVY = -1;
            paddleX = (BOARD_WIDTH - PADDLE_WIDTH) / 2;
            paddleY = PADDLE_Y;
            score = 0;
            lives = 3;
            levelCleared = false;
            bricks.clear();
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
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            } else if (move == Move.RIGHT && paddleX + PADDLE_WIDTH < BOARD_WIDTH) {
                paddleX++;
            }

            // 2) Ball motion
            int newBallX = ballX + ballVX;
            int newBallY = ballY + ballVY;

            // 3) Bottom loss check
            if (newBallY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4) Wall collisions
            if (newBallX <= 0 || newBallX >= BOARD_WIDTH - 1) {
                ballVX = -ballVX;
            }
            if (newBallY <= 0) {
                ballVY = -ballVY;
            }

            // 5) Paddle collisions
            if (newBallY == PADDLE_Y && newBallX >= paddleX && newBallX < paddleX + PADDLE_WIDTH) {
                ballVY = -ballVY;
            }

            // Update ball position after handling collisions
            ballX = newBallX;
            ballY = newBallY;

            // 6) Brick collisions
            boolean brickRemoved = false;
            for (Brick brick : new ArrayList<>(bricks)) {
                if (brick.collidesWith(ballX, ballY)) {
                    brick.durability--;
                    if (brick.durability <= 0) {
                        bricks.remove(brick);
                    }
                    brickRemoved = true;
                }
            }

            // 7) Score update
            if (brickRemoved) {
                score += BRICK_POINTS;
            }

            // 8) Level completion
            if (brickRemoved && bricks.isEmpty()) {
                levelCleared = true;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball at the default position
            ballX = BOARD_WIDTH / 2;
            ballY = PADDLE_Y - 1;
            // Reposition paddle to center
            paddleX = (BOARD_WIDTH - PADDLE_WIDTH) / 2;
            // Reverse the ball vertical direction
            ballVY = -ballVY;
            // Ensure levelCleared remains false until a new tick clears the level
            levelCleared = false;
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

            public boolean collidesWith(int ballX, int ballY) {
                return ballX >= x && ballX < x + 1 && ballY >= y && ballY < y + 1;
            }
        }
    }
}