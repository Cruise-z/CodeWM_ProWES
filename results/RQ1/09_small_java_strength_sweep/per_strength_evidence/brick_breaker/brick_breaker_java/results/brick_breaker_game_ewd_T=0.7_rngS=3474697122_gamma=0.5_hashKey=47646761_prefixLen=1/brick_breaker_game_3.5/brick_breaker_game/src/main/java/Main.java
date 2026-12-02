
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
            }
            if (move == Move.RIGHT && paddleX < BOARD_WIDTH - 1) {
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

            // 4. Wall collisions
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX *= -1; // Reverse horizontal direction on hitting left/right walls
            }
            if (ballY <= 0) {
                ballVY *= -1; // Reverse vertical direction on hitting top wall
            }

            // Paddle collision
            if (ballY == PADDLE_Y && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY *= -1; // Reverse vertical direction on hitting paddle
            }

            // 5. Brick collision/removal
            Iterator<Brick> it = bricks.iterator();
            int removedBricks = 0;
            while (it.hasNext()) {
                Brick brick = it.next();
                if (brick.getX() == ballX && brick.getY() == ballY) {
                    brick.decreaseDurability();
                    score += 100;
                    if (brick.isDestroyed()) {
                        it.remove();
                        removedBricks++;
                    }
                }
            }

            // Level completion
            if (removedBricks > 0 && bricks.isEmpty()) {
                levelCleared = true;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball and paddle to default safe positions
            ballX = 5;
            ballY = 6;
            ballVX = 1;
            ballVY = -1;
            paddleX = 5;
            // lives and score are intentionally not reset here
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

            void decreaseDurability() {
                durability--;
            }

            boolean isDestroyed() {
                return durability <= 0;
            }
        }
    }
}