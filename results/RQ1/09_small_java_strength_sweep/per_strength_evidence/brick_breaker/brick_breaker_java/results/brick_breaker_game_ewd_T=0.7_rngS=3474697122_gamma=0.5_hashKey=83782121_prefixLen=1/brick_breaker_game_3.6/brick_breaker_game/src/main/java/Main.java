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
            paddleX = 5; // Centered paddle at x=5, y=8
            paddleY = 8;
            ballX = 5;   // Default ball position and velocity
            ballY = 7;
            ballVX = 1;
            ballVY = -1;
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
            bricks.add(new Brick(x, y, durability));
        }

        public void tick(Move move) {
            boolean brickRemoved = handlePaddleMove(move);
            brickRemoved |= moveBall();
            if (checkBottomBoundaryCollision()) {
                lives--;
                return; // Do not proceed with further collision checks if ball goes out of bottom
            }
            checkWallAndPaddleCollisions();
            brickRemoved |= checkBricksCollision();
            updateScore(brickRemoved);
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

        private boolean handlePaddleMove(Move move) {
            switch (move) {
                case LEFT:
                    if (paddleX > 0) {
                        paddleX--;
                        return false;
                    }
                    break;
                case RIGHT:
                    if (paddleX < 9) {
                        paddleX++;
                        return false;
                    }
                    break;
                case NONE:
                    // Do nothing
                    break;
            }
            return false;
        }

        private boolean moveBall() {
            boolean brickRemoved = false;
            ballX += ballVX;
            ballY += ballVY;

            // Check if ball collides with any brick and handle collision
            brickRemoved = handleBricks();

            return brickRemoved;
        }

        private boolean checkBottomBoundaryCollision() {
            return ballY >= 10;
        }

        private void checkWallAndPaddleCollisions() {
            // Wall collision
            if (ballX <= 0 || ballX >= 9) {
                ballVX *= -1; // Reverse horizontal direction
            }
            if (ballY <= 0) {
                ballVY *= -1; // Reverse vertical direction
            }

            // Paddle collision
            if (ballY == 7 && Math.abs(paddleX - ballX) <= 1) {
                ballVY *= -1; // Reverse vertical direction
            }
        }

        private boolean checkBricksCollision() {
            boolean brickRemoved = false;
            for (int i = bricks.size() - 1; i >= 0; i--) {
                Brick brick = bricks.get(i);
                if (Math.abs(brick.getX() - ballX) <= 1 && Math.abs(brick.getY() - ballY) <= 1) {
                    brick.setDurability(brick.getDurability() - 1);
                    ballVY *= -1; // Reverse vertical direction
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

        private void checkLevelCompletion() {
            if (bricks.isEmpty()) {
                levelCleared = true;
            } else {
                levelCleared = false;
            }
        }

        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private int paddleX, paddleY, ballX, ballY, ballVX, ballVY, score, lives;
        private boolean levelCleared;
        private final List<Brick> bricks = new ArrayList<>();
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }

    public static void main(String[] args) {
        Engine engine = new Engine();
        // Optional safe demo: can be extended with specific demo logic
        engine.reset();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Move.NONE);
    }

    private static class Brick {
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

        private final int x, y;
        private int durability;
    }
}