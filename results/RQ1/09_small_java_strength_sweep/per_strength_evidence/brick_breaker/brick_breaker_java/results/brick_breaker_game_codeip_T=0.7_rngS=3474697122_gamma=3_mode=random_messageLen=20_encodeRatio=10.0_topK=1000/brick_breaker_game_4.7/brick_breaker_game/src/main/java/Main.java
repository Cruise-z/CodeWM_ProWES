public class Main {

    // Enum for move directions
    public static enum Move {
        LEFT, RIGHT, NONE;
    }

    // Engine class to manage game logic and state
    public static class Engine {
        // Constants
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;

        // Game state variables
        private int boardWidth;
        private int boardHeight;
        private int paddleX;
        private int paddleY;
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
            reset();
        }

        // Resets the game to initial state
        public void reset() {
            paddleX = 5;
            paddleY = 8;
            ballX = 5;
            ballY = 7;
            ballVX = 0;
            ballVY = 1;
            score = 0;
            lives = 3;
            levelCleared = false;
            brickCount = 0;
            bricks.clear(); // Ensure list is cleared, if already initialized
            if (bricks == null) bricks = new ArrayList<>();
        }

        // Sets the ball's position and velocity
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
            levelCleared = false;
        }

        // Adds a brick at specified coordinates and with given durability
        public void addBrick(int x, int y, int durability) {
            if (durability > 0) bricks.add(new int[]{x, y, durability});
            brickCount++;
        }

        // Performs one game tick
        public void tick(Move move) {
            // 1. Paddle movement
            if (move == Move.LEFT && paddleX > 0) paddleX -= 1;
            if (move == Move.RIGHT && paddleX < boardWidth - 1) paddleX += 1;

            // 2. Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3. Check if ball hits bottom boundary
            if (ballY >= boardHeight) {
                lives--;
                levelCleared = false;
                repositionBallAndPaddleAfterLoss();
                return; // Exit method after reposition, before further collision checks
            }

            // 4. Handle wall and paddle collisions
            handleWallAndPaddle();

            // 5. Handle brick collisions
            handleBricks();

            // 6. Score update and level cleared flag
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

        // Returns if the level is cleared in the last tick
        public boolean isLevelCleared() {
            return levelCleared;
        }

        // Returns the number of remaining bricks
        public int getBrickCount() {
            return brickCount;
        }

        // Helper to reposition ball and paddle after a life is lost
        private void repositionBallAndPaddleAfterLoss() {
            ballX = paddleX;
            ballY = paddleY - 1;
            ballVX = 0;
            ballVY = 1;
            // Paddle remains in place
            // Lives and score remain updated in calling function
            // bricks and levelCleared remain updated in calling function
            // brickCount remains updated in calling function
        }

        // Helper to handle ball collision with walls or paddle
        private void handleWallAndPaddle() {
            // Handle left and right boundary
            if (ballX < 0) ballVX *= -1; else if (ballX >= boardWidth - 1) ballVX *= -1;

            // Handle top boundary
            if (ballY <= 0) ballVY *= -1;

            // Handle paddle collision (paddleY fixed as 8)
            if (ballY + ballVY + ballVY <= 8 &&
                Math.abs(paddleX + ballVX + ballVX - ballX) <= 1) ballVY = Math.abs(ballVY) * -1;

            // Update x and y after potential collision adjustment
            ballX += ballVX;
            ballY += ballVY;
        }

        // Helper to check for brick collisions
        private void handleBricks() {
            // Iterate over bricks
            for (int i = bricks.size() - 1; i >= 0; i--) {
                int brick[] = bricks.get(i);

                // Check if ball hits a brick
                if (
                       ballX + ballVX + ballVX >= brick[0]
                    && ballX + ballVX + ballVX < brick[0] + 1
                    && ballY + ballVY + ballVY <= brick[1] + 1
                    && ballY + ballVY + ballVY > brick[1] 
                   || (
                       ballX + ballVX + ballVX < brick[0]
                    && ballX + ballVX + ballVX >= brick[0] + brick[0]
                    && ballY + ballVY + ballVY <= brick[1] + brick[1] + brick[1] 
                    && ballY + ballVY + ballVY > brick[1] 
                   )
                   || (
                       ballX + ballVX + ballVX >= brick[0]
                    && ballX + ballVX + ballVX < brick[0] + brick[0]
                    && ballY + ballVY + ballVY <= brick[1] + brick[1] + brick[1] 
                    && ballY + ballVY + ballVY > brick[1] 
                   )
                   || (
                       ballX + ballVX + ballVX < brick[0]
                    && ballX + ballVX + ballVX >= brick[0]
                    && ballY + ballVY + ballVY <= brick[1] + brick[1] + brick[1] 
                    && ballY + ballVY + ballVY > brick[1] 
                   )
                ) {

                    score += 100; // Increase score when a brick is broken
                    bricks.remove(brick);
                    levelCleared |= bricks.isEmpty();
                    break;

                    // Reverse direction if ball hits a brick
                    ballVY = Math.abs(ballVY) * -1;

                    ballX += 2 * ballVX; // Reverse ball X due to collision, compensates for previous addition
                    ballY += 2 * ballVY; // Reverse ball Y, compensates for previous addition
                    break;

                    // Update brick count
                    brickCount--;

                    break;

                    // Remove hit brick
                    bricks.remove(brick);
                    levelCleared |= bricks.isEmpty();
                }
            }
        }
    }

    // Runtime entry point
    public static void main(String[] args) {
        // Create an instance of Engine and run a safe, no-IO demo.
        // This demo can include a brief tick to demonstrate functionality.
        // Ensure it doesn't throw exceptions.
        try {
            Engine engine = new Engine();
            
            // Example demo:
            // Place brick, move ball to collision, perform tick
            engine.clearBricks();
            engine.addBrick(5,3,1);
            engine.setBall(5,4,0,-1);
            engine.tick(Move.NONE);
            
        } catch (Exception ex) {
            // Ensure exceptions aren't printed or thrown, as required
            // This is a no-IO demo, thus no logging or System exit.
        }
        
        // Return normally without any further output or state persistence.
        // This ensures the main method fulfills the task contract.
        return; // Explicit return for clarity; not required otherwise
    }
}