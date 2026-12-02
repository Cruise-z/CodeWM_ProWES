
public class Main {

    public enum Move { LEFT, RIGHT, NONE }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;

        private int paddleX;
        private static final int PADDLE_Y = 8;

        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;

        private final List<Brick> bricks;
        private int score;
        private int lives;
        private boolean levelCleared;

        public Engine() {
            bricks = new ArrayList<>();
            reset();
        }

        public void reset() {
            paddleX = BOARD_WIDTH / 2 - 1; // Paddle is centered at the start
            ballX = BOARD_WIDTH / 2 - 1;   // Ball is centered at the start
            ballY = PADDLE_Y - 1;          // Ball is above the paddle
            ballVX = 1;                    // Initial horizontal velocity
            ballVY = -1;                   // Initial vertical velocity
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
            // 1. Paddle movement
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            } else if (move == Move.RIGHT && paddleX < BOARD_WIDTH - 1) {
                paddleX++;
            }

            // 2. Ball movement
            ballX += ballVX;
            ballY += ballVY;

            // 3. Bottom boundary crossing
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4. Wall collisions
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX *= -1;  // Reverse horizontal direction on hitting left/right walls
            }
            if (ballY <= 0) {
                ballVY *= -1;  // Reverse vertical direction on hitting top wall
            }
            if (ballY == PADDLE_Y && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY *= -1;  // Reverse vertical direction on hitting paddle
            }

            // 5. Brick collision handling
            Iterator<Brick> iterator = bricks.iterator();
            int removedBricks = 0;
            while (iterator.hasNext()) {
                Brick brick = iterator.next();
                if (brick.getX() == ballX && brick.getY() == ballY && brick.isDestroyed()) {
                    score += 100;
                    iterator.remove();
                    removedBricks++;
                }
            }
            if (removedBricks > 0 && bricks.isEmpty()) {
                levelCleared = true;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            if (lives > 0) {
                paddleX = BOARD_WIDTH / 2 - 1;  // Reposition paddle to center
                ballX = paddleX;
                ballY = PADDLE_Y - 1;             // Reposition ball above the paddle
                ballVY = -1;                      // Reset vertical velocity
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
            private final int x;
            private final int y;
            private int durability;

            private Brick(int x, int y, int durability) {
                this.x = x;
                this.y = y;
                this.durability = Math.max(durability, 0);
            }

            private int getX() {
                return x;
            }

            private int getY() {
                return y;
            }

            private boolean isDestroyed() {
                durability--;
                return durability < 0;
            }
        }
    }

    public static void main(String[] args) {
        Engine engine = new Engine();

        // Safe demo: clear bricks, add one brick, set ball, perform a tick
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);

        // Print results for demo purposes
        System.out.println("Score: " + engine.getScore());
        System.out.println("Lives: " + engine.getLives());
        System.out.println("Is level cleared? " + engine.isLevelCleared());
        System.out.println("Bricks remaining: " + engine.getBrickCount());
    }
}