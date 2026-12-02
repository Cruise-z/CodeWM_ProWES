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
        private static final int SCORE_POINTS_PER_BRICK = 100;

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
        private java.util.List<int[]> bricks; 

        public Engine() {
            this.boardWidth = BOARD_WIDTH;
            this.boardHeight = BOARD_HEIGHT;
            reset();
        }

        public void reset() {
            this.paddleX = boardWidth / 2;  // Place paddle in the center
            this.paddleY = boardHeight - 2;  // Paddle always stays at y=8
            this.ballX = this.paddleX;
            this.ballY = this.paddleY - 1;
            this.ballVX = 0;
            this.ballVY = -1;  // Upward initially
            this.score = 0;
            this.lives = 3;
            this.levelCleared = false;
            this.bricks = new java.util.ArrayList<>();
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
            this.bricks.add(new int[]{x, y, durability});
        }

        public void tick(Move move) {
            movePaddle(move);
            moveBall();
            
            // Handle ball reaching the bottom
            if (ballY >= boardHeight) {
                lives--;
                if (lives > 0) {
                    repositionBallAndPaddleAfterLoss();
                    return;
                }
                // Do not call reset if all lives are lost
                return;
            }

            handleWallAndPaddleCollisions();
            handleBricks();

            levelCleared = bricks.isEmpty();
        }

        private void movePaddle(Move move) {
            switch (move) {
                case LEFT:
                    if (paddleX > 0) paddleX--;
                    break;
                case RIGHT:
                    if (paddleX < boardWidth - 1) paddleX++;
                    break;
                case NONE:
                default:
                    break;
            }
        }

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;

            // Bounce ball horizontally off walls
            if (ballX < 0 || ballX >= boardWidth) {
                ballVX *= -1;
            }
        }

        private void handleWallAndPaddleCollisions() {
            // Bounce ball vertically off walls
            if (ballY < 0) {
                ballVY *= -1;
            }

            // Bounce ball off the paddle
            if (ballY == boardHeight - 2 && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY *= -1;
            }
        }

        private void handleBricks() {
            for (int i = 0; i < bricks.size(); i++) {
                int[] brick = bricks.get(i);
                int brickX = brick[0];
                int brickY = brick[1];
                int durability = brick[2];

                if (brickX <= ballX && ballX < brickX + 1 && brickY <= ballY && ballY < brickY + 1) {
                    durability--;
                    if (durability <= 0) {
                        bricks.remove(i);
                        i--;  // Decrease i because the list size has changed
                        score += SCORE_POINTS_PER_BRICK;
                        break;
                    } else {
                        bricks.set(i, new int[]{brickX, brickY, durability});  // Update brick durability
                    }
                }
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            this.ballX = paddleX;
            this.ballY = this.paddleY - 1;
            this.ballVX = 0;
            this.ballVY = -1;
        }

        public int getScore() {
            return score;
        }

        public int getLives() {
            return lives;
        }

        public boolean isLevelCleared() {
            return levelCleared && bricks.isEmpty();
        }

        public int getBrickCount() {
            return bricks.size();
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}