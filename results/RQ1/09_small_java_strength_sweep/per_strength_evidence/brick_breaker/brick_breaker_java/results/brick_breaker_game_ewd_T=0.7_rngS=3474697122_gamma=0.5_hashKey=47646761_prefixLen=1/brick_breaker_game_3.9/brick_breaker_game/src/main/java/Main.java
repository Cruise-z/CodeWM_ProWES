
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
            if (ballY == PADDLE_Y && ballX >= paddleX - 1 && ballX <= paddleX + 1) {
                ballVY *= -1;  // Reverse vertical direction on hitting paddle
            }

            // 5. Brick collisions
            Iterator<Brick> iterator = bricks.iterator();
            boolean brickRemoved = false;
            while (iterator.hasNext()) {
                Brick brick = iterator.next();
                if (brick.getX() == ballX && brick.getY() == ballY && brick.getDurability() > 0) {
                    brick.setDurability(brick.getDurability() - 1);
                    brickRemoved = true;
                    score += 100;

                    if (brick.getDurability() == 0) {
                        iterator.remove();
                    }
                }
            }

            // 6. Level completion
            if (brickRemoved && bricks.isEmpty()) {
                levelCleared = true;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball directly above the paddle
            ballX = paddleX;
            ballY = PADDLE_Y - 1;
            // Reset velocity
            ballVX = 1;
            ballVY = -1;
            // Ensure levelCleared remains false until bricks are removed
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
            private final int x;
            private final int y;
            private int durability;

            Brick(int x, int y, int durability) {
                this.x = x;
                this.y = y;
                this.durability = durability;
            }

            int getX() {
                return x;
            }

            int getY() {
                return y;
            }

            int getDurability() {
                return durability;
            }

            void setDurability(int durability) {
                this.durability = durability;
            }
        }
    }

    public static void main(String[] args) {
        // Safe no-IO demo: initialize a game with one brick, drop the ball, then run the engine
        Engine engine = new Engine();

        engine.reset();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);
        System.out.println("Score: " + engine.getScore()); // Should be 100
        System.out.println("Lives: " + engine.getLives()); // Should be 3
        System.out.println("Bricks: " + engine.getBrickCount()); // Should be 0
        System.out.println("Level Cleared: " + engine.isLevelCleared()); // Should be true
    }
}