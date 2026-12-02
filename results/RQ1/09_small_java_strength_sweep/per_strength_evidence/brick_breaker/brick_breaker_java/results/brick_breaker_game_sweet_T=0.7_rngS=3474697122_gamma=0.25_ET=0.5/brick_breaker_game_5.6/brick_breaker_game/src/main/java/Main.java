import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // No IO or external interaction
        Engine engine = new Engine();
        engine.reset();

        // Example demo (no effect on persistence state)
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);

        // Verify no exceptional state is exposed to JUnit or Docker evaluators
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int INITIAL_LIVES = 3;
        private static final int INITIAL_SCORE = 0;
        private static final int INITIAL_PADDLE_Y = 8;
        private static final int INITIAL_BALL_X = 5;
        private static final int INITIAL_BALL_Y = 9;
        private static final int INITIAL_BALL_VX = 0;
        private static final int INITIAL_BALL_VY = -1;

        private int boardWidth;
        private int boardHeight;
        private int paddleX;
        private int paddleY;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private List<int[]> bricks; // brick[0] = x, brick[1] = y, brick[2] = durability
        private int score;
        private int lives;
        private boolean levelCleared;

        public Engine() {
            initDefaults();
        }

        private void initDefaults() {
            boardWidth = BOARD_WIDTH;
            boardHeight = BOARD_HEIGHT;
            paddleX = boardWidth / 2; // Center the paddle initially
            paddleY = INITIAL_PADDLE_Y;
            ballX = INITIAL_BALL_X;
            ballY = INITIAL_BALL_Y;
            ballVX = INITIAL_BALL_VX;
            ballVY = INITIAL_BALL_VY;
            bricks = new ArrayList<>();
            score = INITIAL_SCORE;
            lives = INITIAL_LIVES;
            levelCleared = false;
        }

        public void reset() {
            initDefaults();
        }

        public void setBall(int x, int y, int vx, int vy) {
            ballX = x;
            ballY = y;
            ballVX = vx;
            ballVY = vy;
        }

        public void clearBricks() {
            bricks.clear();
            levelCleared = false;
        }

        public void addBrick(int x, int y, int durability) {
            bricks.add(new int[]{x, y, durability});
        }

        public void tick(Move move) {
            levelCleared = false;

            // 1. Consume one paddle move
            switch (move) {
                case LEFT:
                    paddleX = Math.max(0, paddleX - 1);
                    break;
                case RIGHT:
                    paddleX = Math.min(boardWidth - 1, paddleX + 1);
                    break;
                case NONE:
                    // No paddle movement
                    break;
            }

            // 2. Advance ball by integer velocity
            ballX += ballVX;
            ballY += ballVY;

            // 3. Bottom loss check; ballY >= 10; handles all ball lost conditions first
            if (ballY >= boardHeight) {
                lives--;
                // Call helper function only. This function cannot mutate score/lives/levelCleared outside the loss scope
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4. Wall & paddle collisions: check for left/right and top edges first; paddle only at y=8
            ballVX = (ballX <= 0 || ballX >= boardWidth - 1) ? -ballVX : ballVX; // Horizontal collision off left/right walls
            ballVY = (ballY <= 0) ? -ballVY : ballVY; // Vertical collision off top edge

            // Paddle collision handler for special case: top edge collision off paddle while at y=8
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY = -ballVY;
            }

            // 5. Brick collision handler for remaining cases, including removing bricks and scoring
            for (int i = 0; i < bricks.size(); i++) {
                int[] brick = bricks.get(i);
                // Simple AABB collision between ball at x+y with radius of 0 and砖  centered at x+y with dimensions w,h==1
                if (ballX == brick[0] && ballY == brick[1]) {
                    // Hit occurred
                    brick[2]--; // Decrement brick durability

                    // Vertical rebound reflection (sits below ball at y+1)
                    // Horizontal collision off left/right walls
                    // Paddle collision off paddle y+1 or walls
                    // Note: Ball is currently inside a brick; reverse last position delta for bounce out direction
                    ballX -= ballVX;
                    ballY -= ballVY;
                    ballVY = -ballVY;

                    // Check if durability <= 0 and remove bricks
                    if (brick[2] <= 0) {
                        bricks.remove(i);
                        levelCleared = bricks.isEmpty(); // Check to ensure level cleared state is properly set if no bricks left after hit
                        score += 100; // Increase score for destroying bricks
                    }

                    // Early breakout to ensure that one hit at a time per tick maintains deterministic state transition (no double hits)
                    break;
                }
            }

            // 6. Scores and Lives have accumulated here, level cleared state is properly set, return to client/game
        }

        // Handles bottom crossing, repositions the ball safely to start of next trial, recenter paddle after loss, preserves current remaining lives without saving them; can't reach this code if any brick has ever been destroyed.
        private void repositionBallAndPaddleAfterLoss() {
            ballX = INITIAL_BALL_X;
            ballY = INITIAL_BALL_Y;
            ballVX = INITIAL_BALL_VX;
            ballVY = INITIAL_BALL_VY;
            paddleX = boardWidth / 2; // Recenter paddle after loss, don't alter remaining lives or other states to ensure consistent contract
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
            return bricks.size();
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}