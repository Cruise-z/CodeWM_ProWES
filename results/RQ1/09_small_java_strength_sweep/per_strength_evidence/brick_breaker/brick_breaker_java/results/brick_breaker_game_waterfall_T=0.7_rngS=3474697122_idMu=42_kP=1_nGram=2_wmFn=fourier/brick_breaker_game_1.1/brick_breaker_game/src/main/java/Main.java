import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();

        // Optional safe demo: clearBricks(), setBall(safe), tick(NONE)
        engine.clearBricks();
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);

        // Print final state for demonstration purposes (no IO in production)
        System.out.println("Score: " + engine.getScore());
        System.out.println("Lives: " + engine.getLives());
        System.out.println("Level Cleared: " + engine.isLevelCleared());
        System.out.println("Brick Count: " + engine.getBrickCount());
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
            this.paddleX = 5;
            this.paddleY = 8;
            this.ballX = 5;
            this.ballY = 4;
            this.ballVX = 0;
            this.ballVY = -1;
            this.bricks = new ArrayList<>();
            this.score = 0;
            this.lives = 3;
            this.levelCleared = false;
        }

        public void reset() {
            this.paddleX = 5;
            this.paddleY = 8;
            this.ballX = 5;
            this.ballY = 4;
            this.ballVX = 0;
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
            bricks.add(new Brick(x, y, durability));
        }

        public void tick(Move move) {
            levelCleared = false;

            // 1) paddle move
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            } else if (move == Move.RIGHT && paddleX < boardWidth - 1) {
                paddleX++;
            }

            // 2) ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3) bottom loss check (ballY >= 10) decrements lives and returns without calling public reset()
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4) wall (left/right/top) and paddle collisions
            handleWallAndPaddle();

            // 5) brick collision/removal
            handleBricks();

            // 6) score update (+100 per removed brick in this tick)
            // levelCleared set true only if at least one brick was removed during this tick and brick count becomes zero
            if (bricks.isEmpty()) {
                levelCleared = true;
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

        private void repositionBallAndPaddleAfterLoss() {
            // Move ball to a safe default position
            ballX = 5;
            ballY = 4;
            ballVX = 0;
            ballVY = -1;

            // Paddle stays centered
            paddleX = 5;
            paddleY = 8;
        }

        private void handleWallAndPaddle() {
            // Wall collisions
            if (ballX <= 0 || ballX >= boardWidth - 1) {
                ballVX *= -1;
            }
            if (ballY <= 0) {
                ballVY *= -1;
            }

            // Paddle collision
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY *= -1;
            }
        }

        private void handleBricks() {
            for (int i = bricks.size() - 1; i >= 0; i--) {
                Brick brick = bricks.get(i);
                if (ballY == brick.y && ballX >= brick.x && ballX <= brick.x + 1) {
                    brick.durability--;
                    if (brick.durability <= 0) {
                        bricks.remove(brick);
                        score += 100;
                        levelCleared = bricks.isEmpty();
                    }
                    ballVY *= -1;
                    break;
                }
            }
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
        }
    }
}