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
            if (bricks == null) {
                bricks = new ArrayList<>();
            }
            bricks.add(new int[]{x, y, durability});
        }

        // Performs one discrete game tick
        public void tick(Move move) {
            // 1. Paddle move
            if (move == Move.LEFT && paddleX > 0) {
                paddleX -= 1;
            } else if (move == Move.RIGHT && paddleX < BOARD_WIDTH - 1) {
                paddleX += 1;
            }

            // 2. Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3. Check if ball hits bottom edge
            if (ballY >= BOARD_HEIGHT) {
                lives -= 1;
                repositionBallAndPaddleAfterLoss();
                return; // Exit early, do not process further collision checks
            }

            // 4. Handle wall and paddle collision
            handleWallAndPaddle();

            // 5. Handle brick collision
            handleBricks();

            // 6. Score update and level cleared flag
            if (bricks.isEmpty()) {
                levelCleared = true;
            }
        }

        // Helper function to reposition ball and paddle after a loss
        private void repositionBallAndPaddleAfterLoss() {
            ballX = paddleX + 1; // Center of paddle
            ballY = PADDLE_Y - 1; // One row above the paddle
            ballVX = 1; // Simple horizontal motion
            ballVY = -1; // Simple downward vertical motion
            levelCleared = false;
        }

        // Helper function to handle ball collision with walls or paddle
        private void handleWallAndPaddle() {
            // Left wall collision
            if (ballX < 0) {
                ballX = 0;
                ballVX *= -1; // Reverse direction
            }
            // Right wall collision
            if (ballX >= BOARD_WIDTH) {
                ballX = BOARD_WIDTH - 1;
                ballVX *= -1; // Reverse direction
            }
            // Top wall collision
            if (ballY <= 0) {
                ballY = 0;
                ballVY *= -1; // Reverse direction
            }
            // Paddle collision detection
            if (ballY == PADDLE_Y && Math.abs(ballX - paddleX) <= 1) {
                ballVY = -1; // Reflect upwards after hitting the paddle
            }
        }

        // Helper function to handle ball collision with bricks
        private void handleBricks() {
            Iterator<int[]> iterator = bricks.iterator();
            while (iterator.hasNext()) {
                int[] brick = iterator.next();
                int brickX = brick[0];
                int brickY = brick[1];
                int durability = brick[2];

                // Check if ball hits a brick
                if (ballX == brickX && ballY == brickY) {
                    iterator.remove(); // Remove brick
                    score += BRICK_POINTS; // Increase score
                    ballVY *= -1; // Reverse ball direction
                    break; // Only destroy one brick per collision
                }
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
            return bricks.isEmpty();
        }

        public int getBrickCount() {
            if (bricks == null) {
                return 0;
            }
            return bricks.size();
        }
    }

    // Main entry point
    public static void main(String[] args) {
        // Create and reset a new engine
        Engine engine = new Engine();
        engine.reset();

        // Example demo of one tick without moving the paddle
        engine.tick(Move.NONE);

        // Output some game states
        System.out.println("Score: " + engine.getScore());
        System.out.println("Lives remaining: " + engine.getLives());
        System.out.println("Bricks remaining: " + engine.getBrickCount());
        System.out.println("Is level cleared? " + engine.isLevelCleared());

        // Additional ticks to demonstrate ball dropping and score accumulation
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);
        engine.tick(Move.NONE);

        // Output final game states
        System.out.println("Score after hitting brick: " + engine.getScore());
        System.out.println("Is level cleared? " + engine.isLevelCleared());

        // Simulate ball dropping and losing a life
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Move.NONE);
        engine.tick(Move.NONE);

        // Output final game states
        System.out.println("Lives remaining after bottom-cross: " + engine.getLives());
    }
}