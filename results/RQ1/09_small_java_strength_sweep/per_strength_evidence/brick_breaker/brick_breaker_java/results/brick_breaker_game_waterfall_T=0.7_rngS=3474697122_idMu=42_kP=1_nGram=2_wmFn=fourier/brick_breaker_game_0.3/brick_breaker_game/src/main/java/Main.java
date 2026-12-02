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

        // Getters for demonstration purposes
        engine.getScore();
        engine.getLives();
        engine.isLevelCleared();
        engine.getBrickCount();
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
            this.paddleX = 5;
            this.paddleY = 8;
            this.ballX = 5;
            this.ballY = 4;
            this.ballVX = 0;
            this.ballVY = 1;
            this.bricks = new ArrayList<>();
            this.score = 0;
            this.lives = 3;
            this.levelCleared = false;
        }

        public void reset() {
            this.paddleX = 5;
            this.paddleY = 8;
            this.ballX = 5;
            this.ballY = 4;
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
            this.bricks.add(new Brick(x, y, durability));
        }

        public void tick(Move move) {
            // 1) Paddle move
            switch (move) {
                case LEFT:
                    if (this.paddleX > 0) this.paddleX--;
                    break;
                case RIGHT:
                    if (this.paddleX < this.boardWidth - 1) this.paddleX++;
                    break;
                case NONE:
                    break;
            }

            // 2) Ball motion
            this.ballX += this.ballVX;
            this.ballY += this.ballVY;

            // 3) Bottom loss check
            if (this.ballY >= this.boardHeight) {
                this.lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4) Wall and paddle collisions
            handleWallAndPaddle();

            // 5) Brick collisions
            handleBricks();

            // 6) Score update
            if (this.levelCleared) {
                this.score += 100;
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

        private void repositionBallAndPaddleAfterLoss() {
            this.ballX = 5;
            this.ballY = 4;
            this.ballVX = 0;
            this.ballVY = 1;
            this.levelCleared = false;
        }

        private void handleWallAndPaddle() {
            // Left wall
            if (this.ballX <= 0) {
                this.ballX = 0;
                this.ballVX = -this.ballVX;
            }
            // Right wall
            if (this.ballX >= this.boardWidth - 1) {
                this.ballX = this.boardWidth - 1;
                this.ballVX = -this.ballVX;
            }
            // Top wall
            if (this.ballY <= 0) {
                this.ballY = 0;
                this.ballVY = -this.ballVY;
            }
            // Paddle
            if (this.ballY == this.paddleY && this.ballX >= this.paddleX && this.ballX <= this.paddleX + 1) {
                this.ballVY = -this.ballVY;
            }
        }

        private void handleBricks() {
            boolean brickRemoved = false;
            for (int i = 0; i < this.bricks.size(); i++) {
                Brick brick = this.bricks.get(i);
                if (this.ballX == brick.x && this.ballY == brick.y) {
                    brick.durability--;
                    if (brick.durability <= 0) {
                        this.bricks.remove(i);
                        i--;
                        brickRemoved = true;
                    }
                }
            }
            this.levelCleared = brickRemoved && this.bricks.isEmpty();
        }

        public static class Brick {
            public int x;
            public int y;
            public int durability;

            public Brick(int x, int y, int durability) {
                this.x = x;
                this.y = y;
                this.durability = durability;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}