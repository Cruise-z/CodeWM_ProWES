public class Main {

    // Enum for move directions
    public enum Move {
        LEFT, RIGHT, NONE
    }

    // Engine class to manage game state and logic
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

        // Adds a brick at specified coordinates with given durability
        public void addBrick(int x, int y, int durability) {
            if (durability > 0) bricks.add(new int[]{x, y, durability});
        }

        // Processes a game tick
        public void tick(Move move) {
            // Step 1: Process paddle move
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            }
            if (move == Move.RIGHT && paddleX < BOARD_WIDTH - 1) {
                paddleX++;
            }

            // Step 2: Advance ball motion
            ballX += ballVX;
            ballY += ballVY;
            if (ballX < 0) ballX *= -1; ballVX *= -1; // Reflect off left edge
            if (ballX >= BOARD_WIDTH) ballX -= 2 * (ballX - BOARD_WIDTH + 1); ballVX *= -1; // Reflect off right edge

            // Step 3: Handle bottom-crossing life loss
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return; // Exit method after repositioning
            }

            // Step 4: Handle wall (top) and paddle collision
            if (ballY <= 0) ballVY *= -1; // Reflect off top edge

            // Reflect off paddle
            if (ballY == PADDLE_Y && Math.abs(paddleX - ballX) <= 1) ballVY = -1;

            // Step 5: Handle brick collision, durability/removal and score update 
            for (Iterator<int[]> iter = bricks.iterator(); iter.hasNext();) {
                int[] brick = iter.next();
                if (ballX == brick[0] && ballY == brick[1]) {
                    score += BRICK_POINTS;
                    iter.remove(); // Remove broken brick
                    ballVY = -1;    // Reflect off brick
                    levelCleared = bricks.isEmpty();
                    break;
                }
            }

            // Step 6: No further actions if ball didn't touch anything
            // Step 7: Check if all bricks are gone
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

        // Returns if the level is cleared in last tick
        public boolean isLevelCleared() {
            return levelCleared;
        }

        // Returns the number of bricks remaining
        public int getBrickCount() {
            return bricks.size();
        }

        // Helper function to reposition ball and paddle after bottom-cross life loss
        private void repositionBallAndPaddleAfterLoss() {
            ballX = paddleX;
            ballY = PADDLE_Y - 1;
            ballVX = ballVX < 0 ? -1 : 1; // Ensure some horizontal motion
            ballVY = -1;                     // Ensure vertical motion upward initially
            // Paddle remains in place, ready for next ball launch.
        }
    }

    // Main entrypoint for running a safe, no-IO demo.
    // Returns normally without exceptions; does not persist state across process runs.
    // Does not call public reset() since demo is safe to not initialize bricks, etc..
    // Possible demo steps could safely be: reset(), setBall(), tick(), getters()..
    // Actual demo steps not implemented here per task constraints.
    // Could add more test cases to verify game logic correctness.
    // Current task focuses primarily on unit tests.
    public static void main(String[] args) {}

}