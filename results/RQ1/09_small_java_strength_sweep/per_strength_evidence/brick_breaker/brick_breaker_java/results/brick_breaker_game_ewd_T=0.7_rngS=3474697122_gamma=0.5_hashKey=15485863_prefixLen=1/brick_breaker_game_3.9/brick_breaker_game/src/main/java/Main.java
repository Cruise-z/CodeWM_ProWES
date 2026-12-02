import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        
        // Optional safe demo:
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);
    }

    public static class Engine {
        private int boardWidth = 10;
        private int boardHeight = 10;
        private int paddleX = 5;  // Paddle always stays at y=8
        private int ballX = 5;    // Initial x position of the ball
        private int ballY = 7;    // Initial y position of the ball
        private int ballVX = 0;   // Initial x velocity of the ball
        private int ballVY = -1;  // Initial y velocity of the ball
        private List<Brick> bricks = new ArrayList<>();
        private int score = 0;
        private int lives = 3;
        private boolean levelCleared = false;
        private boolean ballHitBrickInCurrentTick = false;

        public Engine() {}

        public void reset() {
            paddleX = 5;  // Place paddle in the center at y=8
            ballX = 5;    // Place ball at (5, 7) with velocity (0, -1)
            ballY = 7;
            ballVX = 0;
            ballVY = -1;
            score = 0;
            lives = 3;
            levelCleared = false;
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
            movePaddle(move);
            moveBall();
            checkForBallLoss();
            handleWallAndPaddleCollisions();
            handleBricksCollisions();
            updateScore();
            checkLevelCompletion();
        }

        private void movePaddle(Move move) {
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
                    // Do nothing, paddle stays at the same position
                    break;
            }
        }

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private void checkForBallLoss() {
            if (ballY >= boardHeight) {
                lives--;
                if (lives <= 0) {
                    // Optionally reset game if needed
                }
                repositionBallAndPaddleAfterLoss();
                return;
            }
        }

        private void handleWallAndPaddleCollisions() {
            handleLeftRightWallCollision();
            handleTopWallCollision();
            handlePaddleCollision();
        }

        private void handleLeftRightWallCollision() {
            if (ballX <= 0 || ballX >= boardWidth) {
                ballVX = -ballVX;
            }
        }

        private void handleTopWallCollision() {
            if (ballY <= 0) {
                ballVY = -ballVY;
            }
        }

        private void handlePaddleCollision() {
            if (ballY == 8 && ballX >= paddleX - 1 && ballX <= paddleX + 1) {
                ballVY = -ballVY;
            }
        }

        private void handleBricksCollisions() {
            ballHitBrickInCurrentTick = false;
            for (int i = bricks.size() - 1; i >= 0; i--) {
                Brick brick = bricks.get(i);
                if (brick.getX() <= ballX && ballX <= brick.getX() + 1 &&
                        brick.getY() <= ballY && ballY <= brick.getY() + 1) {
                    brick.reduceDurability();
                    if (brick.getDurability() <= 0) {
                        bricks.remove(i);
                        ballHitBrickInCurrentTick = true;
                        break;
                    } else {
                        // Handle ball deflection based on collision point if needed
                        // Simple vertical reflection for now
                        ballVY = -ballVY;
                        break;
                    }
                }
            }
        }

        private void updateScore() {
            if (ballHitBrickInCurrentTick) {
                score += 100;
            }
        }

        private void checkLevelCompletion() {
            levelCleared = ballHitBrickInCurrentTick && bricks.isEmpty();
        }

        private void repositionBallAndPaddleAfterLoss() {
            paddleX = 5;  // Place paddle in the center at y=8
            ballX = 5;    // Place ball at (5, 7) with velocity (0, -1)
            ballY = 7;
            ballVX = 0;
            ballVY = -1;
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

        private static class Brick {
            private int x;
            private int y;
            private int durability;

            Brick(int x, int y, int durability) {
                this.x = x;
                this.y = y;
                this.durability = durability;
            }

            int getX() {
                return x;
            }

            int getY() {
                return y;
            }

            int getDurability() {
                return durability;
            }

            void reduceDurability() {
                this.durability -= 1;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}