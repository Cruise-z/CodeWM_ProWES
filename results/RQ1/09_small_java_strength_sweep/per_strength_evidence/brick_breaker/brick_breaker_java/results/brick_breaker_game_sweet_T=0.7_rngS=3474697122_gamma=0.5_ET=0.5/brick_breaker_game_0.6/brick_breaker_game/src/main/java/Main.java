import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        // Optional safe demo: clearBricks(), setBall(safe), tick(NONE)
        engine.clearBricks();
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);
        // No IO, no System.exit, no exceptions by contract
    }

    public static class Engine {
        private int boardWidth = 10;
        private int boardHeight = 10;
        private int paddleX = 5;
        private int paddleY = 8;
        private int ballX = 5;
        private int ballY = 4;
        private int ballVX = 0;
        private int ballVY = -1;
        private List<int[]> bricks = new ArrayList<>();
        private int score = 0;
        private int lives = 3;
        private boolean levelCleared = false;

        public Engine() {
            // Construct a new Engine with internal defaults
        }

        public void reset() {
            // Initializes a new game: score=0, lives=3, levelCleared=false
            score = 0;
            lives = 3;
            levelCleared = false;
            paddleX = 5;
            ballX = 5;
            ballY = 4;
            ballVX = 0;
            ballVY = -1;
            bricks.clear();
        }

        public void setBall(int x, int y, int vx, int vy) {
            // Deterministically sets ball position and integer velocity for fixtures
            ballX = x;
            ballY = y;
            ballVX = vx;
            ballVY = vy;
        }

        public void clearBricks() {
            // Removes all bricks; does not set levelCleared
            bricks.clear();
        }

        public void addBrick(int x, int y, int durability) {
            // Adds a brick at integer grid coordinates with integer durability
            bricks.add(new int[]{x, y, durability});
        }

        public void tick(Move move) {
            // Performs one discrete tick with exact order
            movePaddle(move);
            moveBall();
            checkBottomLoss();
            handleWallAndPaddleCollisions();
            handleBricks();
            updateScore();
        }

        private void movePaddle(Move move) {
            // Move paddle within bounds 0..9 at y=8
            switch (move) {
                case LEFT:
                    if (paddleX > 0) paddleX--;
                    break;
                case RIGHT:
                    if (paddleX < boardWidth - 1) paddleX++;
                    break;
                case NONE:
                    // No movement
                    break;
            }
        }

        private void moveBall() {
            // Advance ball by integer velocity
            ballX += ballVX;
            ballY += ballVY;
        }

        private void checkBottomLoss() {
            // Handle bottom boundary crossing (ballY >= 10) decrements lives
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                levelCleared = false;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball and paddle to safe positions
            ballX = 5;
            ballY = 4;
            ballVX = 0;
            ballVY = -1;
            paddleX = 5;
        }

        private void handleWallAndPaddleCollisions() {
            // Handle wall (left/right/top) and paddle collisions
            if (ballX <= 0 || ballX >= boardWidth - 1) {
                ballVX *= -1;
            }
            if (ballY <= 0) {
                ballVY *= -1;
            }
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY *= -1;
            }
        }

        private void handleBricks() {
            // Handle brick collision and removal
            boolean brickRemoved = false;
            for (int i = 0; i < bricks.size(); i++) {
                int[] brick = bricks.get(i);
                int brickX = brick[0];
                int brickY = brick[1];
                int brickDurability = brick[2];

                if (ballX == brickX && ballY == brickY) {
                    brickDurability--;
                    if (brickDurability <= 0) {
                        bricks.remove(i);
                        brickRemoved = true;
                    } else {
                        brick[2] = brickDurability;
                    }
                    break;
                }
            }
            levelCleared = brickRemoved && bricks.isEmpty();
        }

        private void updateScore() {
            // Update score (+100 per removed brick in this tick)
            if (levelCleared) {
                score += 100;
            }
        }

        public int getScore() {
            // Returns the current score
            return score;
        }

        public int getLives() {
            // Returns the remaining lives
            return lives;
        }

        public boolean isLevelCleared() {
            // Returns true only if a brick was removed during the current tick and the brick count reached zero in that same tick
            return levelCleared;
        }

        public int getBrickCount() {
            // Returns the current number of bricks
            return bricks.size();
        }
    }

    public enum Move {
        LEFT,
        RIGHT,
        NONE
    }
}