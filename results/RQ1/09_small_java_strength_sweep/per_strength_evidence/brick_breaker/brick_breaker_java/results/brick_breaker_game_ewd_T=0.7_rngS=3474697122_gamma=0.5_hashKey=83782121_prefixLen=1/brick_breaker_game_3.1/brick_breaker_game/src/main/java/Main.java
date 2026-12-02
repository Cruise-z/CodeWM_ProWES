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
                return; // Do not proceed with further collision checks on loss
            }
            // 4) Wall and paddle collisions
            handleWallAndPaddleCollisions();
            // 5) Brick collision
            boolean brickRemoved = handleBricks();
            // 6) Score update
            updateScore(brickRemoved);
            // 7) Level cleared
            checkLevelCompletion();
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

        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;

        private int paddleX, paddleY;
        private int ballX, ballY, ballVX, ballVY;
        private int score, lives;
        private boolean levelCleared;
        private List<Brick> bricks = new ArrayList<>();

        private static class Brick {
            int x, y;
            int durability;

            Brick(int x, int y, int durability) {
                this.x = x;
                this.y = y;
                this.durability = durability;
            }
        }

        private void handlePaddleMove(Move move) {
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            } else if (move == Move.RIGHT && paddleX < BOARD_WIDTH - 1) {
                paddleX++;
            }
        }

        private void updateBallPosition() {
            ballX += ballVX;
            ballY += ballVY;
            // Clamp ball within board boundaries
            if (ballX < 0) {
                ballX = 0;
                ballVX *= -1; // Reverse direction
            } else if (ballX >= BOARD_WIDTH) {
                ballX = BOARD_WIDTH - 1;
                ballVX *= -1; // Reverse direction
            } else if (ballY < 0) {
                ballY = 0;
                ballVY *= -1; // Reverse direction
            } else if (ballY == BOARD_HEIGHT) {
                // Do nothing, ball will be handled in the next step if below
            }
        }

        private boolean isBallBelowBottom() {
            return ballY >= BOARD_HEIGHT;
        }

        private void handleBottomCollision() {
            lives--;
            repositionBallAndPaddleAfterLoss();
        }

        private void handleWallAndPaddleCollisions() {
            // Top collision
            if (ballY == 0) {
                ballVY *= -1; // Reverse direction
            }
            // Left or Right collisions
            if (ballX == 0 || ballX == BOARD_WIDTH - 1) {
                ballVX *= -1; // Reverse direction
            }
            // Paddle collision
            if (ballY == BOARD_HEIGHT - 1 && Math.abs(paddleX - ballX) <= 1) {
                ballVY *= -1; // Reverse direction
            }
        }

        private boolean handleBricks() {
            boolean brickRemoved = false;
            for (var it = bricks.iterator(); it.hasNext(); ) {
                Brick brick = it.next();
                if (isBallHittingBrick(ballX, ballY, brick)) {
                    ballVY *= -1; // Reverse direction
                    brick.durability--;
                    if (brick.durability <= 0) {
                        it.remove();
                        brickRemoved = true;
                    }
                    break; // Only one brick collision per tick
                }
            }
            return brickRemoved;
        }

        private boolean isBallHittingBrick(int bx, int by, Brick brick) {
            return bx >= brick.x && bx <= brick.x && by == brick.y;
        }

        private void updateScore(boolean brickRemoved) {
            if (brickRemoved) {
                score += 100;
            }
        }

        private void checkLevelCompletion() {
            if (bricks.isEmpty()) {
                levelCleared = true;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball above paddle
            ballX = paddleX;
            ballY = paddleY - 1;
            // Reset ball velocity
            ballVX = 0;
            ballVY = -1;
            // Do not modify lives, score, levelCleared here
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        // Optional: Safe no-IO demo
        // Example: engine.setBall(5, 9, 0, 1);
        // Example: engine.tick(Move.NONE);
    }
}