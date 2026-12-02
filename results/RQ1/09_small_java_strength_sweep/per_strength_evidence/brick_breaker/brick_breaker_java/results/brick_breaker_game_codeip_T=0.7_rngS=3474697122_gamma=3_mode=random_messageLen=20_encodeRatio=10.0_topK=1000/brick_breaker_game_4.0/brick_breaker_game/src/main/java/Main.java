public class Main {

    // Enum for paddle control
    public enum Move {
        LEFT, RIGHT, NONE
    }

    // Nested static class to manage game engine
    public static class Engine {
        // Constants
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int INITIAL_LIVES = 3;
        private static final int BRICK_POINTS = 100;

        // Game state variables
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private int paddleX;
        private int score;
        private int lives;
        private boolean levelCleared;
        private List<int[]> bricks; // Each brick represented as [x, y, durability]

        // Constructor
        public Engine() {
            reset();
        }

        // Resets the game to initial state
        public void reset() {
            ballX = 5;
            ballY = 7;
            ballVX = 1;
            ballVY = 1;
            paddleX = 4; // Center of paddle
            score = 0;
            lives = INITIAL_LIVES;
            levelCleared = false;
            bricks.clear();
        }

        // Sets the ball to given coordinates and velocity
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

        // Adds a brick at specified coordinates with given durability
        public void addBrick(int x, int y, int durability) {
            if (bricks == null) bricks = new ArrayList<>();
            bricks.add(new int[]{x, y, durability});
        }

        // Processes a game tick
        public void tick(Move move) {
            // Step 1: Handle paddle move
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            } else if (move == Move.RIGHT && paddleX < BOARD_WIDTH - 1) {
                paddleX++;
            }

            // Step 2: Advance ball motion
            ballX += ballVX;
            ballY += ballVY;

            // Step 3: Handle bottom-cross life decrement
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                if (lives <= 0) reset();
                else repositionBallAndPaddleAfterLoss();
                return; // Exit after reposition to avoid other checks
            }

            // Step 4: Handle wall and paddle collision
            if (ballX < 0) ballVX *= -1; // Left wall collision
            if (ballX >= BOARD_WIDTH) ballVX *= -1; // Right wall collision
            if (ballY <= 0) ballVY *= -1; // Top wall collision

            // Paddle collision detection
            if (ballY == PADDLE_Y && Math.abs(paddleX - ballX) <= 1) ballVY = -1;

            // Step 5: Handle brick collision
            if (!handleBricks()) levelCleared = false; // Update level cleared flag

            // Step 6: Score update and level cleared detection
            if (bricks.isEmpty()) levelCleared = true;
        }

        // Returns the current score
        public int getScore() {
            return score;
        }

        // Returns the remaining lives
        public int getLives() {
            return lives;
        }

        // Returns if the level is cleared
        public boolean isLevelCleared() {
            return levelCleared;
        }

        // Returns the number of remaining bricks
        public int getBrickCount() {
            if (bricks == null) return 0;
            return bricks.size();
        }

        // Helper function to reposition ball and paddle after a loss
        private void repositionBallAndPaddleAfterLoss() {
            ballX = paddleX;
            ballY = PADDLE_Y - 1;
            ballVX = 1;
            ballVY = -1;
            levelCleared = false;
        }

        // Helper function to check and handle brick collisions
        private boolean handleBricks() {
            for (int i = 0; i < bricks.size(); i++) {
                int[] brick = bricks.get(i);
                int brickX = brick[0];
                int brickY = brick[1];
                int durability = brick[2];

                if (ballX == brickX && ballY == brickY) {
                    bricks.remove(i);
                    score += BRICK_POINTS;
                    ballVY = -1; // Reverse direction upon collision with brick
                    levelCleared = true; // Provisionally set true until checked outside of loop
                    break;
                }
            }

            // Return true if any bricks remain; false if all are gone
            return bricks.isEmpty();
        }
    }

    // Runtime entrypoint for the game
    public static void main(String[] args) {
        // Initialize engine
        Engine engine = new Engine();
        engine.reset();

        // Example demo tick to demonstrate functionality
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);

        // Verify state after tick
        assert (engine.getScore() == 100) : "Score mismatch";
        assert (engine.getLives() == 3) : "Life count mismatch";
        assert (engine.isLevelCleared()) : "Level not marked as cleared";
        assert (engine.getBrickCount() == 0) : "Bricks remain";
    }
}