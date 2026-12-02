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
            ballX = BALL_DEFAULT_X;
            ballY = BALL_DEFAULT_Y;
            ballVX = BALL_DEFAULT_VX;
            ballVY = BALL_DEFAULT_VY;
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
            movePaddle(move);
            moveBall();
            checkBottomBoundaryLoss();
            handleWallAndPaddleCollisions();
            handleBricks();
            updateScore();
        }

        private void movePaddle(Move move) {
            switch (move) {
                case LEFT:
                    if (paddleX > 0) {
                        paddleX--;
                    }
                    break;
                case RIGHT:
                    if (paddleX < BOARD_WIDTH - PADDLE_WIDTH) {
                        paddleX++;
                    }
                    break;
                case NONE:
                default:
                    // Do nothing
                    break;
            }
        }

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private void checkBottomBoundaryLoss() {
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                if (lives <= 0) {
                    // Handle game over if needed
                }
                repositionBallAndPaddleAfterLoss();
            }
        }

        private void handleWallAndPaddleCollisions() {
            // Handle horizontal walls
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX = -ballVX;
            }

            // Handle vertical wall
            if (ballY <= 0) {
                ballVY = -ballVY;
            }

            // Handle paddle collision
            if (ballY == PADDLE_Y && ballX >= paddleX && ballX < paddleX + PADDLE_WIDTH) {
                ballVY = -ballVY;
            }
        }

        private void handleBricks() {
            levelCleared = false;
            boolean brickRemoved = false;

            for (int i = bricks.size() - 1; i >= 0; i--) {
                Brick brick = bricks.get(i);
                if (brick.getX() == ballX && brick.getY() == ballY) {
                    if (brick.decrementDurability() <= 0) {
                        bricks.remove(i);
                        brickRemoved = true;
                        if (bricks.isEmpty()) {
                            levelCleared = true;
                        }
                    }
                    ballVY = -ballVY;
                    break;
                }
            }

            if (brickRemoved) {
                levelCleared = bricks.isEmpty();
            }
        }

        private void updateScore() {
            if (levelCleared) {
                score += SCORE_PER_BRICK * bricks.size();
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            paddleX = BOARD_WIDTH / 2;
            ballX = BALL_DEFAULT_X;
            ballY = BALL_DEFAULT_Y;
            ballVX = BALL_DEFAULT_VX;
            ballVY = BALL_DEFAULT_VY;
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

        private static final int BALL_DEFAULT_X = 5;
        private static final int BALL_DEFAULT_Y = 7;
        private static final int BALL_DEFAULT_VX = 0;
        private static final int BALL_DEFAULT_VY = -1;
        private static final int PADDLE_WIDTH = 3;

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

            public int decrementDurability() {
                return --durability;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}