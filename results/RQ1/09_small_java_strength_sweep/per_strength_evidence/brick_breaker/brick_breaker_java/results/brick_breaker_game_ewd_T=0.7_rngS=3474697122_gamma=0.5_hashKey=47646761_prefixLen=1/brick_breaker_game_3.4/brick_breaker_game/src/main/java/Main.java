
public class Main {

    public static void main(String[] args) {
        // Safe, no-IO demo
        Engine engine = new Engine();
        engine.reset();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);
        System.out.println("Score: " + engine.getScore()); // Should print Score: 100
        System.out.println("Lives: " + engine.getLives()); // Should print Lives: 3
        System.out.println("Is Level Cleared: " + engine.isLevelCleared()); // Should print Is Level Cleared: true
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }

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
            paddleX = 5;
            ballX = 5;
            ballY = 6;
            ballVX = 1;
            ballVY = -1;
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
            // 1. Paddle move
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            } else if (move == Move.RIGHT && paddleX < BOARD_WIDTH - 1) {
                paddleX++;
            }

            // 2. Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3. Bottom loss check
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4. Wall and paddle collisions
            handleWallAndPaddleCollisions();

            // 5. Brick collisions
            Iterator<Brick> iterator = bricks.iterator();
            boolean brickRemovedInThisTick = false;
            while (iterator.hasNext()) {
                Brick brick = iterator.next();
                if (brick.collidesWith(ballX, ballY)) {
                    brick.reduceDurability();
                    score += 100;
                    brickRemovedInThisTick = true;
                    if (brick.getDurability() <= 0) {
                        iterator.remove();
                    }
                }
            }

            // 6. Level completion
            if (brickRemovedInThisTick && bricks.isEmpty()) {
                levelCleared = true;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball and paddle after losing a life
            ballX = paddleX;
            ballY = PADDLE_Y - 1;
            ballVX = 1;
            ballVY = -1;
        }

        private void handleWallAndPaddleCollisions() {
            // Handle collisions with walls and paddle

            // Left and Right walls
            if (ballX < 0) {
                ballX = -ballX;
                ballVX *= -1;
            } else if (ballX >= BOARD_WIDTH) {
                ballX = 2 * BOARD_WIDTH - ballX - 1;
                ballVX *= -1;
            }

            // Top wall
            if (ballY < 0) {
                ballY = -ballY;
                ballVY *= -1;
            }

            // Paddle collision
            if (ballY == PADDLE_Y && Math.abs(ballX - paddleX) <= 1) {
                ballY = PADDLE_Y - 1;
                ballVY *= -1;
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

            public Brick(int x, int y, int durability) {
                this.x = x;
                this.y = y;
                this.durability = durability;
            }

            public boolean collidesWith(int ballX, int ballY) {
                return ballX == x && ballY == y;
            }

            public void reduceDurability() {
                durability--;
            }

            public int getDurability() {
                return durability;
            }
        }
    }
}