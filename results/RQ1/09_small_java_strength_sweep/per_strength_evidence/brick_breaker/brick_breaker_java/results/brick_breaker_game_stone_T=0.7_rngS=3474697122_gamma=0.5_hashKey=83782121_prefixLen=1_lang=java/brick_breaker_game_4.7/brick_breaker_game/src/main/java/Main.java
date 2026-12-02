import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        // Optional safe demo
        engine.setBall(5, 5, 1, 0); // Example initial ball setup
        engine.tick(Move.NONE);
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int BALL_INIT_X = 5;
        private static final int BALL_INIT_Y = 5;
        private static final int BALL_INIT_VX = 1;
        private static final int BALL_INIT_VY = 0;
        private static final int DEFAULT_LIVES = 3;
        private static final int DEFAULT_SCORE = 0;
        private static final int DEFAULT_BRICK_SCORE = 100;

        private int paddleX;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private int score;
        private int lives;
        private boolean levelCleared;
        private List<Brick> bricks;

        public Engine() {
            reset();
        }

        public void reset() {
            paddleX = (BOARD_WIDTH - 1) / 2; // Center of the board
            ballX = BALL_INIT_X;
            ballY = BALL_INIT_Y;
            ballVX = BALL_INIT_VX;
            ballVY = BALL_INIT_VY;
            score = DEFAULT_SCORE;
            lives = DEFAULT_LIVES;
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
            if (durability > 0) {
                bricks.add(new Brick(x, y, durability));
            }
        }

        public void tick(Move move) {
            // 1) Paddle movement
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            } else if (move == Move.RIGHT && paddleX < BOARD_WIDTH - 1) {
                paddleX++;
            }

            // 2) Ball movement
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

            // 4) Wall collision handling
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX = -ballVX;
            }
            if (ballY <= 0) {
                ballVY = -ballVY;
            }
            if (ballY == PADDLE_Y && Math.abs(paddleX - ballX) <= 1) {
                ballVY = -ballVY;
            }

            // 5) Brick collision handling
            boolean brickRemoved = false;
            for (int i = 0; i < bricks.size(); i++) {
                Brick brick = bricks.get(i);
                if (Math.abs(brick.getX() - ballX) <= 1 && Math.abs(brick.getY() - ballY) <= 1) {
                    brick.setDurability(brick.getDurability() - 1);
                    if (brick.getDurability() <= 0) {
                        bricks.remove(i);
                        i--;
                        brickRemoved = true;
                    }
                }
            }

            // 6) Score update
            if (brickRemoved) {
                score += DEFAULT_BRICK_SCORE;
                if (bricks.isEmpty()) {
                    levelCleared = true;
                }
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
            paddleX = (BOARD_WIDTH - 1) / 2;
            ballX = BALL_INIT_X;
            ballY = BALL_INIT_Y;
            ballVX = BALL_INIT_VX;
            ballVY = BALL_INIT_VY;
            levelCleared = false;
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

            public void setDurability(int durability) {
                this.durability = durability;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}