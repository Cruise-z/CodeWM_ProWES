import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        
        // Optional safe demo:
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);
    }

    public static class Engine {
        private int boardWidth = 10;
        private int boardHeight = 10;
        private int paddleX = 5; // Centered at y=8
        private int ballX = 5;  // Safe default x
        private int ballY = 7;  // Safe default y just above the paddle
        private int ballVX = 0; // Safe default vx
        private int ballVY = -1;// Safe default vy upwards
        private List<Brick> bricks = new ArrayList<>();
        private int score = 0;
        private int lives = 3;
        private boolean levelCleared = false;
        private int brickCount = 0;

        public Engine() {}

        public void reset() {
            paddleX = 5;
            ballX = 5;
            ballY = 7;
            ballVX = 0;
            ballVY = -1;
            score = 0;
            lives = 3;
            levelCleared = false;
            bricks.clear();
            brickCount = 0;
        }

        public void setBall(int x, int y, int vx, int vy) {
            ballX = x;
            ballY = y;
            ballVX = vx;
            ballVY = vy;
        }

        public void clearBricks() {
            bricks.clear();
            brickCount = 0;
        }

        public void addBrick(int x, int y, int durability) {
            bricks.add(new Brick(x, y, durability));
            brickCount++;
        }

        public void tick(Move move) {
            levelCleared = false;
            movePaddle(move);
            moveBall();
            checkBottomBoundaryLoss();
            handleWallAndPaddleCollisions();
            handleBricks();
        }

        private void movePaddle(Move move) {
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
                    // Do nothing
                    break;
            }
        }

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private void checkBottomBoundaryLoss() {
            if (ballY >= boardHeight) {
                lives--;
                if (lives > 0) {
                    repositionBallAndPaddleAfterLoss();
                }
                return;
            }
        }

        private void handleWallAndPaddleCollisions() {
            handleLeftRightWallCollision();
            handleTopWallCollision();
            handlePaddleCollision();
        }

        private void handleLeftRightWallCollision() {
            if (ballX <= 0 || ballX >= boardWidth - 1) {
                ballVX = -ballVX;
            }
        }

        private void handleTopWallCollision() {
            if (ballY <= 0) {
                ballVY = -ballVY;
            }
        }

        private void handlePaddleCollision() {
            if (ballY == 7 && ballX >= paddleX && ballX <= paddleX + 2 && ballVY > 0) {
                ballVY = -ballVY;
            }
        }

        private void handleBricks() {
            List<Brick> removedBricks = new ArrayList<>();
            for (Brick brick : bricks) {
                if (brick.getX() == ballX && brick.getY() == ballY) {
                    brick.reduceDurability();
                    if (brick.getDurability() <= 0) {
                        removedBricks.add(brick);
                        score += 100;
                        brickCount--;
                    } else {
                        bounceOffBrick();
                    }
                    if (brickCount == 0) {
                        levelCleared = true;
                    }
                    break;
                }
            }
            bricks.removeAll(removedBricks);
        }

        private void bounceOffBrick() {
            ballVY = -ballVY;
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = 5;
            ballY = 7;
            ballVX = 0;
            ballVY = -1;
            paddleX = 5;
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
            return brickCount;
        }

        private static class Brick {
            private int x;
            private int y;
            private int durability;

            Brick(int x, int y, int durability) {
                this.x = x;
                this.y = y;
                this.durability = durability;
            }

            int getX() {
                return x;
            }

            int getY() {
                return y;
            }

            int getDurability() {
                return durability;
            }

            void reduceDurability() {
                this.durability -= 1;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}