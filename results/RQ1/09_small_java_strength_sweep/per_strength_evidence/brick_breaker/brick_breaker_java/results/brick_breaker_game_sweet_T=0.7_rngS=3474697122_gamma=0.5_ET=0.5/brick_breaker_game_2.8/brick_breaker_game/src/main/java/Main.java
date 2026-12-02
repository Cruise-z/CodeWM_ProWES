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

        // Example of getting state
        System.out.println("Score: " + engine.getScore());
        System.out.println("Lives: " + engine.getLives());
        System.out.println("Brick Count: " + engine.getBrickCount());
        System.out.println("Level Cleared: " + engine.isLevelCleared());
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int INITIAL_LIVES = 3;

        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private int paddleX;
        private int score;
        private int lives;
        private boolean levelCleared;
        private List<Brick> bricks;

        public Engine() {
            reset();
        }

        public void reset() {
            ballX = 5;
            ballY = 4;
            ballVX = 0;
            ballVY = 0;
            paddleX = 4;
            score = 0;
            lives = INITIAL_LIVES;
            levelCleared = false;
            bricks = new ArrayList<>();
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

            // 1) Move paddle
            switch (move) {
                case LEFT:
                    if (paddleX > 0) paddleX--;
                    break;
                case RIGHT:
                    if (paddleX < BOARD_WIDTH - 1) paddleX++;
                    break;
                case NONE:
                    // No movement
                    break;
            }

            // 2) Move ball
            ballX += ballVX;
            ballY += ballVY;

            // 3) Check for bottom loss
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                if (lives > 0) {
                    repositionBallAndPaddleAfterLoss();
                }
                return;
            }

            // 4) Handle wall and paddle collisions
            handleWallCollisions();
            handlePaddleCollision();

            // 5) Handle brick collisions
            int removedBricks = handleBrickCollisions();

            // 6) Update score and check level cleared
            score += removedBricks * 100;
            if (removedBricks > 0 && bricks.isEmpty()) {
                levelCleared = true;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = 5;
            ballY = 4;
            ballVX = 0;
            ballVY = 0;
            paddleX = 4;
        }

        private void handleWallCollisions() {
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX *= -1;
            }
            if (ballY <= 0) {
                ballVY *= -1;
            }
        }

        private void handlePaddleCollision() {
            if (ballY == PADDLE_Y && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY *= -1;
            }
        }

        private int handleBrickCollisions() {
            int removedBricks = 0;
            for (Brick brick : new ArrayList<>(bricks)) {
                if (brick.getX() == ballX && brick.getY() == ballY) {
                    brick.decDurability();
                    if (brick.getDurability() <= 0) {
                        bricks.remove(brick);
                        removedBricks++;
                    }
                }
            }
            return removedBricks;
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

            public void decDurability() {
                this.durability--;
            }
        }
    }

    public enum Move {
        LEFT,
        RIGHT,
        NONE
    }
}