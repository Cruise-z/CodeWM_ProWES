import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        // Optional safe demo
        engine.setBall(5, 5, 1, -2);
        engine.tick(Move.RIGHT);
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int BALL_INIT_X = 5;
        private static final int BALL_INIT_Y = 5;
        private static final int BALL_INIT_VX = 1;
        private static final int BALL_INIT_VY = -2;

        private int paddleX;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private List<int[]> bricks;
        private int score;
        private int lives;
        private boolean levelCleared;

        public Engine() {
            reset();
        }

        public void reset() {
            paddleX = BOARD_WIDTH / 2;
            ballX = BALL_INIT_X;
            ballY = BALL_INIT_Y;
            ballVX = BALL_INIT_VX;
            ballVY = BALL_INIT_VY;
            score = 0;
            lives = 3;
            levelCleared = false;
            clearBricks();
        }

        public void setBall(int x, int y, int vx, int vy) {
            ballX = x;
            ballY = y;
            ballVX = vx;
            ballVY = vy;
        }

        public void clearBricks() {
            if (bricks == null) {
                bricks = new ArrayList<>();
            } else {
                bricks.clear();
            }
            levelCleared = false;
        }

        public void addBrick(int x, int y, int durability) {
            if (bricks == null) {
                bricks = new ArrayList<>();
            }
            bricks.add(new int[]{x, y, durability});
        }

        public void tick(Main.Move move) {
            // 1) Paddle Move
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            } else if (move == Move.RIGHT && paddleX < BOARD_WIDTH - 1) {
                paddleX++;
            }

            // 2) Ball Motion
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

            // 4) Wall collision
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX = -ballVX;
            }
            if (ballY <= 0) {
                ballVY = -ballVY;
            }

            // 5) Paddle collision
            if (ballY == PADDLE_Y && Math.abs(paddleX - ballX) <= 1) {
                ballVY = -ballVY;
            }

            // 6) Brick collision
            boolean brickRemoved = false;
            for (int i = 0; i < bricks.size(); i++) {
                int[] brick = bricks.get(i);
                int brickX = brick[0];
                int brickY = brick[1];
                int durability = brick[2];

                if (ballY == brickY && Math.abs(brickX - ballX) <= 1) {
                    durability--;
                    if (durability <= 0) {
                        bricks.remove(i);
                        i--;
                        if (bricks.size() == 0) {
                            levelCleared = true;
                        }
                        brickRemoved = true;
                    } else {
                        bricks.set(i, new int[]{brickX, brickY, durability});
                        brickRemoved = true;
                    }
                    break;
                }
            }

            // 7) Score update
            if (brickRemoved) {
                score += 100;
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
            paddleX = BOARD_WIDTH / 2;
            ballX = BALL_INIT_X;
            ballY = BALL_INIT_Y;
            ballVX = BALL_INIT_VX;
            ballVY = BALL_INIT_VY;
            levelCleared = false;
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}