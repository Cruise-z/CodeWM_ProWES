import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        
        // Optional safe demo: clearBricks(), setBall(safe), tick(NONE)
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);

        // Getters for demonstration purposes
        int score = engine.getScore();
        int lives = engine.getLives();
        boolean levelCleared = engine.isLevelCleared();
        int brickCount = engine.getBrickCount();

        // Normally, we would assert these in a test, here just printing for demonstration
        System.out.println("Score: " + score + ", Lives: " + lives + ", LevelCleared: " + levelCleared + ", Brick Count: " + brickCount);
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private int paddleX;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private int score;
        private int lives;
        private boolean levelCleared;
        private List<Brick> bricks;

        public Engine() {
            reset();
        }

        public void reset() {
            paddleX = 5;
            score = 0;
            lives = 3;
            levelCleared = false;
            bricks = new ArrayList<>();
            setBall(5, 7, 0, -1); // Safe default starting position for the ball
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
            checkForLoss();
            handleWallAndPaddleCollisions();
            handleBricks();
            updateScore();
        }

        private void movePaddle(Move move) {
            switch (move) {
                case LEFT:
                    if (paddleX > 0) {
                        paddleX--;
                    }
                    break;
                case RIGHT:
                    if (paddleX < BOARD_WIDTH - 1) {
                        paddleX++;
                    }
                    break;
                case NONE:
                default:
                    // Do nothing
                    break;
            }
        }

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private void checkForLoss() {
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                if (lives > 0) {
                    repositionBallAndPaddleAfterLoss();
                }
                levelCleared = false;
            }
        }

        private void handleWallAndPaddleCollisions() {
            handleHorizontalWalls();
            handleVerticalWalls();
            handlePaddleCollision();
        }

        private void handleHorizontalWalls() {
            if (ballY <= 0) {
                ballVY = -ballVY;
            }
        }

        private void handleVerticalWalls() {
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX = -ballVX;
            }
        }

        private void handlePaddleCollision() {
            if (ballY == BOARD_HEIGHT - 2 && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY = -ballVY;
            }
        }

        private void handleBricks() {
            Brick brickToRemove = null;
            for (Brick brick : bricks) {
                if (brick.getX() == ballX && brick.getY() == ballY) {
                    if (brick.getDurability() > 0) {
                        brick.setDurability(brick.getDurability() - 1);
                        if (brick.getDurability() == 0) {
                            brickToRemove = brick;
                        }
                    }
                    ballVY = -ballVY;
                    break;
                }
            }
            if (brickToRemove != null) {
                bricks.remove(brickToRemove);
            }
        }

        private void updateScore() {
            if (!bricks.isEmpty()) {
                int previousCount = bricks.size();
                handleBricks();
                int currentCount = bricks.size();
                if (previousCount > currentCount) {
                    score += 100 * (previousCount - currentCount);
                }
                levelCleared = (currentCount == 0);
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            setBall(5, 7, 0, -1);
            paddleX = 5;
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
        }
    }

    public enum Move {
        LEFT,
        RIGHT,
        NONE
    }
}