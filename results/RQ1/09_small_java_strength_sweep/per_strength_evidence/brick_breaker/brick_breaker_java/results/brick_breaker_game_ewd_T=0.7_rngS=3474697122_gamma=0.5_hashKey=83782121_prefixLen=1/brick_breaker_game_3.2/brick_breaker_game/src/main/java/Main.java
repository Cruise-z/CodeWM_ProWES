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
        private List<Brick> bricks = new ArrayList<>();
        private int score, lives;
        private boolean levelCleared;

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
                // Do nothing, ball will be handled in the bottom loss check
            }
        }

        private boolean isBallBelowBottom() {
            return ballY >= BOARD_HEIGHT;
        }

        private void handleBottomCollision() {
            if (lives > 0) {
                lives--;
            }
            repositionBallAndPaddleAfterLoss();
        }

        private void handleWallAndPaddleCollisions() {
            // Top wall reflection
            if (ballY == 0) {
                ballVY *= -1;
            }
            // Left and right wall reflections
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX *= -1;
            }
            // Paddle collision
            if (ballY == BOARD_HEIGHT - 1 && Math.abs(ballX - paddleX) <= 1) {
                ballVY *= -1; // Reflect upwards
            }
        }

        private boolean handleBricks() {
            boolean brickRemoved = false;
            for (int i = bricks.size() - 1; i >= 0; i--) {
                Brick brick = bricks.get(i);
                if (Math.abs(brick.x - ballX) == 0 && Math.abs(brick.y - ballY) == 0) {
                    brick.durability--;
                    if (brick.durability <= 0) {
                        bricks.remove(i);
                        brickRemoved = true;
                    }
                    ballVY *= -1; // Reflect upwards
                    break; // One ball hit at a time
                }
            }
            return brickRemoved;
        }

        private void updateScore(boolean brickRemoved) {
            if (brickRemoved) {
                score += 100;
            }
        }

        private void checkLevelCompletion() {
            if (bricks.isEmpty()) {
                levelCleared = true;
            } else {
                levelCleared = false;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball above paddle and reset velocity
            ballX = paddleX;
            ballY = paddleY - 1;
            ballVX = 0;
            ballVY = -1;
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        // Optional safe demo: clearBricks(), setBall(safe), tick(NONE)
    }
}