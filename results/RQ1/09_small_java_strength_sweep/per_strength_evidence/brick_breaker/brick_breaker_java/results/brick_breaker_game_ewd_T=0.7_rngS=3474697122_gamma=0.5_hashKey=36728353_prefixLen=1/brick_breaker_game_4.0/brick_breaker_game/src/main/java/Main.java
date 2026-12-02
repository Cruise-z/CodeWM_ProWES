import java.util.ArrayList;
import java.util.List;

public class Main {

    public static enum Move {
        LEFT, RIGHT, NONE
    }

    public static class Engine {

        private final int boardWidth = 10;
        private final int boardHeight = 10;
        private final int paddleWidth = 3;
        private final int paddleDefaultX = 4;

        private int paddleX;
        private final int paddleY = 8;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;

        private final List<int[]> bricks;
        private int score;
        private int lives;
        private boolean levelCleared;

        public Engine() {
            bricks = new ArrayList<>();
            reset();
        }

        public void reset() {
            paddleX = paddleDefaultX;
            ballX = 5;
            ballY = 7;
            ballVX = 0;
            ballVY = 0;

            bricks.clear();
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
            // 1. Paddle move
            movePaddle(move);

            // 2. Ball motion
            moveBall();

            // 3. Bottom loss check
            if (ballY >= 10) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4. Wall/Paddle/Ball collision
            handleWallAndPaddle();

            // 5. Brick collision/removal
            List<int[]> brickToRemove = new ArrayList<>();
            for (int[] brick : bricks) {
                int bx = brick[0];
                int by = brick[1];

                if (ballX == bx && ballY == by) {
                    if (--brick[2] <= 0) {
                        brickToRemove.add(brick);
                    }
                    score += 100;
                    break; // Assuming ball can break at most 1 brick per tick
                }
            }
            bricks.removeAll(brickToRemove);

            // 6. Level completion check
            if (!brickToRemove.isEmpty() && bricks.isEmpty()) {
                levelCleared = true;
            } else {
                levelCleared = false;
            }
        }

        private void movePaddle(Move move) {
            if (move == Move.LEFT) {
                if (paddleX > 0) {
                    paddleX--;
                }
            } else if (move == Move.RIGHT) {
                if (paddleX + paddleWidth - 1 < boardWidth - 1) {
                    paddleX++;
                }
            }
        }

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;

            // Handle boundary conditions
            if (ballX < 0 || ballX >= boardWidth) {
                ballVX = -ballVX;
            } else if (ballY < 0) {
                ballVY = -ballVY;
            } else if (ballY >= paddleY && ballX >= paddleX && ballX < paddleX + paddleWidth) {
                ballVY = -ballVY; // Paddle reflection logic
                if (ballVX == 0) {  // Random horizontal velocity on collision
                    ballVX = Math.random() < 0.5 ? 1 : -1;
                }
            } else if (ballX < paddleX) {  // Ball passes left edge of paddle
                ballVX = 1;
            } else if (ballX >= paddleX + paddleWidth) {  // Ball passes right edge of paddle
                ballVX = -1;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball to start position above paddle after loss
            setBall(4, 7, -2 + (int) Math.round(4 * Math.random()), -2 + (int) Math.round(4 * Math.random()));
        }

        private void handleWallAndPaddle() {
            if (ballX < 0) {
                ballVX = -ballVX;
            } else if (ballX >= boardWidth) {
                ballVX = -ballVX;
            } else if (ballY < 0) {
                ballVY = -ballVY;
            } else if (ballY >= paddleY && ballX >= paddleX && ballX < paddleX + paddleWidth) {
                ballVY = -ballVY; // Paddle reflection logic
                if (ballVX == 0) {  // Random horizontal velocity on collision
                    ballVX = Math.random() < 0.5 ? 1 : -1;
                }
            } else if (ballX < paddleX) {  // Ball passes left edge of paddle
                ballVX = 1;
            } else if (ballX >= paddleX + paddleWidth) {  // Ball passes right edge of paddle
                ballVX = -1;
            }
        }

        public int getScore() {
            return score;
        }

        public int getLives() {
            return lives;
        }

        public int getBrickCount() {
            return bricks.size();
        }

        public boolean isLevelCleared() {
            return levelCleared;
        }
    }

    public static void main(String[] args) {
        // Run a safe no-IO demo
        Engine engine = new Engine();
        engine.reset();

        // Example of deterministic brick hit
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);
    }
}