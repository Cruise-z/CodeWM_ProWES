import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Start a safe, no-IO demo and return normally without exceptions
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
        private int paddleX = 5; // Center of the board
        private int paddleY = 8;
        private int ballX = 5; // Safe default position
        private int ballY = 4;
        private int ballVX = 0;
        private int ballVY = 0;
        private List<Brick> bricks = new ArrayList<>();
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
            paddleX = 5; // Center of the board
            paddleY = 8;
            ballX = 5; // Safe default position
            ballY = 4;
            ballVX = 0;
            ballVY = 0;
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
            // Removes all bricks
            bricks.clear();
        }

        public void addBrick(int x, int y, int durability) {
            // Adds a brick at integer grid coordinates with integer durability
            bricks.add(new Brick(x, y, durability));
        }

        public void tick(Move move) {
            // Perform one discrete tick with exact order
            handlePaddleMove(move);
            moveBall();
            checkBottomCrossing();
            handleWallAndPaddleCollisions();
            handleBricks();
            updateScore();
            checkLevelCompletion();
        }

        private void handlePaddleMove(Move move) {
            switch (move) {
                case LEFT:
                    if (paddleX > 0) {
                        paddleX--;
                    }
                    break;
                case RIGHT:
                    if (paddleX < boardWidth - 1) {
                        paddleX++;
                    }
                    break;
                case NONE:
                    // No movement
                    break;
            }
        }

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private void checkBottomCrossing() {
            if (ballY >= boardHeight) {
                lives--;
                if (lives > 0) {
                    repositionBallAndPaddleAfterLoss();
                }
                // Do not call public reset() from this branch
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Move the ball and paddle to safe positions
            ballX = 5; // Safe default position
            ballY = 4;
            ballVX = 0;
            ballVY = 0;
            paddleX = 5; // Center of the board
        }

        private void handleWallAndPaddleCollisions() {
            // Handle collisions with left/right/top walls
            if (ballX <= 0 || ballX >= boardWidth - 1) {
                ballVX *= -1;
            }
            if (ballY <= 0) {
                ballVY *= -1;
            }
            // Handle collision with paddle
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY *= -1;
            }
        }

        private void handleBricks() {
            for (int i = bricks.size() - 1; i >= 0; i--) {
                Brick brick = bricks.get(i);
                if (brick.isHit(ballX, ballY)) {
                    brick.decreaseDurability();
                    if (brick.isBroken()) {
                        bricks.remove(brick);
                    }
                }
            }
        }

        private void updateScore() {
            int bricksRemoved = boardWidth * boardHeight - bricks.size();
            score += bricksRemoved * 100; // Assuming each brick is worth 100 points
        }

        private void checkLevelCompletion() {
            levelCleared = bricks.isEmpty();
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
            // Returns true only if all bricks are removed in this tick
            return levelCleared;
        }

        public int getBrickCount() {
            // Returns the current number of bricks
            return bricks.size();
        }

        private static class Brick {
            private int x;
            private int y;
            private int durability;

            public Brick(int x, int y, int durability) {
                this.x = x;
                this.y = y;
                this.durability = durability;
            }

            public boolean isHit(int ballX, int ballY) {
                return ballX == x && ballY == y;
            }

            public void decreaseDurability() {
                if (durability > 0) {
                    durability--;
                }
            }

            public boolean isBroken() {
                return durability == 0;
            }
        }
    }

    public enum Move {
        LEFT,
        RIGHT,
        NONE
    }
}