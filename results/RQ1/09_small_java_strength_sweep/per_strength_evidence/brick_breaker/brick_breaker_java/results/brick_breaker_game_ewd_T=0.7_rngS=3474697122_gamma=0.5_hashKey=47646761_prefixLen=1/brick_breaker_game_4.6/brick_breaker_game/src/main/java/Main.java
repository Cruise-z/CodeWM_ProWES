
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

                int ballCenterX = ballX;
                int ballCenterY = ballY;

                int brickMinX = brick.getX();
                int brickMaxX = brick.getX() + 1;  // Assuming 1x1 bricks
                int brickMinY = brick.getY();
                int brickMaxY = brick.getY() + 1;  // Assuming 1x1 bricks

                int ballMinX = ballCenterX - 1;  // Assuming 1x1 ball for simplicity
                int ballMaxX = ballCenterX;
                int ballMinY = ballCenterY - 1;  // Assuming 1x1 ball for simplicity
                int ballMaxY = ballCenterY;

                if ((ballMaxX > brickMinX && ballMinX < brickMaxX &&
                     ballMaxY > brickMinY && ballMinY < brickMaxY)) {

                    brick.setDurability(brick.getDurability() - 1);
                    score += 100;

                    if (brick.getDurability() == 0) {
                        iterator.remove();
                        removedBricks++;

                        int overlapTop    = Math.max(ballMinY, brickMinY);
                        int overlapBottom = Math.min(ballMaxY, brickMaxY);
                        int overlapLeft   = Math.max(ballMinX, brickMinX);
                        int overlapRight  = Math.min(ballMaxX, brickMaxX);

                        int widthOverlap = overlapRight - overlapLeft + 1;
                        int heightOverlap = overlapBottom - overlapTop + 1;

                        if ((ballMaxX - overlapRight == 0 ||
                            ballMinX - overlapLeft == 0)) {

                            // Side collision detected
                            ballVX *= -1;

                        } else if ((ballMaxY - overlapBottom == 0 ||
                                    ballMinY - overlapTop == 0)) {

                            // Top/bottom collision detected
                            ballVY *= -1;

                        }
                    }
                }
            }

            // 7. Level clear detection
            if (removedBricks > 0 && bricks.isEmpty()) {
                levelCleared = true;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball near the paddle
            ballX = paddleX;
            ballY = PADDLE_Y - 1;

            // Reverse the y-velocity to ensure ball moves upwards on the next tick
            ballVY *= -1;

            // Keep lives, levelCleared and score as per the current tick state.
        }

        private void handleWallCollision() {
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX *= -1;  // Reverse x-velocity on hitting left/right walls
            }
            if (ballY <= 0) {
                ballVY *= -1;  // Reverse y-velocity on hitting top walls
            }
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

    public static void main(String[] args) {
        // Safe no-IO demo
        try (Engine engine = new Engine()) {
            // Example of adding bricks and setting the ball for a deterministic fixture
            // This should be part of the automated test cases
            // engine.addBrick(5, 3, 1);
            // engine.setBall(5, 4, 0, -1);
        }
    }
}