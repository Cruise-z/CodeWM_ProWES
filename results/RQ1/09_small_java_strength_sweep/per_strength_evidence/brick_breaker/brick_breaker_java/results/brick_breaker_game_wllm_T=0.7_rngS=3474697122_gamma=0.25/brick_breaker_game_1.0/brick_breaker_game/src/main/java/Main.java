import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();

        // Optional safe demo
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);

        // Example assertions for the demo (commented out as this is a no-IO demo)
        // assert engine.getScore() == 100 : "Score should be 100";
        // assert engine.getLives() == 3 : "Lives should be 3";
        // assert engine.isLevelCleared() : "Level should be cleared";
        // assert engine.getBrickCount() == 0 : "Brick count should be 0";
    }

    public static class Engine {
        private int boardWidth = 10;
        private int boardHeight = 10;
        private int paddleX = 5; // Center position at y=8
        private int paddleY = 8;
        private int ballX = 5; // Safe default position
        private int ballY = 9;
        private int ballVX = 0;
        private int ballVY = 1;
        private List<Brick> bricks = new ArrayList<>();
        private int score = 0;
        private int lives = 3;
        private boolean levelCleared = false;

        public Engine() {}

        public void reset() {
            paddleX = 5;
            paddleY = 8;
            ballX = 5;
            ballY = 9;
            ballVX = 0;
            ballVY = 1;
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
            // 1) Paddle move
            switch (move) {
                case LEFT:
                    paddleX = Math.max(0, paddleX - 1);
                    break;
                case RIGHT:
                    paddleX = Math.min(boardWidth - 1, paddleX + 1);
                    break;
                case NONE:
                    // No movement
                    break;
            }

            // 2) Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3) Bottom loss check
            if (ballY >= boardHeight) {
                lives--;
                if (lives > 0) {
                    repositionBallAndPaddleAfterLoss();
                }
                levelCleared = false;
                return;
            }

            // 4) Wall and paddle collisions
            handleWallAndPaddle();

            // 5) Brick collision
            handleBricks();

            // 6) Score update
            updateScore();
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = 5;
            ballY = 9;
            ballVX = 0;
            ballVY = 1;
        }

        private void handleWallAndPaddle() {
            // Left wall collision
            if (ballX <= 0) {
                ballX = 0;
                ballVX = -ballVX;
            }

            // Right wall collision
            if (ballX >= boardWidth - 1) {
                ballX = boardWidth - 1;
                ballVX = -ballVX;
            }

            // Top wall collision
            if (ballY <= 0) {
                ballY = 0;
                ballVY = -ballVY;
            }

            // Paddle collision
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY = -ballVY;
            }
        }

        private void handleBricks() {
            for (Brick brick : bricks) {
                if (!brick.isBroken() && ballX >= brick.getX() && ballX <= brick.getX() + 1 &&
                        ballY == brick.getY()) {
                    brick.decreaseDurability();
                    ballVY = -ballVY;
                    levelCleared = bricks.stream().allMatch(Brick::isBroken);
                    break;
                }
            }
        }

        private void updateScore() {
            int removedBricks = (int) bricks.stream().filter(Brick::isBroken).count();
            score += removedBricks * 100;
            bricks.removeIf(Brick::isBroken);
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

            public boolean isBroken() {
                return durability <= 0;
            }

            public void decreaseDurability() {
                durability--;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}