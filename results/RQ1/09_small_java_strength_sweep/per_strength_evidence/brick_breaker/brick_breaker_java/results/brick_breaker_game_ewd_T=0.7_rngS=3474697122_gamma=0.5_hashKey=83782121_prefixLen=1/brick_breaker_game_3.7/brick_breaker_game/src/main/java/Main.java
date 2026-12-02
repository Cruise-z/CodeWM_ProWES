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
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            } else if (move == Move.RIGHT && paddleX < 9) {
                paddleX++;
            }
            return false;
        }

        private boolean moveBall() {
            ballX += ballVX;
            ballY += ballVY;
            return false;
        }

        private boolean checkBottomBoundaryCollision() {
            if (ballY >= 10) {
                repositionBallAndPaddleAfterLoss();
                return true;
            }
            return false;
        }

        private void checkWallAndPaddleCollisions() {
            // Left Wall Collision
            if (ballX <= 0 && ballVX < 0) {
                ballVX *= -1;
            }
            // Right Wall Collision
            if (ballX >= 9 && ballVX > 0) {
                ballVX *= -1;
            }
            // Top Wall Collision
            if (ballY <= 0 && ballVY < 0) {
                ballVY *= -1;
            }
            // Paddle Collision
            if (ballY == paddleY && Math.abs(paddleX - ballX) <= 1 && ballVY > 0) {
                ballVY *= -1; // Reverse direction
            }
        }

        private boolean checkBricksCollision() {
            boolean brickRemoved = false;
            for (int i = bricks.size() - 1; i >= 0; i--) {
                Brick brick = bricks.get(i);
                if (Math.abs(brick.getX() - ballX) <= 0 && Math.abs(brick.getY() - ballY) <= 0) {
                    brick.setDurability(brick.getDurability() - 1);
                    ballVY *= -1; // Reverse direction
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

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball above paddle with default velocity
            ballX = paddleX;
            ballY = paddleY - 1; // One row above paddle
            ballVX = 1;
            ballVY = -1;
            // Reset level-cleared status if needed
            if (bricks.size() > 0) {
                levelCleared = false;
            }
        }

        private List<Brick> bricks = new ArrayList<>();
        private boolean levelCleared = false;
        private int score = 0;
        private int lives = 0;
        private int paddleX, paddleY, ballX, ballY, ballVX, ballVY;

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

            private final int x;
            private final int y;
            private int durability;
        }
    }

    public enum Move { LEFT, RIGHT, NONE }

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();

        // Optional no-IO demo: clear bricks, add a brick and the ball in a way to hit it
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);

        // Another demo to test bottom crossing and life deduction
        engine.reset();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Move.NONE);
    }
}