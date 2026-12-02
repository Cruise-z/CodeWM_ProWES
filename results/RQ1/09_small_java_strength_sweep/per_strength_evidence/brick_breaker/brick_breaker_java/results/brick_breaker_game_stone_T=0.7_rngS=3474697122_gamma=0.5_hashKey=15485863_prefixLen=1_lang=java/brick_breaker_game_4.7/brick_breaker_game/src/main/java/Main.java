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
        engine.tick(Main.Move.NONE);
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int SCORE_PER_BRICK = 100;

        private int boardWidth;
        private int boardHeight;
        private int paddleX;
        private int paddleY;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private List<Brick> bricks;
        private int score;
        private int lives;
        private boolean levelCleared;

        public Engine() {
            this.boardWidth = BOARD_WIDTH;
            this.boardHeight = BOARD_HEIGHT;
            this.paddleX = 0;
            this.paddleY = 0;
            this.ballX = 0;
            this.ballY = 0;
            this.ballVX = 0;
            this.ballVY = 0;
            this.bricks = new ArrayList<>();
            this.score = 0;
            this.lives = 0;
            this.levelCleared = false;
        }

        public void reset() {
            this.paddleX = (BOARD_WIDTH - 1) / 2;
            this.paddleY = BOARD_HEIGHT - 2;
            this.ballX = (BOARD_WIDTH - 1) / 2;
            this.ballY = this.paddleY - 1;
            this.ballVX = 0;
            this.ballVY = -1;
            this.clearBricks();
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
            this.levelCleared = false;
        }

        public void addBrick(int x, int y, int durability) {
            this.bricks.add(new Brick(x, y, durability));
        }

        public void tick(Move move) {
            // 1. Move paddle
            switch (move) {
                case LEFT:
                    this.paddleX = Math.max(0, this.paddleX - 1);
                    break;
                case RIGHT:
                    this.paddleX = Math.min(BOARD_WIDTH - 1, this.paddleX + 1);
                    break;
                case NONE:
                default:
                    // Do nothing
                    break;
            }

            // 2. Move ball
            this.ballX += this.ballVX;
            this.ballY += this.ballVY;

            // 3. Check bottom-boundary collision
            if (this.ballY >= BOARD_HEIGHT) {
                this.lives--;
                if (this.lives <= 0) {
                    this.reset();
                    return;
                } else {
                    repositionBallAndPaddleAfterLoss();
                    return;
                }
            }

            // 4. Handle wall and paddle collisions
            handleWallAndPaddle();

            // 5. Handle bricks
            handleBricks();

            // 6. Update scores
        }

        private void handleWallAndPaddle() {
            // Left wall collision
            if (this.ballX < 0) {
                this.ballX = 0;
                this.ballVX = -this.ballVX;
            }

            // Right wall collision
            if (this.ballX >= BOARD_WIDTH) {
                this.ballX = BOARD_WIDTH - 1;
                this.ballVX = -this.ballVX;
            }

            // Top wall collision
            if (this.ballY < 0) {
                this.ballY = 0;
                this.ballVY = -this.ballVY;
            }

            // Paddle collision
            if (this.ballY == this.paddleY && this.ballX >= this.paddleX && this.ballX < this.paddleX + 3) {
                this.ballY = this.paddleY - 1;
                this.ballVY = -this.ballVY;
            }
        }

        private void handleBricks() {
            boolean brickRemoved = false;
            for (int i = 0; i < this.bricks.size(); i++) {
                Brick brick = this.bricks.get(i);
                if (this.ballX == brick.x && this.ballY == brick.y) {
                    if (brick.durability > 0) {
                        brick.durability -= 1;
                        if (brick.durability == 0) {
                            this.bricks.remove(brick);
                        }
                    }
                    this.ballVY = -this.ballVY;
                    this.score += SCORE_PER_BRICK;
                    if (this.bricks.isEmpty()) {
                        this.levelCleared = true;
                        break;
                    }
                    brickRemoved = true;
                }
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            this.ballX = this.paddleX + 1;
            this.ballY = this.paddleY - 1;
            this.ballVX = 0;
            this.ballVY = -1;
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

        public static class Brick {
            int x;
            int y;
            int durability;

            Brick(int x, int y, int durability) {
                this.x = x;
                this.y = y;
                this.durability = durability;
            }
        }
    }

    public enum Move {
        LEFT,
        RIGHT,
        NONE
    }
}