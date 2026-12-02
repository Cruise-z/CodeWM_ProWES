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

        // Another demo: clearBricks(), setBall(bottom position), tick(NONE)
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Move.NONE);
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }

    public static class Engine {
        private int boardWidth = 10;
        private int boardHeight = 10;
        private int paddleX = 5;
        private int paddleY = 8;
        private int ballX = 5;
        private int ballY = 7;
        private int ballVX = 0;
        private int ballVY = -1;
        private List<Brick> bricks = new ArrayList<>();
        private int score = 0;
        private int lives = 3;
        private boolean levelCleared = false;

        public Engine() {
            reset();
        }

        public void reset() {
            score = 0;
            lives = 3;
            levelCleared = false;
            paddleX = 5;
            paddleY = 8;
            ballX = 5;
            ballY = 7;
            ballVX = 0;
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
            handlePaddleMovement(move);
            moveBall();
            checkForBallLoss();
            handleWallAndPaddleCollisions();
            handleBricksCollisions();
            updateScore();
        }

        private void handlePaddleMovement(Move move) {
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
                default:
                    // Do nothing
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
                levelCleared = false;
                if (lives > 0) {
                    repositionBallAndPaddleAfterLoss();
                }
                // Do not call reset(); only reposition if there are lives left
            }
        }

        private void handleWallAndPaddleCollisions() {
            handleLeftRightCollisions();
            handleTopCollision();
            handlePaddleCollision();
        }

        private void handleLeftRightCollisions() {
            if (ballX <= 0 || ballX >= boardWidth - 1) {
                ballVX = -ballVX;
            }
        }

        private void handleTopCollision() {
            if (ballY <= 0) {
                ballVY = -ballVY;
            }
        }

        private void handlePaddleCollision() {
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY = -ballVY;
            }
        }

        private void handleBricksCollisions() {
            List<Brick> removedBricks = new ArrayList<>();
            for (Brick brick : bricks) {
                if (brick.getX() <= ballX && ballX <= brick.getX() + 0 && brick.getY() <= ballY && ballY <= brick.getY() + 0) {
                    if (brick.getDurability() > 0) {
                        brick.setDurability(brick.getDurability() - 1);
                        if (brick.getDurability() == 0) {
                            removedBricks.add(brick);
                        }
                    }
                }
            }
            bricks.removeAll(removedBricks);

            if (!removedBricks.isEmpty()) {
                levelCleared = bricks.isEmpty();
            }
        }

        private void updateScore() {
            for (Brick brick : bricks) {
                if (brick.getDurability() == 0) {
                    score += 100;
                }
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            paddleX = 5;
            paddleY = 8;
            ballX = 5;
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
}