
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
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX *= -1;  // Reverse horizontal direction on hitting side walls
            }
            if (ballY <= 0) {
                ballVY *= -1;  // Reverse vertical direction on hitting top wall
            }

            // Paddle collision handling
            if (ballY + 1 == PADDLE_Y &&
                    ballX >= paddleX &&
                    ballX <= paddleX + 1) {
                ballVY *= -1;  // Reverse vertical direction on hitting paddle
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

            // 6. Level completion check and score updates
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
            // Level is not cleared after losing a life
            levelCleared = false;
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

            boolean collidesWith(int ballX, int ballY) {
                return ballX >= x &&
                        ballX <= x + 1 &&
                        ballY >= y &&
                        ballY <= y + 1;
            }
        }
    }

    public static void main(String[] args) {
        // Safe no-IO demo
        Engine engine = new Engine();

        // Example: Clear all previous state and set a specific scenario
        engine.reset();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);

        // Perform one tick with no paddle movement to simulate the ball hitting the brick
        engine.tick(Move.NONE);
        assert engine.getScore() == 100 : "Score should be 100 after hitting one brick";
        assert engine.getLives() == 3 : "Lives should stay 3";
        assert engine.isLevelCleared() == true : "Level should be cleared after removing all bricks";

        engine.reset();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 9, 0, 1);

        // Perform one tick with no paddle movement to simulate the ball crossing the bottom boundary
        engine.tick(Move.NONE);
        assert engine.getScore() == 0 : "Score should stay 0 after ball crossing bottom";
        assert engine.getLives() == 2 : "Lives should be decremented to 2";
        assert engine.isLevelCleared() == false : "Level should not be cleared after ball crossing bottom";
        
        System.out.println("Safe demo completed successfully.");
    }
}