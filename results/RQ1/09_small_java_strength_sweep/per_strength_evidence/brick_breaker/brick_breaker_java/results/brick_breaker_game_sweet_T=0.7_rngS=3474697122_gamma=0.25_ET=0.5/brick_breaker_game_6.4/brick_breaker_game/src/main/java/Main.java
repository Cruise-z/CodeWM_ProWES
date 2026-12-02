import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // No IO or external interaction
        Engine engine = new Engine();
        engine.reset();

        // Example demo (no effect on persistence state)
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);

        // Verify no exceptional condition
        engine.getScore();
        engine.getLives();
        engine.isLevelCleared();
        engine.getBrickCount();
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int INITIAL_LIVES = 3;
        private static final int INITIAL_SCORE = 0;
        private static final int INITIAL_PADDLE_POSITION = 4; // Middle of the board
        private static final int INITIAL_BALL_Y = 9;
        private static final int INITIAL_BALL_VELOCITY_X = 0;
        private static final int INITIAL_BALL_VELOCITY_Y = -1;
        private static final int INITIAL_BRICK_POINT = 100;

        private int boardWidth;
        private int boardHeight;
        private int paddleX;
        private int paddleY;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private List<Integer[]> bricks; // Integer[] {x, y, durability}
        private int score;
        private int lives;
        private boolean levelCleared;

        public Engine() {
            initDefaults();
        }

        private void initDefaults() {
            boardWidth = BOARD_WIDTH;
            boardHeight = BOARD_HEIGHT;
            lives = INITIAL_LIVES;
            score = INITIAL_SCORE;
            ballsY = INITIAL_BALL_Y;
            ballVX = INITIAL_BALL_VELOCITY_X;
            ballVY = INITIAL_BALL_VELOCITY_Y;
            bricks = new ArrayList<>();
            levelCleared = false;
        }

        public void reset() {
            initDefaults();
            paddleX = INITIAL_PADDLE_POSITION;
            paddleY = boardHeight - 2; // Paddle stays at y=8
            ballX = (boardWidth >> 1); // Middle of the board
        }

        public void setBall(int x, int y, int vx, int vy) {
            ballX = x;
            ballY = y;
            ballVX = vx;
            ballVY = vy;
        }

        public void clearBricks() {
            bricks.clear();
            levelCleared = false;
        }

        public void addBrick(int x, int y, int durability) {
            bricks.add(new Integer[]{x, y, durability});
        }

        public void tick(Move move) {
            performPaddleMove(move);
            advanceBall();
            performBallLossCheck();
            performWallCollision();
            performPaddleCollision();
            performBrickCollision();
            updateScoreAndLevel();
        }

        private void performPaddleMove(Move move) {
            switch (move) {
                case LEFT:
                    paddleX = Math.max(0, paddleX - 1);
                    break;
                case RIGHT:
                    paddleX = Math.min(boardWidth - 1, paddleX + 1);
                    break;
                case NONE:
                    // No paddle movement
                    break;
            }
        }

        private void advanceBall() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private void performBallLossCheck() {
            if (ballY >= boardHeight) {
                lives--;
                levelCleared = false;
                repositionBallAndPaddleAfterLoss();
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = (boardWidth >> 1);
            ballY = INITIAL_BALL_Y;
            ballVX = INITIAL_BALL_VELOCITY_X;
            ballVY = INITIAL_BALL_VELOCITY_Y;
            paddleX = INITIAL_PADDLE_POSITION;
        }

        private void performWallCollision() {
            ballX = Math.min(boardWidth - 1, Math.max(0, ballX));
            ballY = Math.min(boardHeight - 1, Math.max(0, ballY));

            if (ballX == 0 || ballX == boardWidth - 1) {
                ballVX *= -1;
            }
            if (ballY == 0) {
                ballVY *= -1;
            }
        }

        private void performPaddleCollision() {
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY *= -1;
            }
        }

        private void performBrickCollision() {
            for (int i = 0; i < bricks.size(); i++) {
                Integer[] brick = bricks.get(i);
                int x = brick[0];
                int y = brick[1];
                int durability = brick[2];

                if (ballX == x && ballY == y) {
                    // Hit the brick
                    if (durability >= 1) {
                        durability = Math.max(0, durability - 1);
                        bricks.remove(i);
                        bricks.add(new Integer[]{x, y, durability});

                        if (durability == 0) {
                            levelCleared = (bricks.isEmpty());
                            score += INITIAL_BRICK_POINT;
                            break;
                        }
                    }
                }
            }
        }

        private void updateScoreAndLevel() {
            for (Integer[] brick : bricks) {
                if (brick[2] < 1) {
                    levelCleared = (bricks.remove(brick) == brick) && bricks.isEmpty();
                    score += INITIAL_BRICK_POINT;
                    break;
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
    }

    public enum Move {
        LEFT,
        RIGHT,
        NONE
    }
}