import java.util.ArrayList;
import java.util.List;

public class Main {

    public static class Engine {
        public Engine() {
            reset();
        }

        public void reset() {
            score = 0;
            lives = 3;
            levelCleared = false;
            paddleX = 5; // Centered paddle at y=8
            paddleY = 8;
            ballX = 5; // Default ball position
            ballY = 7; // Above paddle
            ballVX = 0; // No initial horizontal velocity
            ballVY = -1; // Moves up initially
            bricks.clear();
        }

        public void setBall(int x, int y, int vx, int vy) {
            ballX = x;
            ballY = y;
            ballVX = vx;
            ballVY = vy;
        }

        public void clearBricks() {
            bricks.clear();
        }

        public void addBrick(int x, int y, int durability) {
            if (durability > 0 && x >= 0 && x < boardWidth && y >= 0 && y < boardHeight) {
                bricks.add(new Brick(x, y, durability));
            }
        }

        public void tick(Move move) {
            // 1) Paddle move
            handlePaddleMove(move);
            // 2) Ball motion
            updateBallPosition();
            // 3) Bottom loss check
            if (isBallBelowBottom()) {
                handleBottomCollision();
                return; // Do not proceed with further collision checks
            }
            // 4) Wall and paddle collisions
            handleWallAndPaddleCollisions();
            // 5) Brick collision
            boolean brickRemoved = handleBricks();
            // 6) Score update
            updateScore(brickRemoved);
            // 7) Level completion
            updateLevelCompletion();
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

        private void handlePaddleMove(Move move) {
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            } else if (move == Move.RIGHT && paddleX < boardWidth - 1) {
                paddleX++;
            }
        }

        private void updateBallPosition() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private boolean isBallBelowBottom() {
            return ballY >= boardHeight;
        }

        private void handleBottomCollision() {
            lives--;
            repositionBallAndPaddleAfterLoss();
        }

        private void handleWallAndPaddleCollisions() {
            // Left Wall Collision
            if (ballX <= 0) {
                ballVX *= -1;
                ballX = 1; // Rebound from left boundary
            }
            // Right Wall Collision
            if (ballX >= boardWidth - 1) {
                ballVX *= -1;
                ballX = boardWidth - 2; // Rebound from right boundary
            }
            // Top Wall Collision
            if (ballY <= 0) {
                ballVY *= -1;
                ballY = 1; // Rebound from top boundary
            }
            // Paddle Collision
            if (ballY == boardHeight - 1 - paddleHeight && Math.abs(ballX - paddleX) < 1) {
                ballVY *= -1; // Reverse direction when hitting the paddle
                ballY = boardHeight - 1 - paddleHeight - 1; // Rebound from paddle boundary
            }
        }

        private boolean handleBricks() {
            boolean brickRemoved = false;
            for (int i = bricks.size() - 1; i >= 0; i--) {
                Brick brick = bricks.get(i);
                if (Math.abs(brick.getX() - ballX) < 1 && Math.abs(brick.getY() - ballY) < 1) {
                    brick.setDurability(brick.getDurability() - 1);
                    if (brick.getDurability() <= 0) {
                        bricks.remove(i);
                        brickRemoved = true;
                    }
                }
            }
            return brickRemoved;
        }

        private void updateScore(boolean brickRemoved) {
            if (brickRemoved) {
                score += 100;
            }
        }

        private void updateLevelCompletion() {
            if (bricks.isEmpty()) {
                levelCleared = true;
            } else {
                levelCleared = false;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball above paddle, centered and moving upward
            ballX = paddleX;
            ballY = paddleY - 1;
            ballVX = 0;
            ballVY = -1;
        }

        private static final int boardWidth = 10;
        private static final int boardHeight = 10;
        private static final int paddleHeight = 1; // Height of paddle

        private List<Brick> bricks = new ArrayList<>();
        private int paddleX, paddleY, ballX, ballY, ballVX, ballVY, score, lives;
        private boolean levelCleared;
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }

    public static class Brick {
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

        public void setDurability(int durability) {
            this.durability = durability;
        }

        private int x;
        private int y;
        private int durability;
    }

    public static void main(String[] args) {
        Engine engine = new Engine();
        // Optional safe demo:
        engine.reset();
        engine.setBall(5, 7, 0, -1);
        engine.addBrick(5, 3, 1);
        engine.tick(Move.NONE);
    }
}