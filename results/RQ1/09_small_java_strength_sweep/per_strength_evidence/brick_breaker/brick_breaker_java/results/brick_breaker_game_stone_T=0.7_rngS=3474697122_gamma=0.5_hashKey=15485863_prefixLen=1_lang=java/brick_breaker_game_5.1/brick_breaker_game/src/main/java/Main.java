public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        
        // Safe demo: clearBricks(), setBall(x,y,vx,vy), tick(move)
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;

        private int boardWidth;
        private int boardHeight;
        private int paddleX;
        private int paddleY;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private int score;
        private int lives;
        private boolean levelCleared;
        private int brickCount;
        private Brick[] bricks;

        public Engine() {
            reset();
        }

        public void reset() {
            boardWidth = BOARD_WIDTH;
            boardHeight = BOARD_HEIGHT;
            paddleX = 4;
            paddleY = 8;
            ballX = 5;
            ballY = 7;
            ballVX = 0;
            ballVY = -1;
            score = 0;
            lives = 3;
            levelCleared = false;
            brickCount = 0;
            bricks = new Brick[1];
        }

        public void setBall(int x, int y, int vx, int vy) {
            ballX = x;
            ballY = y;
            ballVX = vx;
            ballVY = vy;
        }

        public void clearBricks() {
            brickCount = 0;
            bricks = new Brick[1];
            levelCleared = false;
        }

        public void addBrick(int x, int y, int durability) {
            if (brickCount < 1) {
                bricks[brickCount++] = new Brick(x, y, durability);
            }
        }

        public void tick(Move move) {
            handlePaddleMovement(move);
            moveBall();
            checkForLoss();
            handleWallAndPaddleCollisions();
            handleBricksCollisions();
            scoreUpdateAndLevelCompletion();
        }

        private void handlePaddleMovement(Move move) {
            switch (move) {
                case LEFT:
                    paddleX = Math.max(0, paddleX - 1);
                    break;
                case RIGHT:
                    paddleX = Math.min(BOARD_WIDTH - 1, paddleX + 1);
                    break;
                case NONE:
                default:
                    // Do nothing
            }
        }

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private void checkForLoss() {
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                if (lives > 0) {
                    repositionBallAndPaddleAfterLoss();
                }
                levelCleared = false;
                return;
            }
        }

        private void handleWallAndPaddleCollisions() {
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX = -ballVX;
            }
            
            if (ballY <= 0) {
                ballVY = -ballVY;
            }
            
            if (ballY == 7 && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY = -ballVY;
            }
        }

        private void handleBricksCollisions() {
            for (int i = 0; i < brickCount; i++) {
                Brick brick = bricks[i];
                if (brick != null && brick.isDestroyed()) {
                    continue;
                }
                if (brick.intersects(ballX, ballY, ballX + ballVX, ballY + ballVY)) {
                    brick.durability -= 1;
                    if (brick.durability <= 0) {
                        bricks[i] = null;
                        brickCount -= 1;
                        levelCleared = (brickCount == 0);
                        return;
                    }
                }
            }
        }

        private void scoreUpdateAndLevelCompletion() {
            for (Brick brick : bricks) {
                if (brick != null && brick.isDestroyed()) {
                    continue;
                }
                if (brick.intersects(ballX, ballY, ballX + ballVX, ballY + ballVY)) {
                    score += 100;
                    break;
                }
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            paddleX = 4;
            paddleY = 8;
            ballX = 5;
            ballY = 7;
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
            return brickCount;
        }

        private static class Brick {
            int x;
            int y;
            int durability;

            Brick(int x, int y, int durability) {
                this.x = x;
                this.y = y;
                this.durability = durability;
            }

            boolean intersects(int minX, int minY, int maxX, int maxY) {
                return !(minX >= x + 1 || maxX <= x || minY >= y + 1 || maxY <= y);
            }

            boolean isDestroyed() {
                return durability <= 0;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}