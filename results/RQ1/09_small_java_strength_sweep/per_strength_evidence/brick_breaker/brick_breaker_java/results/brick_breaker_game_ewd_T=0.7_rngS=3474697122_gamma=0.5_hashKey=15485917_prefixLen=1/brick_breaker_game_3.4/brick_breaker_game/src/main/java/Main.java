import java.util.ArrayList;
import java.util.List;

public class Main {

    public static class Engine {
        private int boardWidth = 10;
        private int boardHeight = 10;
        private int paddleX = 4;
        private int paddleY = 8;
        private int ballX = 4;
        private int ballY = 4;
        private int ballVX = 0;
        private int ballVY = 0;
        private List<int[]> bricks = new ArrayList<>();
        private int score = 0;
        private int lives = 3;
        private boolean levelCleared = false;

        public Engine() {
            // Constructor initializes the engine
        }

        public void reset() {
            // Initialize a new game
            ballX = 4;
            ballY = 4;
            ballVX = 0;
            ballVY = 0;
            paddleX = 4;
            paddleY = 8;
            bricks.clear();
            score = 0;
            lives = 3;
            levelCleared = false;
        }

        public void setBall(int x, int y, int vx, int vy) {
            // Deterministically set ball position and velocity
            ballX = x;
            ballY = y;
            ballVX = vx;
            ballVY = vy;
        }

        public void clearBricks() {
            // Removes all bricks from the board
            bricks.clear();
        }

        public void addBrick(int x, int y, int durability) {
            // Adds a brick at specified coordinates
            if (durability > 0) {
                bricks.add(new int[]{x, y, durability});
            }
        }

        public void tick(Move move) {
            // Perform a single tick of the game
            movePaddle(move);
            moveBall();
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }
            handleCollisions();
            levelCleared = bricks.isEmpty() && levelCleared;
        }

        private void movePaddle(Move move) {
            // Move the paddle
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
                    // Do nothing
                    break;
            }
        }

        private void moveBall() {
            // Move the ball according to its current velocity
            ballX += ballVX;
            ballY += ballVY;

            // Handle ball collisions with walls
            if (ballX < 0 || ballX >= boardWidth) {
                ballVX *= -1;
                ballX = ballX < 0 ? 0 : boardWidth - 1;
            }
            if (ballY < 0) {
                ballVY *= -1;
                ballY = 0;
            }
        }

        private void handleCollisions() {
            // Handle collisions with bricks and paddle
            levelCleared = false; // Reset level cleared flag each tick
            boolean brickRemoved = handleBricks();
            if (!brickRemoved) {
                handlePaddleCollision();
            }
        }

        private boolean handleBricks() {
            // Handle collisions with bricks and update score
            boolean brickRemoved = false;
            for (int i = 0; i < bricks.size(); i++) {
                int[] brick = bricks.get(i);
                int brickX = brick[0];
                int brickY = brick[1];
                int brickDurability = brick[2];

                if (ballX >= brickX - 0.5 && ballX <= brickX + 0.5 &&
                    ballY >= brickY - 0.5 && ballY <= brickY + 0.5) {
                    bricks.remove(i);
                    i--; // Adjust for removed brick
                    brickDurability -= Math.abs(ballVX) + Math.abs(ballVY);
                    if (brickDurability > 0) {
                        bricks.add(new int[]{brickX, brickY, brickDurability});
                    }
                    brickRemoved = true;
                    score += 100;
                    levelCleared = bricks.isEmpty();
                }
            }
            if (brickRemoved) {
                bounceFromObject();
            }
            return brickRemoved;
        }

        private void handlePaddleCollision() {
            // Handle collisions with the paddle
            if (ballY >= paddleY - 0.5 &&
                ballX >= paddleX - 0.5 &&
                ballX <= paddleX + 0.5) {
                bounceFromObject();
            }
        }

        private void bounceFromObject() {
            // Reverse the Y-velocity to bounce off an object
            ballVY *= -1;
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball and paddle to a safe state
            ballX = paddleX;
            ballY = paddleY - 1;
        }

        public int getScore() {
            // Return the current score
            return score;
        }

        public int getLives() {
            // Return the remaining lives
            return lives;
        }

        public boolean isLevelCleared() {
            // Return whether the level is cleared
            return bricks.isEmpty() && levelCleared;
        }

        public int getBrickCount() {
            // Return the current number of bricks
            return bricks.size();
        }

    }

    public static enum Move {
        LEFT, RIGHT, NONE
    }

    public static void main(String[] args) {
        // Safe, no-IO demo and returns normally without exceptions
        Engine engine = new Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);
        
        System.out.println("Brick Hit Test:");
        System.out.println("Expected Score: 100, Actual: " + engine.getScore());
        System.out.println("Expected Lives: 3, Actual: " + engine.getLives());
        System.out.println("Expected Level Cleared: true, Actual: " + engine.isLevelCleared());
        System.out.println("Expected Brick Count: 0, Actual: " + engine.getBrickCount());
        
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Move.NONE);
        
        System.out.println("\nBall Drop Test:");
        System.out.println("Expected Score: 0, Actual: " + engine.getScore());
        System.out.println("Expected Lives: 2, Actual: " + engine.getLives());
        System.out.println("Expected Level Cleared: false, Actual: " + engine.isLevelCleared());
    }
}