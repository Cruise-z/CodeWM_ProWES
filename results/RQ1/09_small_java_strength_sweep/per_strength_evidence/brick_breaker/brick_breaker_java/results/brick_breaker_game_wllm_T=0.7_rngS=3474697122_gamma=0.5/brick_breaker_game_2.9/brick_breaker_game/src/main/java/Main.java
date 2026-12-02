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

        private int boardWidth;
        private int boardHeight;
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
            boardWidth = BOARD_WIDTH;
            boardHeight = BOARD_HEIGHT;
            paddleX = boardWidth / 2; // Center the paddle
            ballX = DEFAULT_BALL_X;
            ballY = DEFAULT_BALL_Y;
            ballVX = DEFAULT_BALL_VX;
            ballVY = DEFAULT_BALL_VY;
            bricks = new ArrayList<>();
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
            bricks.add(new int[]{x, y, durability});
        }

        public void tick(Move move) {
            levelCleared = false;

            // 1) Paddle move
            if (move == Move.LEFT) {
                if (paddleX > 0) {
                    paddleX--;
                }
            } else if (move == Move.RIGHT) {
                if (paddleX < boardWidth - 1) {
                    paddleX++;
                }
            }

            // 2) Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3) Bottom loss check (ballY >= 10) decrements lives and returns without calling public reset(),
            // only private repositioning
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4) Wall (left/right/top) and paddle collisions
            handleWallAndPaddle();

            // 5) Brick collision/removal
            levelCleared = handleBricks();

            // 6) Score update (+100 per removed brick in this tick)
            if (levelCleared) {
                score += 100 * getBrickCount();
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = DEFAULT_BALL_X;
            ballY = DEFAULT_BALL_Y;
            ballVX = DEFAULT_BALL_VX;
            ballVY = DEFAULT_BALL_VY;
            paddleX = boardWidth / 2; // Center the paddle
        }

        private void handleWallAndPaddle() {
            // Left wall collision
            if (ballX < 0) {
                ballX = 0;
                ballVX *= -1;
            }
            // Right wall collision
            if (ballX >= boardWidth) {
                ballX = boardWidth - 1;
                ballVX *= -1;
            }
            // Top wall collision
            if (ballY < 0) {
                ballY = 0;
                ballVY *= -1;
            }
            // Paddle collision
            if (ballY == PADDLE_Y && ballX >= paddleX - 1 && ballX <= paddleX + 1) {
                ballY = PADDLE_Y - 1;
                ballVY *= -1;
            }
        }

        private boolean handleBricks() {
            boolean brickRemoved = false;
            for (int i = bricks.size() - 1; i >= 0; i--) {
                int[] brick = bricks.get(i);
                if (ballX == brick[0] && ballY == brick[1]) {
                    if (brick[2] > 0) {
                        brick[2]--;
                        if (brick[2] == 0) {
                            bricks.remove(i);
                            brickRemoved = true;
                        }
                    }
                }
            }
            return getBrickCount() == 0 && brickRemoved;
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

    public static void main(String[] args) {
        // Safe, no-IO demo that returns normally without exceptions
        Engine engine = new Engine();
        engine.reset();
        engine.setBall(5, 4, 0, -1); // Place ball above a brick
        engine.addBrick(5, 3, 1); // Add a single brick
        engine.tick(Move.NONE); // Execute one tick
        // At this point, level should be cleared, score should be 100, lives 3, bricks 0
    }
}