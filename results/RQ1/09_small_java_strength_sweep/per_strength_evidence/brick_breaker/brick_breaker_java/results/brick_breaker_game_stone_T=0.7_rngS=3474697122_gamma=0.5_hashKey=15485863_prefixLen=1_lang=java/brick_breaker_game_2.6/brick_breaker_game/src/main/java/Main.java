import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        
        // Optional safe demo: clearBricks(), setBall(safe), tick(NONE)
        engine.clearBricks();
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int SCORE_PER_BRICK = 100;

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
            score = 0;
            lives = 3;
            levelCleared = false;
            paddleX = BOARD_WIDTH / 2;
            ballX = BOARD_WIDTH / 2;
            ballY = PADDLE_Y - 1;
            ballVX = 0;
            ballVY = -1;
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
            movePaddle(move);

            // 2) Ball motion
            moveBall();

            // 3) Bottom loss check
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                if (lives > 0) {
                    repositionBallAndPaddleAfterLoss();
                }
                return;
            }

            // 4) Wall and paddle collisions
            handleWallAndPaddleCollisions();

            // 5) Brick collision and removal
            int bricksRemoved = handleBricks();

            // 6) Score and level completion update
            score += bricksRemoved * SCORE_PER_BRICK;
            if (bricks.isEmpty() && bricksRemoved > 0) {
                levelCleared = true;
            }
        }

        private void movePaddle(Move move) {
            switch (move) {
                case LEFT:
                    if (paddleX > 0) paddleX--;
                    break;
                case RIGHT:
                    if (paddleX < BOARD_WIDTH - 1) paddleX++;
                    break;
                case NONE:
                default:
                    break;
            }
        }

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private void handleWallAndPaddleCollisions() {
            // Left and right walls
            if (ballX < 0 || ballX >= BOARD_WIDTH) {
                ballVX = -ballVX;
                ballX = Math.max(0, Math.min(ballX, BOARD_WIDTH - 1));
            }

            // Top wall
            if (ballY < 0) {
                ballVY = -ballVY;
                ballY = 0;
            }

            // Paddle
            if (ballY == PADDLE_Y && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY = -ballVY;
                ballY = PADDLE_Y - 1;
            }
        }

        private int handleBricks() {
            int bricksRemoved = 0;
            for (int i = 0; i < bricks.size(); i++) {
                Brick brick = bricks.get(i);
                if (brick.getX() == ballX && brick.getY() == ballY) {
                    if (brick.getDurability() > 0) {
                        brick.setDurability(brick.getDurability() - 1);
                        if (brick.getDurability() == 0) {
                            bricks.remove(i);
                            i--; // Adjust index after removal
                            bricksRemoved++;
                        }
                    }
                }
            }
            return bricksRemoved;
        }

        private void repositionBallAndPaddleAfterLoss() {
            paddleX = BOARD_WIDTH / 2;
            ballX = BOARD_WIDTH / 2;
            ballY = PADDLE_Y - 1;
            ballVX = 0;
            ballVY = -1;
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

            public void setDurability(int durability) {
                this.durability = durability;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}