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
        // No further actions or output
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
        private List<Brick> bricks;
        private int score;
        private int lives;
        private boolean levelCleared;

        public Engine() {
            this.boardWidth = 10;
            this.boardHeight = 10;
            this.bricks = new ArrayList<>();
            this.reset();
        }

        public void reset() {
            this.paddleX = 4;
            this.paddleY = 8;
            this.ballX = 4;
            this.ballY = 3;
            this.ballVX = 0;
            this.ballVY = 0;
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
            this.bricks.add(new Brick(x, y, durability));
        }

        public void tick(Move move) {
            // 1. Paddle move
            switch (move) {
                case LEFT:
                    if (this.paddleX > 0) {
                        this.paddleX--;
                    }
                    break;
                case RIGHT:
                    if (this.paddleX < boardWidth - 1) {
                        this.paddleX++;
                    }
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
                if (this.lives <= 0) {
                    this.reset();
                } else {
                    this.repositionBallAndPaddleAfterLoss();
                }
                return;
            }

            // 4. Wall and paddle collisions
            this.handleWallAndPaddle();

            // 5. Brick collision
            this.handleBricks();

            // 6. Score update
        }

        private void repositionBallAndPaddleAfterLoss() {
            this.ballX = this.paddleX;
            this.ballY = this.paddleY - 1;
            this.ballVX = 0;
            this.ballVY = -1;
        }

        private void handleWallAndPaddle() {
            // Handle top wall collision
            if (this.ballY <= 0) {
                this.ballVY = -this.ballVY;
                this.ballY = 0;
            }

            // Handle left wall collision
            if (this.ballX <= 0) {
                this.ballVX = -this.ballVX;
                this.ballX = 0;
            }

            // Handle right wall collision
            if (this.ballX >= boardWidth - 1) {
                this.ballVX = -this.ballVX;
                this.ballX = boardWidth - 1;
            }

            // Handle paddle collision
            if (this.ballY == paddleY && this.ballX >= paddleX && this.ballX <= paddleX + 1) {
                this.ballVY = -this.ballVY;
                this.ballY = paddleY - 1;
            }
        }

        private void handleBricks() {
            boolean brickRemoved = false;
            for (int i = 0; i < this.bricks.size(); i++) {
                Brick brick = this.bricks.get(i);
                if (this.ballX == brick.getX() && this.ballY == brick.getY()) {
                    brick.decreaseDurability();
                    if (brick.getDurability() <= 0) {
                        this.bricks.remove(i);
                        i--; // Adjust index after removal
                        brickRemoved = true;
                    }
                    this.ballVY = -this.ballVY;
                    this.ballY -= this.ballVY; // Rebound the ball
                    this.score += 100;
                }
            }
            if (brickRemoved && this.bricks.isEmpty()) {
                this.levelCleared = true;
            }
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
        LEFT,
        RIGHT,
        NONE
    }

    public static class Brick {
        private int x;
        private int y;
        private int durability;

        public Brick(int x, int y, int durability) {
            this.x = x;
            this.y = y;
            this.durability = durability;
        }

        public int getX() {
            return this.x;
        }

        public int getY() {
            return this.y;
        }

        public int getDurability() {
            return this.durability;
        }

        public void decreaseDurability() {
            this.durability--;
        }
    }
}