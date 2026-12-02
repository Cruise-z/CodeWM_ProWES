import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Start a safe, no-IO demo and return normally without exceptions
        Engine engine = new Engine();
        engine.reset();

        // Optional safe demo: clearBricks(), setBall(safe), tick(NONE)
        engine.clearBricks();
        engine.setBall(5, 5, 1, -1);
        engine.tick(Move.NONE);

        // Getters for demonstration (no actual assertions or prints in demo)
        engine.getScore();
        engine.getLives();
        engine.isLevelCleared();
        engine.getBrickCount();
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }

    public static class Engine {
        private int boardWidth;
        private int boardHeight;
        private int paddleX;
        private int paddleY;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private List<Brick> bricks;
        private int score;
        private int lives;
        private boolean levelCleared;

        public Engine() {
            this.boardWidth = 10;
            this.boardHeight = 10;
            this.paddleY = 8;
            this.bricks = new ArrayList<>();
            reset();
        }

        public void reset() {
            this.paddleX = 5; // Center position
            this.ballX = 5;
            this.ballY = 5;
            this.ballVX = 1;
            this.ballVY = -1;
            this.score = 0;
            this.lives = 3;
            this.levelCleared = false;
            this.bricks.clear();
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
            bricks.add(new Brick(x, y, durability));
        }

        public void tick(Move move) {
            levelCleared = false;
            movePaddle(move);
            moveBall();
            if (checkBottomLoss()) return;
            handleCollisions();
        }

        private void movePaddle(Move move) {
            switch (move) {
                case LEFT:
                    paddleX = Math.max(paddleX - 1, 0);
                    break;
                case RIGHT:
                    paddleX = Math.min(paddleX + 1, boardWidth - 1);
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

        private boolean checkBottomLoss() {
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return true;
            }
            return false;
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = 5;
            ballY = 5;
            ballVX = 1;
            ballVY = -1;
            paddleX = 5;
        }

        private void handleCollisions() {
            handleWallAndPaddle();
            handleBricks();
        }

        private void handleWallAndPaddle() {
            if (ballX <= 0 || ballX >= boardWidth - 1) {
                ballVX = -ballVX;
            }
            if (ballY <= 0) {
                ballVY = -ballVY;
            }
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY = -ballVY;
            }
        }

        private void handleBricks() {
            for (int i = bricks.size() - 1; i >= 0; i--) {
                Brick brick = bricks.get(i);
                if (ballX >= brick.getX() && ballX <= brick.getX() + 1 &&
                    ballY >= brick.getY() && ballY <= brick.getY() + 1) {
                    brick.decrementDurability();
                    if (brick.getDurability() == 0) {
                        bricks.remove(brick);
                        score += 100;
                        levelCleared = bricks.isEmpty();
                        ballVY = -ballVY;
                    }
                    break;
                }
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

            public void decrementDurability() {
                this.durability--;
            }
        }
    }
}