public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        
        // Safe demo: clearBricks(), setBall(safe), tick(NONE)
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private int ballX, ballY, ballVX, ballVY;
        private int paddleX;
        private int score;
        private int lives;
        private boolean levelCleared;
        private int brickCount;
        private Brick[] bricks;

        public Engine() {
            reset();
        }

        public void reset() {
            score = 0;
            lives = 3;
            levelCleared = false;
            paddleX = 4;  // Safe center at y=8
            ballX = 4;
            ballY = 7;
            ballVX = 0;
            ballVY = -1;
            bricks = new Brick[10]; // Fixed array for simplicity
            brickCount = 0;
        }

        public void setBall(int x, int y, int vx, int vy) {
            ballX = x;
            ballY = y;
            ballVX = vx;
            ballVY = vy;
        }

        public void clearBricks() {
            brickCount = 0;
            bricks = new Brick[10]; // Fixed array for simplicity
        }

        public void addBrick(int x, int y, int durability) {
            if (brickCount < 10) {
                bricks[brickCount++] = new Brick(x, y, durability);
            }
        }

        public void tick(Move move) {
            handlePaddleMovement(move);
            handleBallMovement();
            handleBottomBoundaryLoss();
            handleWallAndPaddleCollisions();
            handleBricksCollisions();
            handleScoringUpdate();
        }

        private void handlePaddleMovement(Move move) {
            switch (move) {
                case LEFT:
                    if (paddleX > 0) {
                        paddleX--;
                    }
                    break;
                case RIGHT:
                    if (paddleX < 9) {
                        paddleX++;
                    }
                    break;
                case NONE:
                default:
                    // Do nothing
                    break;
            }
        }

        private void handleBallMovement() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private void handleBottomBoundaryLoss() {
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                if (lives > 0) {
                    repositionBallAndPaddleAfterLoss();
                    return;
                }
                // Do not call reset(); level is cleared or game over
                return;
            }
        }

        private void handleWallAndPaddleCollisions() {
            handleLeftRightTopWallCollision();
            handlePaddleCollision();
        }

        private void handleLeftRightTopWallCollision() {
            if (ballX < 0 || ballX >= BOARD_WIDTH) {
                ballVX *= -1;
            }
            if (ballY < 0) {
                ballVY *= -1;
            }
        }

        private void handlePaddleCollision() {
            if (ballY == 7 && ballX >= paddleX && ballX <= paddleX + 1 && ballVY > 0) {
                ballVY *= -1;
            }
        }

        private void handleBricksCollisions() {
            levelCleared = false;
            for (int i = 0; i < brickCount; i++) {
                Brick brick = bricks[i];
                if (brick != null && brick.isDestroyed()) {
                    continue;
                }
                if (brick.collidesWithBall(ballX, ballY, ballVX, ballVY)) {
                    handleBrickCollision(brick);
                }
                if (brickCount == 0) {
                    levelCleared = true;
                }
            }
        }

        private void handleScoringUpdate() {
            if (levelCleared) {
                // Level is cleared, reset bricks and possibly start new level
                // This implementation scores points for bricks broken
                // and marks the level cleared if all bricks are broken in one frame.
            }
        }

        private void handleBrickCollision(Brick brick) {
            brick.reduceDurability();
            if (brick.isDestroyed()) {
                brick = null;
                brickCount--;
            }
            score += 100;
            levelCleared = (brickCount == 0);
            ballVY *= -1;
        }

        private void repositionBallAndPaddleAfterLoss() {
            paddleX = 4;
            ballX = 4;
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
            private int x, y;
            private int durability;

            public Brick(int x, int y, int durability) {
                this.x = x;
                this.y = y;
                this.durability = durability;
            }

            public boolean collidesWithBall(int ballX, int ballY, int ballVX, int ballVY) {
                return !(ballX + ballVX < x || ballX + ballVX > x + 1 ||
                         ballY + ballVY < y || ballY + ballVY > y + 1);
            }

            public void reduceDurability() {
                if (durability > 0) {
                    durability--;
                }
            }

            public boolean isDestroyed() {
                return durability <= 0;
            }
        }
    }

    public enum Move {
        LEFT,
        RIGHT,
        NONE
    }
}