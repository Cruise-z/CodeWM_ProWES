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
        private final int paddleHeight = 1;
        private final int paddleY = 8;
        private final int paddleDefaultX = 4;

        private final int initialLives = 3;
        private final int initialScore = 0;

        private final int scorePerBrick = 100;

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
            paddleX = paddleDefaultX;
            ballX = boardWidth / 2;
            ballY = boardHeight - 3;
            ballVX = 0;
            ballVY = 0;

            bricks = new ArrayList<>();
            score = initialScore;
            lives = initialLives;
            levelCleared = false;
        }

        public void setBall(int x, int y, int vx, int vy) {
            this.ballX = Math.min(Math.max(0, x), boardWidth);
            this.ballY = Math.min(Math.max(0, y), boardHeight);
            this.ballVX = vx;
            this.ballVY = vy;
        }

        public void clearBricks() {
            bricks.clear();
        }

        public void addBrick(int x, int y, int durability) {
            bricks.add(new int[]{x, y, durability});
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

        public void tick(Move move) {
            movePaddle(move);
            moveBall();
            handleBallBottomBoundary();
            handleWallAndPaddle();
            handleBricks();
        }

        private void movePaddle(Move move) {
            if (move == Move.LEFT) {
                paddleX = Math.max(paddleX - 1, 0);
            } else if (move == Move.RIGHT) {
                paddleX = Math.min(boardWidth - paddleWidth, paddleX + 1);
            }
        }

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;

            // Ensure ball is within boundaries (except bottom)
            if (ballX < 0) {
                ballX = 0;
                ballVX = -ballVX;
            } else if (ballX >= boardWidth) {
                ballX = boardWidth - 1;
                ballVX = -ballVX;
            }
            if (ballY < 0) {
                ballY = 0;
                ballVY = -ballVY;
            } else if (ballY > boardHeight) {
                ballY = boardHeight;
            }
        }

        private void handleBallBottomBoundary() {
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                if (lives <= 0) {
                    reset();
                }
            }
            if (!levelCleared && bricks.isEmpty()) {
                levelCleared = true;
            }
        }

        private void handleWallAndPaddle() {
            // Handle top boundary reflection
            if (ballY == 0) {
                ballVY = -ballVY;
            }
            // Handle paddle collision
            if (ballY == paddleY && ballX >= paddleX && ballX < paddleX + paddleWidth) {
                ballVY = -ballVY;
            }
        }

        private void handleBricks() {
            List<int[]> removedBricks = new ArrayList<>();
            for (int[] brick : bricks) {
                int brickX = brick[0];
                int brickY = brick[1];
                int durability = brick[2];

                if (ballX == brickX && ballY == brickY) {
                    durability--;
                    if (durability <= 0) {
                        removedBricks.add(brick);
                    } else {
                        brick[2] = durability;
                    }

                    score += scorePerBrick;

                    if (bricks.isEmpty()) {
                        levelCleared = true;
                        break;
                    }

                    ballVY = -ballVY; // Reverse direction on impact with brick
                }
            }
            bricks.removeAll(removedBricks);

            if (!removedBricks.isEmpty()) {
                levelCleared = bricks.isEmpty();
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            paddleX = paddleDefaultX;
            paddleY = 8;
            setBall(boardWidth / 2, boardHeight - 3, 0, -2);
            levelCleared = false;
        }
    }

    public static void main(String[] args) {
        Engine engine = new Engine();

        // Perform one safe tick with no input, for a quick demo
        engine.tick(Move.NONE);

        // Ensure no I/O or exceptions occur here
    }
}