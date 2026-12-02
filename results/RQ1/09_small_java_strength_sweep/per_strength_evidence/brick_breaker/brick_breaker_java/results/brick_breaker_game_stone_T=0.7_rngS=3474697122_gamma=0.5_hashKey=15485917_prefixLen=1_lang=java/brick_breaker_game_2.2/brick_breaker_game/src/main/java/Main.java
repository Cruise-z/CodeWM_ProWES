import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        // Safe, no-IO demo
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);
        // No further actions to demonstrate no IO
    }

    public static class Engine {
        private int boardWidth = 10;
        private int boardHeight = 10;
        private int paddleX = 4;
        private int paddleY = 8;
        private int ballX = 5;
        private int ballY = 4;
        private int ballVX = 0;
        private int ballVY = -1;
        private List<int[]> bricks;
        private int score = 0;
        private int lives = 3;
        private boolean levelCleared = false;

        public Engine() {
            bricks = new ArrayList<>();
        }

        public void reset() {
            paddleX = 4;
            paddleY = 8;
            ballX = 5;
            ballY = 4;
            ballVX = 0;
            ballVY = -1;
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
            // 1) Paddle move
            handlePaddleMove(move);

            // 2) Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3) Bottom loss check
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4) Wall and paddle collisions
            handleWallAndPaddleCollisions();

            // 5) Brick collision/removal
            handleBrickCollision();

            // 6) Score update
            updateScoreAndLevelStatus();
        }

        private void handlePaddleMove(Move move) {
            switch (move) {
                case LEFT:
                    if (paddleX > 0) {
                        paddleX--;
                    }
                    break;
                case RIGHT:
                    if (paddleX < boardWidth - 1) {
                        paddleX++;
                    }
                    break;
                case NONE:
                    // No movement
                    break;
            }
        }

        private void handleWallAndPaddleCollisions() {
            // Handle top wall collision
            if (ballY <= 0) {
                ballVY = -ballVY;
            }

            // Handle left wall collision
            if (ballX <= 0) {
                ballVX = -ballVX;
            }

            // Handle right wall collision
            if (ballX >= boardWidth - 1) {
                ballVX = -ballVX;
            }

            // Handle paddle collision
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY = -ballVY;
            }
        }

        private void handleBrickCollision() {
            int bricksRemoved = 0;
            for (int i = bricks.size() - 1; i >= 0; i--) {
                int[] brick = bricks.get(i);
                int brickX = brick[0];
                int brickY = brick[1];
                int brickDurability = brick[2];

                if (ballX == brickX && ballY == brickY) {
                    brickDurability--;
                    if (brickDurability <= 0) {
                        bricks.remove(i);
                        bricksRemoved++;
                    } else {
                        brick[2] = brickDurability;
                    }
                    ballVY = -ballVY;
                    break;
                }
            }
        }

        private void updateScoreAndLevelStatus() {
            if (bricks.isEmpty() && levelCleared) {
                levelCleared = true;
            } else {
                levelCleared = false;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = 5;
            ballY = 4;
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
            return bricks.isEmpty() && levelCleared;
        }

        public int getBrickCount() {
            return bricks.size();
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}