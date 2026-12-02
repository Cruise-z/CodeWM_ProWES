import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Safe, no-IO demo
        Engine engine = new Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 4, 0, -1);
        engine.addBrick(5, 3, 1);
        engine.tick(Move.NONE);
        // No IO, no exception
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int INITIAL_LIVES = 3;
        private static final int INITIAL_SCORE = 0;
        private static final int BRICK_POINTS = 100;
        private static final int PADDLE_Y = 8;
        private static final int INITIAL_BALL_X = 5;
        private static final int INITIAL_BALL_Y = 9;
        private static final int INITIAL_BALL_VX = 0;
        private static final int INITIAL_BALL_VY = -1;

        private int boardWidth;
        private int boardHeight;
        private int paddleX;
        private int paddleY;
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
            this.boardWidth = BOARD_WIDTH;
            this.boardHeight = BOARD_HEIGHT;
            this.paddleX = boardWidth / 2;
            this.paddleY = PADDLE_Y;
            this.ballX = INITIAL_BALL_X;
            this.ballY = INITIAL_BALL_Y;
            this.ballVX = INITIAL_BALL_VX;
            this.ballVY = INITIAL_BALL_VY;
            this.bricks = new ArrayList<>();
            this.score = INITIAL_SCORE;
            this.lives = INITIAL_LIVES;
            this.levelCleared = false;
        }

        public void setBall(int x, int y, int vx, int vy) {
            this.ballX = x;
            this.ballY = y;
            this.ballVX = vx;
            this.ballVY = vy;
        }

        public void clearBricks() {
            this.bricks.clear();
        }

        public void addBrick(int x, int y, int durability) {
            bricks.add(new int[]{x, y, durability});
        }

        public void tick(Move move) {
            levelCleared = false;

            // 1. Paddle move
            switch (move) {
                case LEFT:
                    if (paddleX > 0) paddleX--;
                    break;
                case RIGHT:
                    if (paddleX < boardWidth - 1) paddleX++;
                    break;
                case NONE:
                    // No movement
                    break;
            }

            // 2. Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3. Bottom loss check
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4. Wall and paddle collisions
            handleWallAndPaddle();

            // 5. Brick collisions
            boolean brickRemoved = handleBricks();

            // 6. Score update
            if (brickRemoved && bricks.isEmpty()) {
                levelCleared = true;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = INITIAL_BALL_X;
            ballY = INITIAL_BALL_Y;
            ballVX = INITIAL_BALL_VX;
            ballVY = INITIAL_BALL_VY;
            paddleX = boardWidth / 2;
        }

        private void handleWallAndPaddle() {
            // Left wall
            if (ballX <= 0) {
                ballX = 1;
                ballVX *= -1;
            }
            // Right wall
            if (ballX >= boardWidth - 1) {
                ballX = boardWidth - 2;
                ballVX *= -1;
            }
            // Top wall
            if (ballY <= 0) {
                ballY = 1;
                ballVY *= -1;
            }
            // Paddle collision
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY *= -1;
            }
        }

        private boolean handleBricks() {
            boolean brickRemoved = false;
            for (int i = 0; i < bricks.size(); i++) {
                int[] brick = bricks.get(i);
                int brickX = brick[0];
                int brickY = brick[1];
                int durability = brick[2];

                if (ballY == brickY && ballX >= brickX && ballX <= brickX + 1) {
                    durability--;
                    if (durability <= 0) {
                        bricks.remove(i);
                        i--; // Adjust index after removal
                        brickRemoved = true;
                    } else {
                        bricks.set(i, new int[]{brickX, brickY, durability});
                    }
                    ballVY *= -1;
                    score += BRICK_POINTS;
                }
            }
            return brickRemoved;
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