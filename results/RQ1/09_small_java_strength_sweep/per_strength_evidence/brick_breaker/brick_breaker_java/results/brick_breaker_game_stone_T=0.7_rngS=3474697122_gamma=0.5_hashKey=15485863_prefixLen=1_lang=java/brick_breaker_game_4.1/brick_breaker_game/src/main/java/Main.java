public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        
        // Safe demo: clearBricks(), setBall(safe), tick(NONE)
        engine.clearBricks();
        engine.setBall(5, 0, 0, 1);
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
        private int score;
        private int lives;
        private boolean levelCleared;
        private int brickCount;
        private Brick[] bricks;

        public Engine() {
            boardWidth = 10;
            boardHeight = 10;
            bricks = new Brick[boardWidth * boardHeight];
            brickCount = 0;
            reset();
        }

        public void reset() {
            paddleX = 5;
            paddleY = 8;
            setBall(5, 0, 0, 1);
            score = 0;
            lives = 3;
            levelCleared = false;
            clearBricks();
        }

        public void setBall(int x, int y, int vx, int vy) {
            ballX = x;
            ballY = y;
            ballVX = vx;
            ballVY = vy;
        }

        public void clearBricks() {
            brickCount = 0;
        }

        public void addBrick(int x, int y, int durability) {
            if (brickCount < boardWidth * boardHeight) {
                bricks[brickCount++] = new Brick(x, y, durability);
            }
        }

        public void tick(Move move) {
            movePaddle(move);
            moveBall();
            checkForBottomBoundaryLoss();
            handleWallAndPaddleCollisions();
            handleBricksCollisions();
            updateScore();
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
                default:
                    // Do nothing
                    break;
            }
        }

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private void checkForBottomBoundaryLoss() {
            if (ballY >= boardHeight) {
                lives--;
                if (lives > 0) {
                    repositionBallAndPaddleAfterLoss();
                }
                levelCleared = false;
            }
        }

        private void handleWallAndPaddleCollisions() {
            handleHorizontalWalls();
            handleVerticalWalls();
            handlePaddleCollisions();
        }

        private void handleHorizontalWalls() {
            if (ballY <= 0) {
                ballVY = -ballVY;
            }
        }

        private void handleVerticalWalls() {
            if (ballX <= 0 || ballX >= boardWidth - 1) {
                ballVX = -ballVX;
            }
        }

        private void handlePaddleCollisions() {
            if (ballY == boardHeight - 2 && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY = -ballVY;
            }
        }

        private void handleBricksCollisions() {
            boolean didRemoveBrick = false;
            for (int i = 0; i < brickCount; i++) {
                Brick brick = bricks[i];
                if (brick != null && ballX == brick.x && ballY == brick.y) {
                    if (brick.durability > 0) {
                        brick.durability--;
                    }
                    if (brick.durability <= 0) {
                        bricks[i] = null;
                        brickCount--;
                        didRemoveBrick = true;
                    }
                }
            }
            levelCleared = didRemoveBrick && brickCount == 0;
        }

        private void updateScore() {
            if (levelCleared) {
                score += 100;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            paddleX = 5;
            paddleY = 8;
            setBall(5, 0, 0, 1);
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
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}