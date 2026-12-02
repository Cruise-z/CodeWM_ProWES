public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        
        // Safe demo: clear bricks, set ball to safe position, and perform one tick
        engine.clearBricks();
        engine.setBall(5, 4, 0, -1);
        engine.addBrick(5, 3, 1);
        engine.tick(Move.NONE);
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int SCORE_PER_BRICK = 100;

        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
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
            paddleX = (BOARD_WIDTH - 1) / 2; // Center of the paddle
            ballX = (BOARD_WIDTH - 1) / 2;  // Initial position of the ball
            ballY = PADDLE_Y - 1;             // Above paddle
            ballVX = 0;                         // Initial horizontal velocity
            ballVY = -1;                        // Initial vertical velocity
            brickCount = 0;
            bricks = new Brick[1];           // Array to hold bricks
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
            if (brickCount < bricks.length) {
                bricks[brickCount++] = new Brick(x, y, durability);
            }
        }

        public void tick(Move move) {
            movePaddle(move);
            moveBall();
            
            if (handleBallLoss()) {
                return;
            }

            handleWallAndPaddleCollisions();
            handleBricks();

            levelCleared = (brickCount == 0 && handleBricks());
        }

        private void movePaddle(Move move) {
            switch (move) {
                case LEFT:
                    if (paddleX > 0) {
                        paddleX--;
                    }
                    break;
                case RIGHT:
                    if (paddleX < BOARD_WIDTH - 1) {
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

        private boolean handleBallLoss() {
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                if (lives > 0) {
                    repositionBallAndPaddleAfterLoss();
                    return true;
                }
                // Optionally handle game over here
                return true;
            }
            return false;
        }

        private void handleWallAndPaddleCollisions() {
            // Handle horizontal walls
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX = -ballVX;
            }
            
            // Handle vertical wall
            if (ballY <= 0) {
                ballVY = -ballVY;
            }

            // Handle paddle collision
            if (ballY == PADDLE_Y && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY = -ballVY;
            }
        }

        private boolean handleBricks() {
            boolean brickRemoved = false;
            for (int i = 0; i < brickCount; i++) {
                if (ballsHitBrick(i)) {
                    Brick brick = bricks[i];
                    if (--brick.durability <= 0) {
                        // Remove brick by moving it beyond board bounds
                        bricks[i] = bricks[--brickCount];
                        bricks[brickCount] = null;
                        brickRemoved = true;
                        score += SCORE_PER_BRICK;
                    }
                }
            }
            return brickRemoved;
        }

        private boolean ballsHitBrick(int index) {
            Brick brick = bricks[index];
            return ballX == brick.x && ballY == brick.y;
        }

        private void repositionBallAndPaddleAfterLoss() {
            paddleX = (BOARD_WIDTH - 1) / 2;
            ballX = paddleX;
            ballY = PADDLE_Y - 1;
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
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}