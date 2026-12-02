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
            // Initialize engine defaults
            reset();
        }

        // Resets the game to initial state
        public void reset() {
            paddleX = 4; // Center of board
            ballX = 5;
            ballY = 7; // Above paddle
            ballVX = 1; // Initial ball velocity
            ballVY = -1; // Initial ball velocity upwards
            score = 0;
            lives = 3;
            levelCleared = false;
            brickCount = 0;
            bricks = new ArrayList<>();
        }

        // Sets the ball position and velocity
        public void setBall(int x, int y, int vx, int vy) {
            ballX = Math.min(Math.max(x, 0), BOARD_WIDTH);
            ballY = Math.min(Math.max(y, 0), BOARD_HEIGHT);
            ballVX = vx;
            ballVY = vy;
        }

        // Clears all bricks
        public void clearBricks() {
            bricks.clear();
            brickCount = 0;
            levelCleared = false;
        }

        // Adds a brick at specified coordinates with given durability
        public void addBrick(int x, int y, int durability) {
            if (durability > 0) {
                bricks.add(new int[]{x, y, durability});
                brickCount++;
            }
        }

        // Advances the game simulation one frame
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

            // 3. Check if ball hits bottom edge, decrement live if so
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                levelCleared = false;
                repositionBallAndPaddleAfterLoss();
                return; // Exit after bottom-cross handling, before any collisions
            }

            // 4. Handle collisions: Walls and Paddle
            handleWallAndPaddle();

            // 5. Handle collisions: Bricks
            boolean brickRemoved = handleBricks();

            // 6. Score update and level cleared check
            if (brickRemoved) {
                score += BRICK_POINTS;
            }
            if (brickRemoved && bricks.isEmpty()) {
                levelCleared = true;
            }
        }

        // Returns the player score
        public int getScore() {
            return score;
        }

        // Returns the remaining lives
        public int getLives() {
            return lives;
        }

        // Returns if the level is cleared in last frame
        public boolean isLevelCleared() {
            return levelCleared;
        }

        // Returns the remaining brick count
        public int getBrickCount() {
            return brickCount;
        }

        // Private: Repositions ball and paddle after losing a life, does not reset scores and states
        private void repositionBallAndPaddleAfterLoss() {
            ballX = paddleX + 1; // Center of paddle
            ballY = PADDLE_Y - 1; // Top of paddle
            ballVX = 1; // Initial ball velocity towards right
            ballVY = -1; // Initial ball velocity upwards
            // Paddle remains in place
            // Lives and score remain unaffected as per rules
            // levelCleared and brick state unaffected as per rules
            // bricks remain intact as per rules
            // brickCount remains unaffected as per rules
        }

        // Private: Handle collisions with walls and paddle
        private void handleWallAndPaddle() {
            // Bounce left and right edges
            if (ballX < 0) {
                ballX = 0;
                ballVX *= -1; // Reverse direction
            }
            if (ballX >= BOARD_WIDTH) {
                ballX = BOARD_WIDTH - 1;
                ballVX *= -1; // Reverse direction
            }

            // Bounce top edge
            if (ballY <= 0) {
                ballY = 0;
                ballVY *= -1; // Reverse direction
            }

            // Bounce paddle
            if (ballY == PADDLE_Y && Math.abs(paddleX + 0.5 - ballX) <= 1.0) {
                ballVY = Math.abs(ballVY) * -1; // Reverse direction upwards

                // Change direction horizontally if hitting edge of paddle
                if (Math.abs(paddleX + 0.5 - ballX) <= 0.49) {
                    ballVX *= 1; // Maintain direction
                } else {
                    ballVX *= -1; // Reverse direction
                }
            }
        }

        // Private: Handle collisions with bricks and removes them
        // Returns if any bricks were removed in this frame
        private boolean handleBricks() {
            for (int i = 0; i < bricks.size(); i++) {
                int[] brick = bricks.get(i);

                // Check if ball overlaps with brick
                if (ballX == brick[0] && ballY == brick[1]) {
                    // Reduce durability and potentially remove brick
                    brick[2]--;
                    score += BRICK_POINTS;
                    if (brick[2] <= 0) {
                        // Remove brick
                        bricks.remove(brick);
                        brickCount--;

                        // Return true to indicate brick removal
                        return true;
                    }
                }
            }
            // Return false to indicate no brick removal
            return false;
        }
    }

    // Application entrypoint that runs a safe, no-IO demo path and exits normally
    public static void main(String[] args) {
        // Create and setup game engine
        Engine engine = new Engine();
        engine.reset();

        // Example demo ticks without IO
        engine.tick(Move.NONE);
        engine.tick(Move.NONE);
        engine.tick(Move.NONE);

        // Exit entrypoint without IO
    }
}