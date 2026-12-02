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

        // Getters for demonstration (not required by contract)
        engine.getScore();
        engine.getLives();
        engine.isLevelCleared();
        engine.getBrickCount();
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
            boardWidth = 10;
            boardHeight = 10;
            paddleX = 5; // Center position
            paddleY = 8;
            ballX = 5;
            ballY = 5;
            ballVX = 0;
            ballVY = 0;
            bricks = new ArrayList<>();
            score = 0;
            lives = 3;
            levelCleared = false;
        }

        public void reset() {
            paddleX = 5;
            paddleY = 8;
            ballX = 5;
            ballY = 5;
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
            levelCleared = false;
            movePaddle(move);
            moveBall();
            handleBottomLoss();
            handleWallAndPaddle();
            handleBricks();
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

        private void handleBottomLoss() {
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
            }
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
            Brick brickToRemove = null;
            for (Brick brick : bricks) {
                if (brick.getX() == ballX && brick.getY() == ballY) {
                    brick.decDurability();
                    score += 100;
                    if (brick.getDurability() == 0) {
                        brickToRemove = brick;
                    }
                    break;
                }
            }
            if (brickToRemove != null) {
                bricks.remove(brickToRemove);
            }
            if (bricks.isEmpty()) {
                levelCleared = true;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = 5;
            ballY = 5;
            ballVX = 0;
            ballVY = 0;
            paddleX = 5;
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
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

        public void decDurability() {
            durability = Math.max(durability - 1, 0);
        }
    }
}