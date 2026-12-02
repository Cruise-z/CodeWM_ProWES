public class Main {

    // Enum for move directions
    public enum Move {
        LEFT, RIGHT, NONE
    }

    // Engine class to manage game logic and state
    public static class Engine {
        // Constants
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int BRICK_POINTS = 100;

        // Game state variables
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private int paddleX;
        private List<int[]> bricks; // Each brick represented as [x, y, durability]
        private int score;
        private int lives;
        private boolean levelCleared;
    
        // Constructor
        public Engine() {
            reset();
        }

        // Resets game to initial state
        public void reset() {
            ballX = BOARD_WIDTH / 2;
            ballY = BOARD_HEIGHT - 3;
            ballVX = 1;
            ballVY = -1;
            paddleX = BOARD_WIDTH / 2;
            bricks = new ArrayList<>();
            score = 0;
            lives = 3;
            levelCleared = false;
        }

        // Sets ball position and velocity
        public void setBall(int x, int y, int vx, int vy) {
            ballX = x;
            ballY = y;
            ballVX = vx;
            ballVY = vy;
        }

        // Clears all bricks
        public void clearBricks() {
            bricks.clear();
        }

        // Adds a brick at specified coordinates with durability
        public void addBrick(int x, int y, int durability) {
            if (durability > 0) {
                bricks.add(new int[]{x, y, durability});
            }
        }

        // Performs one game tick
        public void tick(Move move) {
            // 1. Paddle movement
            if (move == Move.LEFT && paddleX > 0) {
                paddleX -= 1;
            } else if (move == Move.RIGHT && paddleX < BOARD_WIDTH - 1) {
                paddleX += 1;
            }

            // 2. Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3. Check if ball hits bottom, decrement lives if true
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return; // Exit after reposition to avoid other checks
            }

            // 4. Handle collisions
            handleWallAndPaddle();
            handleBricks();

            // 5. Score update and level cleared flag
            if (bricks.isEmpty()) {
                levelCleared = true;
            }
        }

        // Repositions ball and paddle after a loss without resetting lives or score
        private void repositionBallAndPaddleAfterLoss() {
            ballX = paddleX;
            ballY = PADDLE_Y - 1;
            ballVX = 1;
            ballVY = -1;
            // Paddle remains in place
        }

        // Handles wall and paddle collision detection
        private void handleWallAndPaddle() {
            // Top wall collision
            if (ballY <= 0) {
                ballVY = -ballVY;
            }

            // Left and right wall collision
            if (ballX < 0 || ballX >= BOARD_WIDTH) {
                ballVX = -ballVX;
            }

            // Paddle collision
            if (ballY == PADDLE_Y && Math.abs(paddleX - ballX) <= 1) {
                ballVY = -ballVY;
            }
        }

        // Handles brick collision detection
        private void handleBricks() {
            Iterator<int[]> iter = bricks.iterator();
            boolean removedAny = false;
            while (iter.hasNext()) {
                int[] brick = iter.next();
                int brickX = brick[0];
                int brickY = brick[1];
                int durability = brick[2];

                // Check if ball hits a brick
                if (ballX == brickX && ballY == brickY) {
                    iter.remove(); // Remove brick
                    removedAny = true;
                    score += BRICK_POINTS;
                    break; // Only allow collision with one brick per tick
                }
            }

            // Update the level cleared flag
            if (bricks.isEmpty() && removedAny) {
                levelCleared = true;
            }
        }

        // Getters for game state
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
    }

    // Runtime entry point
    public static void main(String[] args) {
        // Create and reset a new game engine
        Engine engine = new Engine();
        engine.reset();

        // Example demo tick without user input
        engine.tick(Move.NONE);

        // Return normally without any I/O operations
    }
}