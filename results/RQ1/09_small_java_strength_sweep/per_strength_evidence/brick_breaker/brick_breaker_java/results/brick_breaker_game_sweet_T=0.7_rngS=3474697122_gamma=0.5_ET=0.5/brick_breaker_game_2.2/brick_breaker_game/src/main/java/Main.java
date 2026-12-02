import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Start a safe, no-IO demo and return normally without exceptions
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
        private int paddleX = 5; // Center of the board
        private int paddleY = 8;
        private int ballX = 5;
        private int ballY = 4;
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
            paddleX = boardWidth / 2; // Center of the board
            paddleY = boardHeight - 2;
            ballX = boardWidth / 2;
            ballY = boardHeight - 3;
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
                    if (paddleX < boardWidth - 1) paddleX++;
                    break;
                case NONE:
                    // No movement
                    break;
            }

            // 2) Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3) Bottom loss check (ballY >= 10) decrements lives and returns without calling public reset()
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4) Wall (left/right/top) and paddle collisions
            handleWallAndPaddle();

            // 5) Brick collision/removal
            boolean brickRemoved = handleBricks();

            // 6) Score update (+100 per removed brick in this tick)
            if (brickRemoved) {
                score += 100;
                if (bricks.isEmpty()) {
                    levelCleared = true;
                }
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = boardWidth / 2;
            ballY = boardHeight - 3;
            ballVX = 0;
            ballVY = -1;
            paddleX = boardWidth / 2;
            paddleY = boardHeight - 2;
        }

        private void handleWallAndPaddle() {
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
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballY = paddleY - 1;
                ballVY *= -1;
            }
        }

        private boolean handleBricks() {
            boolean brickRemoved = false;
            for (Brick brick : new ArrayList<>(bricks)) {
                if (brick.getX() == ballX && brick.getY() == ballY) {
                    if (brick.reduceDurability()) {
                        bricks.remove(brick);
                        brickRemoved = true;
                    }
                }
            }
            return brickRemoved;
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

            public boolean reduceDurability() {
                durability--;
                return durability <= 0;
            }
        }
    }

    public enum Move {
        LEFT,
        RIGHT,
        NONE
    }
}