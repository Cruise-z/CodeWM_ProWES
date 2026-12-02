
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

            // 3. Bottom boundary crossing (lives handling)
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4. Wall collision handling (left/right/top walls)
            if (ballY <= 0) {
                ballVY *= -1;  // Top wall reflection
            }
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX *= -1;  // Left and right wall reflections
            }

            // Paddle collision handling
            if (ballY == PADDLE_Y &&
                    paddleX <= ballX &&
                    paddleX + 2 >= ballX &&
                    ballVY > 0) {
                ballVY *= -1;  // Bounce the ball off the paddle
            }

            // 5. Brick collision handling
            Iterator<Brick> it = bricks.iterator();
            boolean brickRemovedInThisTick = false;
            while (it.hasNext()) {
                Brick brick = it.next();
                if (brick.collidesWith(ballX, ballY)) {
                    brick.durability--;
                    score += 100;
                    brickRemovedInThisTick = true;
                    if (brick.durability <= 0) {
                        it.remove();
                    }
                }
            }

            // Level completion check
            if (brickRemovedInThisTick && bricks.isEmpty()) {
                levelCleared = true;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball directly above the paddle
            ballX = paddleX;
            ballY = PADDLE_Y - 1;
            // Example velocities, adjust as needed
            ballVX = -1;
            ballVY = -1;
            // Note: Lives, score, levelCleared are modified in the calling tick() function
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

            boolean collidesWith(int bx, int by) {
                return bx == x && by == y;
            }
        }
    }

    public static void main(String[] args) {
        // Safe demo: reset engine, add brick, set ball, perform a tick
        Engine engine = new Engine();
        engine.reset();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);
        // At the end, engine should have score=100, lives=3, levelCleared=true, brickCount=0.
        System.out.println(engine.getScore()); // For demonstration purposes
    }
}