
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
            ballX = BOARD_WIDTH / 2 - 1;   // Ball is centered at the start above the paddle
            ballY = PADDLE_Y - 1;          // Ball is directly above the paddle
            ballVX = -1;                  // Example starting velocity, adjust as needed
            ballVY = -1;                  // Example starting velocity, adjust as needed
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
            }
            if (move == Move.RIGHT && paddleX < BOARD_WIDTH - 2) {
                paddleX++;
            }

            // 2. Ball movement
            ballX += ballVX;
            ballY += ballVY;

            // 3. Bottom boundary crossing detection
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4. Wall collision handling (left/right/top walls and paddle)
            if (ballY <= 0) {
                ballVY *= -1;  // Top wall reflection
            }
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX *= -1;  // Left/Right wall reflection
            }
            if (ballY + 1 == PADDLE_Y && ballX >= paddleX && ballX < paddleX + 2) {
                ballVY *= -1;  // Paddle reflection
            }

            // 5. Brick collision handling (removal and score updates)
            Iterator<Brick> it = bricks.iterator();
            int removedBricks = 0;
            while (it.hasNext()) {
                Brick brick = it.next();
                if (brick.collidesWith(ballX, ballY)) {
                    brick.decreaseDurability();
                    score += 100;
                    if (brick.isDestroyed()) {
                        it.remove();
                        removedBricks++;
                    }
                }
            }
            if (removedBricks > 0 && bricks.isEmpty()) {
                levelCleared = true;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball directly above the paddle
            ballX = paddleX;
            ballY = PADDLE_Y - 1;
            // Example reposition, adjust as needed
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
                this.durability = durability;
            }

            private void decreaseDurability() {
                durability--;
            }

            private boolean collidesWith(int ballX, int ballY) {
                return ballX >= x - 1 && ballX <= x &&
                       ballY == y;
            }

            private boolean isDestroyed() {
                return durability <= 0;
            }
        }
    }

    public static void main(String[] args) {
        // Safe no-IO demo
        Engine engine = new Engine();
        engine.reset();

        // Example safe demo: clear bricks, add a single brick, place the ball, perform a tick
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);
        System.out.println("Score: " + engine.getScore()); // Expected score 100 if level was cleared
    }
}