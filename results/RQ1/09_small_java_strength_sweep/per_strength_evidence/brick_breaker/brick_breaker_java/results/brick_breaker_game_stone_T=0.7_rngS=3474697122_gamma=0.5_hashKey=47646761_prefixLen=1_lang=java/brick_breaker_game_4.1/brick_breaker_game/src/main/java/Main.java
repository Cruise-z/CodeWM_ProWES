import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        engine.tick(Move.NONE);
        // Safe, no-IO demo: clear bricks, set safe ball, perform a tick
        engine.clearBricks();
        engine.setBall(5, 5, 1, 1);
        engine.tick(Move.NONE);
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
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
            paddleX = 5;  // Centered paddle
            ballX = 5;
            ballY = 5;
            ballVX = 1;
            ballVY = 1;
            bricks.clear();
            score = 0;
            lives = 3;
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
            // 1) Paddle move
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            } else if (move == Move.RIGHT && paddleX < BOARD_WIDTH - 1) {
                paddleX++;
            }

            // 2) Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3) Bottom loss check
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4) Wall collisions
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX = -ballVX;
            }
            if (ballY <= 0) {
                ballVY = -ballVY;
            }

            // 5) Paddle collisions
            if (ballY == PADDLE_Y && ballX >= paddleX && ballX < paddleX + 3) {
                ballVY = -ballVY;
            }

            // 6) Brick collisions
            boolean brickHit = false;
            for (Brick brick : bricks) {
                if (brick.getX() == ballX && brick.getY() == ballY && brick.isAlive()) {
                    brickHit = true;
                    brick.decreaseDurability();
                    if (!brick.isAlive()) {
                        bricks.remove(brick);
                    }
                    break;
                }
            }
            if (brickHit) {
                ballVY = -ballVY;
                score += BRICK_POINTS;
                levelCleared = bricks.isEmpty();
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

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball and paddle to safe starting points
            // This method should NOT affect lives, score, levelCleared, bricks, etc.
            ballX = 5;
            ballY = 5;
            ballVX = 1;
            ballVY = 1;
            paddleX = 5;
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

            public boolean isAlive() {
                return durability > 0;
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