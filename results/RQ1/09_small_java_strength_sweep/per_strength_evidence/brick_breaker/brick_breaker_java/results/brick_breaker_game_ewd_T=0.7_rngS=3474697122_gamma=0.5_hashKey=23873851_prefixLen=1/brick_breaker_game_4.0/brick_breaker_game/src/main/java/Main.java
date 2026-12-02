import java.util.ArrayList;
import java.util.List;

class Main {
    public static void main(String[] args) {
        // Safe, no-IO demo
        Engine engine = new Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);
    }

    public static class Engine {
        public Engine() {
            this.boardWidth = 10;
            this.boardHeight = 10;
            this.paddleX = 0;
            this.paddleY = 8;
            this.ballX = 0;
            this.ballY = 0;
            this.ballVX = 0;
            this.ballVY = 0;
            this.bricks = new ArrayList<>();
            this.score = 0;
            this.lives = 3;
            this.levelCleared = false;
        }

        public void reset() {
            this.paddleX = boardWidth / 2 - 1;
            this.paddleY = boardHeight - 2;
            this.ballX = boardWidth / 2 - 1;
            this.ballY = boardHeight - 3;
            this.ballVX = -1;
            this.ballVY = -1;
            this.bricks.clear();
            this.score = 0;
            this.lives = 3;
            this.levelCleared = false;
        }

        public void setBall(int x, int y, int vx, int vy) {
            this.ballX = x;
            this.ballY = y;
            this.ballVX = vx;
            this.ballVY = vy;
        }

        public void clearBricks() {
            this.bricks.clear();
        }

        public void addBrick(int x, int y, int durability) {
            this.bricks.add(new Brick(x, y, durability));
        }

        public void tick(Move move) {
            movePaddle(move);
            moveBall();
            checkBottomCrossing();
            if (lives > 0) {
                handleWallCollisions();
                handlePaddleCollisions();
                handleBricksCollisions();
                updateScoreAndLevelCleared();
            }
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

        private void movePaddle(Move move) {
            if (move == Move.LEFT && paddleX > 0) {
                paddleX -= 1;
            } else if (move == Move.RIGHT && paddleX < boardWidth - 2) {
                paddleX += 1;
            }
        }

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private void checkBottomCrossing() {
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return; // Do not proceed further if the ball crosses the bottom boundary
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            this.ballX = boardWidth / 2 - 1;
            this.ballY = boardHeight - 3;
            this.ballVX = -1;
            this.ballVY = -1;
        }

        private void handleWallCollisions() {
            if (ballX <= 0 || ballX >= boardWidth - 1) {
                ballVX = -ballVX;
            }
            if (ballY <= 0) {
                ballVY = -ballVY;
            }
        }

        private void handlePaddleCollisions() {
            if (ballY == paddleY && ballX >= paddleX && ballX < paddleX + 2) {
                ballVY = -ballVY;
            }
        }

        private void handleBricksCollisions() {
            List<Brick> bricksToRemove = new ArrayList<>();
            levelCleared = true;
            for (Brick brick : bricks) {
                if (brick.getX() <= ballX && ballX < brick.getX() + 2
                        && brick.getY() <= ballY && ballY < brick.getY() + 2) {
                    brick.reduceDurability();
                    if (brick.isDestroyed()) {
                        bricksToRemove.add(brick);
                    } else {
                        ballVY = -ballVY;
                    }
                    levelCleared = false; // Reset levelCleared flag if a brick is hit but not destroyed
                }
            }
            this.bricks.removeAll(bricksToRemove);
            if (bricks.isEmpty() && levelCleared) {
                levelCleared = true;
            }
        }

        private void updateScoreAndLevelCleared() {
            if (levelCleared) {
                this.score += 100;
            }
        }

        private final int boardWidth;
        private final int boardHeight;
        private int paddleX;
        private int paddleY;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private final List<Brick> bricks;
        private int score;
        private int lives;
        private boolean levelCleared;

        static class Brick {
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

            public void reduceDurability() {
                this.durability--;
            }

            public boolean isDestroyed() {
                return durability <= 0;
            }

            private final int x;
            private final int y;
            private int durability;
        }

        public enum Move {
            LEFT,
            RIGHT,
            NONE
        }
    }
}