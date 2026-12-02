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
        engine.addBrick(5, 3, 1);
        engine.tick(Move.NONE);

        // Getters to ensure everything works as expected
        System.out.println("Score: " + engine.getScore());
        System.out.println("Lives: " + engine.getLives());
        System.out.println("Level Cleared: " + engine.isLevelCleared());
        System.out.println("Brick Count: " + engine.getBrickCount());
    }

    public static class Engine {
        private int boardWidth = 10;
        private int boardHeight = 10;
        private int paddleX = 4;
        private int paddleY = 8;
        private int ballX = 5;
        private int ballY = 4;
        private int ballVX = 0;
        private int ballVY = -1;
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
            paddleX = 4;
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
            // Removes all bricks
            bricks.clear();
        }

        public void addBrick(int x, int y, int durability) {
            // Adds a brick at integer grid coordinates with integer durability
            bricks.add(new Brick(x, y, durability));
        }

        public void tick(Move move) {
            // Performs one discrete tick
            levelCleared = false;
            movePaddle(move);
            moveBall();
            if (handleBottomCrossing()) {
                return;
            }
            handleWallAndPaddle();
            handleBricks();
            updateScore();
        }

        private void movePaddle(Move move) {
            // Move the paddle according to the input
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
            // Advance the ball by integer velocity
            ballX += ballVX;
            ballY += ballVY;
        }

        private boolean handleBottomCrossing() {
            // Check for bottom boundary crossing
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return true;
            }
            return false;
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball and paddle after a life loss
            ballX = 5;
            ballY = 4;
            ballVX = 0;
            ballVY = -1;
            paddleX = 4;
        }

        private void handleWallAndPaddle() {
            // Handle collisions with walls and paddle
            if (ballX <= 0 || ballX >= boardWidth - 1) {
                ballVX *= -1; // Reverse horizontal velocity
            }
            if (ballY <= 0) {
                ballVY *= -1; // Reverse vertical velocity (top wall)
            }
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY *= -1; // Reverse vertical velocity (paddle collision)
            }
        }

        private void handleBricks() {
            // Handle collisions with bricks
            for (int i = bricks.size() - 1; i >= 0; i--) {
                Brick brick = bricks.get(i);
                if (ballX >= brick.getX() && ballX <= brick.getX() + 1 &&
                    ballY == brick.getY()) {
                    brick.decreaseDurability();
                    if (brick.getDurability() <= 0) {
                        bricks.remove(i);
                        levelCleared = bricks.isEmpty();
                    }
                    ballVY *= -1; // Reverse vertical velocity (brick collision)
                    break;
                }
            }
        }

        private void updateScore() {
            // Update score based on removed bricks
            if (levelCleared) {
                score += 100 * (boardWidth * boardHeight - bricks.size());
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
            // Returns true if level is cleared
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

            public int getX() {
                return x;
            }

            public int getY() {
                return y;
            }

            public int getDurability() {
                return durability;
            }

            public void decreaseDurability() {
                durability--;
            }
        }
    }

    public enum Move {
        LEFT,
        RIGHT,
        NONE
    }
}