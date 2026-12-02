import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();

        // Run a simple demo without input/output
        engine.tick(Move.NONE);
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int BALL_START_X = 5;
        private static final int BALL_START_Y = 7;
        private static final int BALL_START_VX = 0;
        private static final int BALL_START_VY = -1;
        private static final int SCORE_INCREMENT = 100;
        private static final int DEFAULT_LIVES = 3;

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
            reset();
        }

        public void reset() {
            paddleX = BOARD_WIDTH / 2;
            ballX = BALL_START_X;
            ballY = BALL_START_Y;
            ballVX = BALL_START_VX;
            ballVY = BALL_START_VY;
            bricks = new ArrayList<>();
            score = 0;
            lives = DEFAULT_LIVES;
            levelCleared = false;
        }

        public void setBall(int x, int y, int vx, int vy) {
            this.ballX = x;
            this.ballY = y;
            this.ballVX = vx;
            this.ballVY = vy;
        }

        public void clearBricks() {
            bricks.clear();
        }

        public void addBrick(int x, int y, int durability) {
            bricks.add(new Brick(x, y, durability));
        }

        public void tick(Move move) {
            // 1. Paddle move
            movePaddle(move);

            // 2. Ball motion
            moveBall();

            // 3. Bottom loss check
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4. Wall, top, and paddle collisions
            handleWallAndPaddle();

            // 5. Brick collision
            List<Brick> removedBricks = handleBricks();
            if (!removedBricks.isEmpty()) {
                for (Brick removed : removedBricks) {
                    score += SCORE_INCREMENT;
                }
                levelCleared = bricks.isEmpty();
            }

            // 6. Score update
            // Already handled in brick removal
        }

        private void movePaddle(Move move) {
            switch (move) {
                case LEFT:
                    paddleX = Math.max(0, paddleX - 1);
                    break;
                case RIGHT:
                    paddleX = Math.min(BOARD_WIDTH - 1, paddleX + 1);
                    break;
                case NONE:
                    break;
            }
        }

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball to a default starting point
            setBall(BALL_START_X, BALL_START_Y, BALL_START_VX, BALL_START_VY);
            // Center paddle
            paddleX = BOARD_WIDTH / 2;
        }

        private void handleWallAndPaddle() {
            // Handle left wall
            if (ballX <= 0) {
                ballVX = -ballVX;
                ballX = 0;
            }
            // Handle right wall
            if (ballX >= BOARD_WIDTH - 1) {
                ballVX = -ballVX;
                ballX = BOARD_WIDTH - 1;
            }
            // Handle top wall
            if (ballY <= 0) {
                ballVY = -ballVY;
                ballY = 0;
            }
            // Handle paddle collision
            if (ballY == PADDLE_Y && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY = -ballVY;
            }
        }

        private List<Brick> handleBricks() {
            List<Brick> removedBricks = new ArrayList<>();
            for (Brick brick : bricks) {
                if (ballX >= brick.getX() && ballX <= brick.getX() + 1 &&
                    ballY >= brick.getY() && ballY <= brick.getY() + 1) {
                    brick.decrementDurability();
                    if (brick.getDurability() <= 0) {
                        removedBricks.add(brick);
                    }
                    ballVY = -ballVY;
                    break;
                }
            }
            bricks.removeAll(removedBricks);
            return removedBricks;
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

            public int getDurability() {
                return durability;
            }

            public void decrementDurability() {
                this.durability--;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}