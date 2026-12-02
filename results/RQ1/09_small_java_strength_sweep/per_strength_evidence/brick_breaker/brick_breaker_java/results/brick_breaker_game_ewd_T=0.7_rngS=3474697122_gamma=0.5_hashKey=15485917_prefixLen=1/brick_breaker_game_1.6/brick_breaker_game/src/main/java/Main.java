import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        // Optional safe demo
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);
        // Return normally without IO
    }

    public static class Engine {
        private int boardWidth;
        private int boardHeight;
        private int paddleX;
        private int paddleY;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private List<int[]> bricks; // Each brick is represented as an array of [x, y, durability]
        private int score;
        private int lives;
        private boolean levelCleared;

        public Engine() {
            this.boardWidth = 10;
            this.boardHeight = 10;
            this.bricks = new ArrayList<>();
            this.lives = 3;
            this.score = 0;
            this.levelCleared = false;
        }

        public void reset() {
            this.paddleX = 4; // Center at y=8
            this.paddleY = 8;
            this.ballX = 4; // Safe default
            this.ballY = 7;
            this.ballVX = 0;
            this.ballVY = 1;
            this.bricks.clear();
            this.score = 0;
            this.lives = 3;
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
            if (durability > 0) {
                this.bricks.add(new int[]{x, y, durability});
            }
        }

        public void tick(Move move) {
            // 1) Paddle move
            movePaddle(move);

            // 2) Ball motion
            moveBall();

            // 3) Bottom loss check
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4) Wall and paddle collisions
            handleWallAndPaddle();

            // 5) Brick collision/removal
            handleBricks();

            // 6) Score update
            updateScoreAndLevelCleared();
        }

        private void movePaddle(Move move) {
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            } else if (move == Move.RIGHT && paddleX < boardWidth - 1) {
                paddleX++;
            }
        }

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private void handleWallAndPaddle() {
            // Handle top wall collision
            if (ballY <= 0) {
                ballVY = -ballVY;
                ballY = 0; // Correct position
            }
            // Handle left wall collision
            if (ballX <= 0) {
                ballVX = -ballVX;
                ballX = 0; // Correct position
            }
            // Handle right wall collision
            if (ballX >= boardWidth - 1) {
                ballVX = -ballVX;
                ballX = boardWidth - 1; // Correct position
            }
            // Handle paddle collision
            if (ballY == boardHeight - 1 && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY = -ballVY;
                ballY = boardHeight - 2; // Correct position
            }
        }

        private void handleBricks() {
            levelCleared = false;
            for (int i = 0; i < bricks.size(); i++) {
                int[] brick = bricks.get(i);
                int brickX = brick[0];
                int brickY = brick[1];
                int brickDurability = brick[2];

                if (ballX >= brickX && ballX <= brickX + 1 &&
                    ballY >= brickY && ballY <= brickY + 1) {
                    brickDurability--;
                    if (brickDurability == 0) {
                        bricks.remove(i);
                        i--; // Adjust index after removal
                        levelCleared = bricks.isEmpty();
                    } else {
                        bricks.set(i, new int[]{brickX, brickY, brickDurability});
                    }
                    ballVY = -ballVY; // Reverse ball direction
                    break; // Only handle one brick per tick
                }
            }
        }

        private void updateScoreAndLevelCleared() {
            if (levelCleared) {
                score += 100; // Assuming 1 brick hit for now
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball and paddle to safe defaults
            ballX = 4;
            ballY = 7;
            ballVX = 0;
            ballVY = 1;
            paddleX = 4;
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
        LEFT, RIGHT, NONE
    }
}