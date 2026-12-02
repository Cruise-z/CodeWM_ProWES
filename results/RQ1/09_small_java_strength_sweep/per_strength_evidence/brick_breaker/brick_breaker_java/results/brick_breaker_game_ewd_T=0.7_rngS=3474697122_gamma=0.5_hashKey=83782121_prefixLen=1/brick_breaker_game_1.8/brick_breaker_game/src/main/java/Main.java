import java.util.ArrayList;
import java.util.List;

public class Main {

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int DEFAULT_BALL_X = 5;
        private static final int DEFAULT_BALL_Y = 9;
        private static final int DEFAULT_BALL_VX = 0;
        private static final int DEFAULT_BALL_VY = -1;
        private static final int DEFAULT_LIVES = 3;
        private static final int DEFAULT_SCORE_INCREMENT = 100;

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
            ballX = DEFAULT_BALL_X;
            ballY = DEFAULT_BALL_Y;
            ballVX = DEFAULT_BALL_VX;
            ballVY = DEFAULT_BALL_VY;
            paddleX = BOARD_WIDTH / 2;
            score = 0;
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
            bricks.add(new Brick(x, y, durability));
        }

        public void tick(Move move) {
            movePaddle(move);
            moveBall();
            checkBottomLoss();
            handleCollisions();
            updateScoreAndLevel();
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
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            } else if (move == Move.RIGHT && paddleX < BOARD_WIDTH - 1) {
                paddleX++;
            }
        }

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private void checkBottomLoss() {
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
            }
        }

        private void handleCollisions() {
            handleWallAndPaddleCollisions();
            handleBricks();
        }

        private void handleWallAndPaddleCollisions() {
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX = -ballVX;
            }
            if (ballY <= 0) {
                ballVY = -ballVY;
            }
            if (ballY == PADDLE_Y && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY = -ballVY;
            }
        }

        private void handleBricks() {
            for (int i = bricks.size() - 1; i >= 0; i--) {
                Brick brick = bricks.get(i);
                if (ballY == brick.y && ballX >= brick.x && ballX <= brick.x + 1) {
                    brick.durability--;
                    if (brick.durability <= 0) {
                        bricks.remove(brick);
                        score += DEFAULT_SCORE_INCREMENT;
                    }
                    ballVY = -ballVY;
                }
            }
            levelCleared = bricks.isEmpty();
        }

        private void updateScoreAndLevel() {
            // Score and level cleared updates happen during handleBricks
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = DEFAULT_BALL_X;
            ballY = DEFAULT_BALL_Y;
            ballVX = DEFAULT_BALL_VX;
            ballVY = DEFAULT_BALL_VY;
            paddleX = BOARD_WIDTH / 2;
        }

        private static class Brick {
            int x;
            int y;
            int durability;

            Brick(int x, int y, int durability) {
                this.x = x;
                this.y = y;
                this.durability = durability;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        // Optional safe demo: clearBricks(), setBall(safe), tick(NONE)
        engine.tick(Move.NONE);
    }
}