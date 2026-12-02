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

        // Main returns normally without any IO
    }

    public static class Engine {
        private int boardWidth = 10;
        private int boardHeight = 10;
        private int paddleX = 5;  // Paddle x-coordinate, initially at center
        private int paddleY = 8;  // Paddle y-coordinate, always at 8
        private int ballX = 0;
        private int ballY = 0;
        private int ballVX = 0;
        private int ballVY = 0;
        private List<Brick> bricks = new ArrayList<>();
        private int score = 0;
        private int lives = 3;
        private boolean levelCleared = false;

        public Engine() {
            reset();
        }

        public void reset() {
            paddleX = 5;
            paddleY = 8;
            ballX = 0;
            ballY = 0;
            ballVX = 0;
            ballVY = 0;
            bricks.clear();
            score = 0;
            lives = 3;
            levelCleared = false;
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
            handleBricksCollisions();
            updateScore();
        }

        private void movePaddle(Move move) {
            switch (move) {
                case LEFT:
                    if (paddleX > 0) paddleX--;
                    break;
                case RIGHT:
                    if (paddleX < boardWidth - 1) paddleX++;
                    break;
                case NONE:
                    // Do nothing
                    break;
            }
        }

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private void checkForLoss() {
            if (ballY >= boardHeight) {
                lives--;
                if (lives > 0) {
                    repositionBallAndPaddleAfterLoss();
                }
                // Do not call public reset() from this branch
                levelCleared = false;
            }
        }

        private void handleWallAndPaddleCollisions() {
            // Left wall collision
            if (ballX <= 0) {
                ballX = 0;
                ballVX *= -1;
            }
            // Right wall collision
            if (ballX >= boardWidth - 1) {
                ballX = boardWidth - 1;
                ballVX *= -1;
            }
            // Top wall collision
            if (ballY <= 0) {
                ballY = 0;
                ballVY *= -1;
            }
            // Paddle collision
            if (ballY == 7 && ballX >= paddleX && ballX <= paddleX + 2) {
                ballVY *= -1;
            }
        }

        private void handleBricksCollisions() {
            Brick brickToRemove = null;
            for (Brick brick : bricks) {
                if (brick.getX() == ballX && brick.getY() == ballY) {
                    if (brick.getDurability() > 0) {
                        brick.setDurability(brick.getDurability() - 1);
                        if (brick.getDurability() == 0) {
                            brickToRemove = brick;
                        }
                    }
                    ballVY *= -1;
                    break;
                }
            }
            if (brickToRemove != null) {
                bricks.remove(brickToRemove);
            }
        }

        private void updateScore() {
            if (levelCleared) {
                levelCleared = false;
            }
            if (brickToRemove != null) {
                score += 100;
            }
            if (getBrickCount() == 0) {
                levelCleared = true;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            paddleX = 5;
            paddleY = 8;
            setBall(5, 4, 0, -1);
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
        LEFT, RIGHT, NONE
    }
}