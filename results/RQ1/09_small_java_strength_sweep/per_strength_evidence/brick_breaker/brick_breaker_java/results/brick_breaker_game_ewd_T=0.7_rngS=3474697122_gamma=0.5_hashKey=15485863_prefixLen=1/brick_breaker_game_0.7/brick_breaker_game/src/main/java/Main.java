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
            this.ballVY = -1;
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
            this.ballVY = -1;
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
            handlePaddleMove(move);
            handleBallMotion();
            handleBottomLossCheck();
            handleWallAndPaddle();
            handleBricks();
            updateScore();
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

        private void handleBallMotion() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private void handleBottomLossCheck() {
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
            }
        }

        private void handleWallAndPaddle() {
            handleLeftRightTopWalls();
            handlePaddleCollision();
        }

        private void handleLeftRightTopWalls() {
            if (ballX < 0 || ballX >= boardWidth) {
                ballVX = -ballVX;
            }
            if (ballY < 0) {
                ballVY = -ballVY;
            }
        }

        private void handlePaddleCollision() {
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY = -ballVY;
            }
        }

        private void handleBricks() {
            boolean brickRemoved = false;
            for (int i = 0; i < bricks.size(); i++) {
                Brick brick = bricks.get(i);
                if (ballX == brick.x && ballY == brick.y) {
                    brick.durability--;
                    if (brick.durability <= 0) {
                        bricks.remove(i);
                        brickRemoved = true;
                        break;
                    }
                }
            }
            levelCleared = brickRemoved && bricks.isEmpty();
        }

        private void updateScore() {
            if (levelCleared) {
                score += 100 * (bricks.size() + 1);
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
            return levelCleared;
        }

        public int getBrickCount() {
            return bricks.size();
        }

        public static class Brick {
            int x;
            int y;
            int durability;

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