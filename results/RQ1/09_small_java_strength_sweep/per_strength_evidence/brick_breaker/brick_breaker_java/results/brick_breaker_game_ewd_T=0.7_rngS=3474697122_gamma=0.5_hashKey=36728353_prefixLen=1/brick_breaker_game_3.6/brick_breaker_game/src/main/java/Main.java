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
        private int paddleY = 8;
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
            score = 0;
            lives = 3;
            levelCleared = false;
            paddleX = paddleDefaultX;
            ballX = paddleX;
            ballY = paddleY - 1;
            ballVX = 0;
            ballVY = 0;
            bricks.clear();
        }

        public void setBall(int x, int y, int vx, int vy) {
            if (isValidPosition(x, y)) {
                ballX = x;
                ballY = y;
            } else {
                throw new IllegalArgumentException("Invalid ball position");
            }
            ballVX = vx;
            ballVY = vy;
        }

        public void clearBricks() {
            bricks.clear();
        }

        public void addBrick(int x, int y, int durability) {
            if (isValidPosition(x, y) && durability > 0) {
                bricks.add(new int[]{x, y, durability});
            } else {
                throw new IllegalArgumentException("Invalid brick position or durability");
            }
        }

        public void tick(Move move) {
            movePaddle(move);
            moveBall();
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }
            handleWallAndPaddle();
            handleBricks();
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
            if (move == Move.LEFT) {
                if (paddleX > 0) {
                    paddleX--;
                }
            } else if (move == Move.RIGHT) {
                if (paddleX < boardWidth - paddleWidth) {
                    paddleX++;
                }
            }
            // No move needed for NONE
        }

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;

            // Prevent ball from moving outside the board horizontally
            if (ballX < 0) {
                ballX = 0;
                ballVX = -ballVX;
            } else if (ballX >= boardWidth) {
                ballX = boardWidth - 1;
                ballVX = -ballVX;
            }

            // Prevent ball from moving outside the board vertically (top)
            if (ballY < 0) {
                ballY = 0;
                ballVY = -ballVY;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            if (lives > 0) {
                ballX = paddleX;
                ballY = paddleY - 1;
                ballVX = 0;
                ballVY = 0;
            } else {
                reset();
            }
        }

        private void handleWallAndPaddle() {
            // Handle paddle collision
            if (ballY == paddleY && ballX >= paddleX && ballX < paddleX + paddleWidth) {
                ballVY = -ballVY;
            } else if (ballY == paddleY) {
                ballVX = -(ballX - paddleX) * ballVX / Math.abs(ballVX); // Reverse direction based on impact position
                ballVY = -ballVY;
            }

            // Handle wall collision
            if (ballX < 0 || ballX >= boardWidth) {
                ballVX = -ballVX;
            }
            if (ballY < 0) {
                ballVY = -ballVY;
            }
        }

        private void handleBricks() {
            List<int[]> bricksToRemove = new ArrayList<>();
            for (int[] brick : bricks) {
                int bx = brick[0];
                int by = brick[1];
                int durability = brick[2];

                if (ballX == bx && ballY == by && durability > 0) {
                    durability--;
                    if (durability == 0) {
                        bricksToRemove.add(brick);
                    } else {
                        brick[2] = durability;
                    }

                    score += 100;

                    if (bricks.isEmpty()) {
                        levelCleared = true;
                    }

                    // Reverse direction
                    ballVY = -ballVY;

                    break; // Assume ball can only destroy one brick per tick
                }
            }
            bricks.removeAll(bricksToRemove);
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < boardWidth && y >= 0 && y < boardHeight;
        }
    }

    public static void main(String[] args) {
        // No IO, safe no-IO demo
    }
}