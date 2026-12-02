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
        }

        public void reset() {
            paddleX = 4;  // Paddle centered at x=4, y=8
            paddleY = 8;
            ballX = 5;    // Safe default ball position
            ballY = 7;
            ballVX = 0;
            ballVY = 1;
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
            bricks = new Brick[boardWidth * boardHeight];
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
            
            if (ballY >= boardHeight) {
                lives--;
                if (lives > 0) {
                    repositionBallAndPaddleAfterLoss();
                }
                return;
            }

            handleWallAndPaddleCollisions();
            handleBricks();

            if (brickCount == 0) {
                levelCleared = true;
            }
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
                    break;
            }
        }

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private void handleWallAndPaddleCollisions() {
            // Left wall collision
            if (ballX < 0) {
                ballX = 0;
                ballVX = -ballVX;
            }
            
            // Right wall collision
            if (ballX >= boardWidth) {
                ballX = boardWidth - 1;
                ballVX = -ballVX;
            }
            
            // Top wall collision
            if (ballY < 0) {
                ballY = 0;
                ballVY = -ballVY;
            }
            
            // Paddle collision
            if (ballY == boardHeight - 1 && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY = -ballVY;
            }
        }

        private void handleBricks() {
            for (int i = 0; i < brickCount; i++) {
                Brick brick = bricks[i];
                if (brick != null && ballX == brick.x && ballY == brick.y) {
                    if (--brick.durability <= 0) {
                        bricks[i] = null;
                        brickCount--;
                        score += 100;
                        return;  // Level completion checked outside this function
                    }
                }
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            paddleX = 4;  // Paddle back to center
            paddleY = 8;
            ballX = 5;    // Safe default ball position
            ballY = 7;
            ballVX = 0;
            ballVY = 1;
        }

        public int getScore() {
            return score;
        }

        public int getLives() {
            return lives;
        }

        public boolean isLevelCleared() {
            return brickCount == 0 && lives > 0;
        }

        public int getBrickCount() {
            return brickCount;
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
        LEFT,
        RIGHT,
        NONE
    }
}