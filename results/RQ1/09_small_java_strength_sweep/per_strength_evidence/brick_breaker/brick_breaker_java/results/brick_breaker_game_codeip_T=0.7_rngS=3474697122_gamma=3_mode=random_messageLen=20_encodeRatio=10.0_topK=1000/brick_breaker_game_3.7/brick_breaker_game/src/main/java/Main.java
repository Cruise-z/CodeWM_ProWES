public class Main {

    // Enum for paddle control
    public enum Move {
        LEFT, RIGHT, NONE
    }

    // Nested static class to manage game engine state and logic
    public static class Engine {
        // Constants
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int BRICK_POINTS = 100;

        // Game state variables
        private int boardWidth;
        private int boardHeight;
        private int paddleX;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private List<int[]> bricks; // Each brick stored as [x, y, durability]
        private int score;
        private int lives;
        private boolean levelCleared;
        private int brickCount;

        // Constructor
        public Engine() {
            // Initialize internal defaults
            reset();
        }

        // Resets the game to initial state
        public void reset() {
            paddleX = 4; // Center of the paddle
            ballX = 5;
            ballY = 7;
            ballVX = 0;
            ballVY = -1; // Initial ball upwards towards bricks
            bricks = new ArrayList<>();
            score = 0;
            lives = 3;
            levelCleared = false;
            brickCount = 0;
            // Additional initialization if needed
        }

        // Sets the ball position and velocity deterministically
        public void setBall(int x, int y, int vx, int vy) {
            ballX = x;
            ballY = y;
            ballVX = vx;
            ballVY = vy;
        }

        // Clears all bricks
        public void clearBricks() {
            bricks.clear();
            brickCount = 0;
            levelCleared = false; // Zero bricks alone does not clear the level
        }

        // Adds a brick at specified coordinates with given durability
        public void addBrick(int x, int y, int durability) {
            if (durability > 0) {
                bricks.add(new int[]{x, y, durability});
                brickCount++;
            }
        }

        // Performs one discrete game tick
        public void tick(Move move) {
            // 1. Paddle move
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            } else if (move == Move.RIGHT && paddleX < boardWidth - 1) {
                paddleX++;
            }

            // 2. Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3. Bottom loss check (ballY >= 10) decrements lives
            if (ballY >= boardHeight) {
                lives--;
                if (lives <= 0) {
                    levelCleared = true; // Assuming we want to end the game here, otherwise it can remain false
                }
                repositionBallAndPaddleAfterLoss();
                return; // Return early, no need for further collision checks
            }

            // 4. Handle wall (left/right/top) and paddle collisions
            handleWallAndPaddle();

            // 5. Brick collision and removal
            handleBricks();

            // 6. Score update (+100 per brick)
            // This is handled in `handleBricks`

            // 7. Set `levelCleared` only if the last brick was hit in that tick
            if (bricks.isEmpty() && brickCount == 0) {
                levelCleared = true;
            }
        }

        // Handle collisions with walls (left, right, top) and paddle
        private void handleWallAndPaddle() {
            // Top wall collision
            if (ballY <= 0) {
                ballVY = -ballVY;
            }

            // Left wall collision
            if (ballX <= 0) {
                ballVX = -ballVX;
            }

            // Right wall collision
            if (ballX >= boardWidth - 1) {
                ballVX = -ballVX;
            }

            // Paddle collision (ballY should always be less than paddleY + height which is 8 + 1)
            if (ballY == PADDLE_Y && Math.abs(paddleX - ballX) <= 1) {
                ballVY = -ballVY;
            }
        }

        // Handle collisions with bricks
        private void handleBricks() {
            for (Iterator<int[]> iterator = bricks.iterator(); iterator.hasNext();) {
                int[] brick = iterator.next();
                int brickX = brick[0];
                int brickY = brick[1];
                int brickDurability = brick[2];

                if (ballX == brickX && ballY == brickY) {
                    iterator.remove(); // Remove brick
                    score += BRICK_POINTS;
                    brickCount--;

                    ballVY = -ballVY; // Reverse ball direction
                    break; // Assuming ball destroys at most one brick at a time
                }
            }
        }

        // Repositions ball and paddle after a loss without resetting the game
        private void repositionBallAndPaddleAfterLoss() {
            ballX = paddleX;
            ballY = PADDLE_Y - 1; // Place ball just above the paddle
            ballVX = 0;
            ballVY = -1; // Pointing upwards towards bricks
            // Additional logic if needed
        }

        // Returns the current score
        public int getScore() {
            return score;
        }

        // Returns the remaining lives
        public int getLives() {
            return lives;
        }

        // Returns the level cleared flag
        public boolean isLevelCleared() {
            return levelCleared;
        }

        // Returns the brick count
        public int getBrickCount() {
            return brickCount;
        }
    }

    // Main entry point
    public static void main(String[] args) {
        // Create and reset an instance of Engine
        Engine engine = new Engine();
        engine.reset();

        // Optional safe demo:
        // engine.clearBricks();
        // engine.setBall(5, 9, 0, 1);
        // engine.tick(Move.NONE);

        // Getters to demonstrate functionality, could be printed or asserted in tests
        engine.getScore();
        engine.getLives();
        engine.isLevelCleared();
        engine.getBrickCount();

        // Return normally without IO
    }
}