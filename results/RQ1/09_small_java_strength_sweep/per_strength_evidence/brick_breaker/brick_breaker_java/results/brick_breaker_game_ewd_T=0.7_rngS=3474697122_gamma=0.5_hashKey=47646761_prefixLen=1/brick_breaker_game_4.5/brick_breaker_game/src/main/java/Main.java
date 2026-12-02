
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
            ballX = BOARD_WIDTH / 2 - 1;   // Ball position near the paddle
            ballY = PADDLE_Y - 1;          // One unit above the paddle
            ballVX = 0;                    // Ball initially moving upwards
            ballVY = -1;                   // Ball initially moving upwards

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

            // 3. Bottom boundary check and life decrement
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4. Wall collisions
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1 || ballY <= 0) {
                handleWallCollision();
            }

            // 5. Paddle collisions
            if (ballY == PADDLE_Y && ballX >= paddleX && ballX < paddleX + 2) {
                ballVY *= -1;  // Reverse the y-velocity on hitting paddle
            }

            // 6. Brick collisions
            Iterator<Brick> iterator = bricks.iterator();
            int removedBricks = 0;

            while (iterator.hasNext()) {
                Brick brick = iterator.next();

                if (brick.getX() == ballX && brick.getY() == ballY && --brick.getDurability() <= 0) {
                    score += 100;
                    iterator.remove();
                    removedBricks++;

                    handleBricks();
                    handleBallBouncingOffBricks();
                    levelCleared = removedBricks > 0 && bricks.isEmpty();
                    return;
                }
            }
        }

        private void handleBallBouncingOffBricks() {
            // Simple vertical reflection after hitting bricks
            if (Math.abs(ballVY) != Math.abs(ballVY * -1)) {
                ballVY *= -1;  // Reverse the y-velocity on hitting bricks
            }
            // Handle corner cases here if needed
        }

        private void handleBricks() {
            // Handle brick collision logic here if more complex than removal and score
        }

        private void handleWallCollision() {
            if (ballY <= 0) {
                ballVY *= -1;  // Reverse the y-velocity on hitting top wall
            }
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX *= -1;  // Reverse the x-velocity on hitting left/right walls
            }
            // Handle corner cases here if needed
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball near the paddle
            ballX = paddleX;
            ballY = PADDLE_Y - 1;

            // Keep ball velocity upwards
            if (lives > 0) {
                ballVY = -1;  // Ensure the ball moves upwards on a life loss
            }
            // Handle additional game mechanics if needed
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
    }

    static class Brick {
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
    }

    public static void main(String[] args) {
        Engine engine = new Engine();

        engine.reset();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);

        System.out.println("Score: " + engine.getScore()); // Should be 100
        System.out.println("Lives: " + engine.getLives()); // Should be 3
        System.out.println("Is level cleared? " + engine.isLevelCleared()); // Should be true
        System.out.println("Bricks count: " + engine.getBrickCount()); // Should be 0

        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Move.NONE);

        System.out.println("Score after ball drop: " + engine.getScore()); // Should be 0
        System.out.println("Lives after ball drop: " + engine.getLives()); // Should be 2
        System.out.println("Is level cleared after ball drop? " + engine.isLevelCleared()); // Should be false
    }
}