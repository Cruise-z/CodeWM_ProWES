import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Start a safe, no-IO demo and returns normally without exceptions
        Engine engine = new Engine();
        engine.reset();

        // Optional safe demo: clearBricks(), setBall(safe), tick(NONE)
        engine.clearBricks();
        engine.setBall(5, 4, 0, -1);
        engine.addBrick(5, 3, 1);
        engine.tick(Move.NONE);

        // Getters to ensure everything works as expected
        System.out.println("Score: " + engine.getScore());
        System.out.println("Lives: " + engine.getLives());
        System.out.println("Level Cleared: " + engine.isLevelCleared());
        System.out.println("Brick Count: " + engine.getBrickCount());
    }

    public static class Engine {
        private int boardWidth = 10;
        private int boardHeight = 10;
        private int paddleX = 4;
        private int paddleY = 8;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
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
            paddleX = 4;
            ballX = 4;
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
            levelCleared = false;

            // 1) Paddle move
            switch (move) {
                case LEFT:
                    if (paddleX > 0) paddleX--;
                    break;
                case RIGHT:
                    if (paddleX < boardWidth - 2) paddleX++;
                    break;
                case NONE:
                    // No movement
                    break;
            }

            // 2) Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3) Bottom loss check (ballY >= 10) decrements lives and returns without calling public reset(),
            // only private repositioning
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4) Wall (left/right/top) and paddle collisions
            handleWallAndPaddle();

            // 5) Brick collision/removal
            handleBricks();

            // 6) Score update (+100 per removed brick in this tick)
            if (!levelCleared) {
                levelCleared = bricks.isEmpty();
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = 4;
            ballY = 7;
            ballVX = 0;
            ballVY = -1;
            paddleX = 4;
            paddleY = 8;
        }

        private void handleWallAndPaddle() {
            // Top wall collision
            if (ballY <= 0) {
                ballVY *= -1;
            }

            // Left wall collision
            if (ballX <= 0) {
                ballVX *= -1;
            }

            // Right wall collision
            if (ballX >= boardWidth - 1) {
                ballVX *= -1;
            }

            // Paddle collision
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY *= -1;
            }
        }

        private void handleBricks() {
            for (Brick brick : new ArrayList<>(bricks)) {
                if (ballY == brick.y - 1 && ballX >= brick.x && ballX <= brick.x + 1) {
                    // Collision from top
                    ballVY *= -1;
                    removeBrick(brick);
                } else if (ballY == brick.y + 1 && ballX >= brick.x && ballX <= brick.x + 1) {
                    // Collision from bottom
                    ballVY *= -1;
                    removeBrick(brick);
                } else if (ballX == brick.x - 1 && ballY >= brick.y && ballY <= brick.y) {
                    // Collision from left
                    ballVX *= -1;
                    removeBrick(brick);
                } else if (ballX == brick.x + 2 && ballY >= brick.y && ballY <= brick.y) {
                    // Collision from right
                    ballVX *= -1;
                    removeBrick(brick);
                }
            }
        }

        private void removeBrick(Brick brick) {
            bricks.remove(brick);
            score += 100;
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

        private static class Brick {
            int x;
            int y;
            int durability;

            Brick(int x, int y, int durability) {
                this.x = x;
                this.y = y;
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