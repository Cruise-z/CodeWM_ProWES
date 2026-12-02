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
        private static final int INITIAL_LIVES = 3;
        private static final int BRICK_SCORE = 100;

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
            ballY = 7;
            ballVX = 0;
            ballVY = 1;
            paddleX = 4;
            score = 0;
            lives = INITIAL_LIVES;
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
            levelCleared = false;

            // 1) Paddle move
            handlePaddleMove(move);

            // 2) Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3) Bottom loss check
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                if (lives > 0) {
                    repositionBallAndPaddleAfterLoss();
                }
                return;
            }

            // 4) Wall and paddle collisions
            handleWallAndPaddle();

            // 5) Brick collision/removal
            handleBricks();

            // 6) Score update
            updateScore();
        }

        private void handlePaddleMove(Move move) {
            switch (move) {
                case LEFT:
                    paddleX = Math.max(paddleX - 1, 0);
                    break;
                case RIGHT:
                    paddleX = Math.min(paddleX + 1, BOARD_WIDTH - 2);
                    break;
                case NONE:
                    // Do nothing
                    break;
            }
        }

        private void handleWallAndPaddle() {
            // Handle left and right walls
            if (ballX < 0 || ballX >= BOARD_WIDTH) {
                ballVX *= -1;
            }

            // Handle top wall
            if (ballY < 0) {
                ballVY *= -1;
            }

            // Handle paddle collision
            if (ballY == PADDLE_Y && ballX >= paddleX && ballX < paddleX + 2) {
                ballVY *= -1;
            }
        }

        private void handleBricks() {
            for (int i = 0; i < bricks.size(); i++) {
                Brick brick = bricks.get(i);
                if (brick.getX() <= ballX && ballX < brick.getX() + 1 &&
                    brick.getY() <= ballY && ballY < brick.getY() + 1) {
                    brick.decreaseDurability();
                    if (brick.getDurability() == 0) {
                        bricks.remove(i);
                        i--; // Adjust index after removal
                        levelCleared = bricks.isEmpty();
                    }
                }
            }
        }

        private void updateScore() {
            int bricksRemovedThisTick = bricks.stream().filter(brick -> brick.getDurability() == 0).count();
            score += bricksRemovedThisTick * BRICK_SCORE;
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = 5;
            ballY = 7;
            ballVX = 0;
            ballVY = 1;
            paddleX = 4;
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

            public int getDurability() {
                return durability;
            }

            public void decreaseDurability() {
                durability--;
            }
        }
    }

    public enum Move {
        LEFT,
        RIGHT,
        NONE
    }
}