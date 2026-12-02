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
            this.ballX = 4; // Default starting position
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
            this.bricks.add(new int[]{x, y, durability});
        }

        public void tick(Move move) {
            // 1. Paddle move
            switch (move) {
                case LEFT:
                    if (this.paddleX > 0) this.paddleX--;
                    break;
                case RIGHT:
                    if (this.paddleX < boardWidth - 1) this.paddleX++;
                    break;
                case NONE:
                    break;
            }

            // 2. Ball motion
            this.ballX += this.ballVX;
            this.ballY += this.ballVY;

            // 3. Bottom loss check
            if (this.ballY >= boardHeight) {
                this.lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4. Wall and paddle collisions
            handleWallAndPaddle();

            // 5. Brick collision/removal
            boolean brickRemoved = handleBricks();

            // 6. Score update
            if (brickRemoved) {
                this.score += 100;
                if (this.bricks.isEmpty()) {
                    this.levelCleared = true;
                }
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            this.ballX = 4;
            this.ballY = 7;
            this.ballVX = 0;
            this.ballVY = 1;
        }

        private void handleWallAndPaddle() {
            // Left wall collision
            if (this.ballX <= 0) {
                this.ballX = 0;
                this.ballVX = -this.ballVX;
            }
            // Right wall collision
            if (this.ballX >= boardWidth - 1) {
                this.ballX = boardWidth - 1;
                this.ballVX = -this.ballVX;
            }
            // Top wall collision
            if (this.ballY <= 0) {
                this.ballY = 0;
                this.ballVY = -this.ballVY;
            }
            // Paddle collision
            if (this.ballY == paddleY && this.ballX >= this.paddleX && this.ballX <= this.paddleX + 1) {
                this.ballVY = -this.ballVY;
                this.ballY = paddleY - 1;
            }
        }

        private boolean handleBricks() {
            boolean brickRemoved = false;
            for (int i = 0; i < bricks.size(); i++) {
                int[] brick = bricks.get(i);
                int brickX = brick[0];
                int brickY = brick[1];
                int brickDurability = brick[2];

                if (this.ballX >= brickX && this.ballX <= brickX + 1 &&
                    this.ballY >= brickY && this.ballY <= brickY + 1) {
                    brickDurability--;

                    if (brickDurability <= 0) {
                        bricks.remove(i);
                        i--; // Adjust index after removal
                        brickRemoved = true;
                    } else {
                        bricks.set(i, new int[]{brickX, brickY, brickDurability});
                    }

                    this.ballVY = -this.ballVY;
                    break;
                }
            }
            return brickRemoved;
        }

        public int getScore() {
            return this.score;
        }

        public int getLives() {
            return this.lives;
        }

        public boolean isLevelCleared() {
            return this.levelCleared;
        }

        public int getBrickCount() {
            return this.bricks.size();
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}