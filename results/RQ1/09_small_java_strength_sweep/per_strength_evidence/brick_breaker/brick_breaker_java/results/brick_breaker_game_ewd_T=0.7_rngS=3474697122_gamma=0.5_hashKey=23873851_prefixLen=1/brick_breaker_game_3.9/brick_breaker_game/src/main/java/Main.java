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
            this.paddleX = 5; // Initial paddle position at middle
            this.paddleY = 8; // Fixed y-coordinate for the paddle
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
            checkBottomLoss();
            if (lives > 0) {
                handleWallCollisions();
                handlePaddleCollisions();
                handleBricksCollisions();
            }
        }

        public int getScore() {
            return score;
        }

        public int getLives() {
            return lives;
        }

        public boolean isLevelCleared() {
            return levelCleared && bricks.isEmpty();
        }

        public int getBrickCount() {
            return bricks.size();
        }

        private void movePaddle(Move move) {
            switch (move) {
                case LEFT:
                    if (paddleX > 0) {
                        paddleX -= 1;
                    }
                    break;
                case RIGHT:
                    if (paddleX < boardWidth - 2) {
                        paddleX += 1;
                    }
                    break;
                case NONE:
                    // Do nothing
                    break;
            }
        }

        private void moveBall() {
            this.ballX += this.ballVX;
            this.ballY += this.ballVY;
        }

        private void checkBottomLoss() {
            if (this.ballY >= boardHeight) {
                lives -= 1;
                repositionBallAndPaddleAfterLoss();
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            this.ballX = boardWidth / 2 - 1;
            this.ballY = boardHeight - 3;
            this.ballVX = -1;
            this.ballVY = -1;
        }

        private void handleWallCollisions() {
            if (this.ballX <= 0 || this.ballX >= boardWidth - 1) {
                this.ballVX = -this.ballVX;
            }

            if (this.ballY <= 0) {
                this.ballVY = -this.ballVY;
            }
        }

        private void handlePaddleCollisions() {
            if (this.ballY == paddleY && this.ballX >= paddleX && this.ballX <= paddleX + 2) {
                this.ballVY = -this.ballVY;
            }
        }

        private void handleBricksCollisions() {
            List<Brick> bricksToRemove = new ArrayList<>();

            for (Brick brick : bricks) {
                int brickX = brick.getX();
                int brickY = brick.getY();

                if (this.ballY == brickY && this.ballX >= brickX && this.ballX <= brickX + 2) {
                    brick.setDurability(brick.getDurability() - 1);
                    if (brick.getDurability() <= 0) {
                        bricksToRemove.add(brick);
                        score += 100;
                    }
                    this.ballVY = -this.ballVY;
                    levelCleared = true;
                    break;
                }
            }

            this.bricks.removeAll(bricksToRemove);
            if (bricks.isEmpty() && levelCleared) {
                levelCleared = true;
            } else {
                levelCleared = false;
            }
        }

        private final int boardWidth;
        private final int boardHeight;
        private int paddleX;
        private final int paddleY;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private final List<Brick> bricks;
        private int score;
        private int lives;
        private boolean levelCleared;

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

        public enum Move {
            LEFT,
            RIGHT,
            NONE
        }
    }

    public enum Move {
        LEFT,
        RIGHT,
        NONE
    }
}