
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
        System.out.println("Level Cleared: " + engine.isLevelCleared()); // Should print Level Cleared: true
        System.out.println("Brick Count: " + engine.getBrickCount()); // Should print Brick Count: 0
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;

        private int paddleX;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private int score;
        private int lives;
        private boolean levelCleared;
        private final List<Brick> bricks;

        public Engine() {
            bricks = new ArrayList<>();
            reset();
        }

        public void reset() {
            paddleX = 5;
            ballX = 5;
            ballY = 5;
            ballVX = 0;
            ballVY = -1;
            score = 0;
            lives = 3;
            levelCleared = false;
            bricks.clear();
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
            switch (move) {
                case LEFT:
                    paddleX = Math.max(0, paddleX - 1);
                    break;
                case RIGHT:
                    paddleX = Math.min(BOARD_WIDTH - 1, paddleX + 1);
                    break;
                default: // Move.NONE
                    break;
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

            // 4. Wall collision handling
            if (ballX < 0 || ballX >= BOARD_WIDTH) {
                ballVX *= -1; // Reflect off vertical walls
            }
            if (ballY < 0) {
                ballVY *= -1; // Reflect off top wall
            }
            if (ballY == 8 && ballX >= paddleX - 1 && ballX <= paddleX + 1) {
                ballVY *= -1; // Reflect off paddle
            }

            // 5. Brick collision handling
            Iterator<Brick> iterator = bricks.iterator();
            boolean brickRemoved = false;
            while (iterator.hasNext()) {
                Brick brick = iterator.next();
                if (brick.getX() == ballX && brick.getY() == ballY && brick.isIntact()) {
                    brick.reduceDurability();
                    score += 100;
                    brickRemoved = true;
                    if (!brick.isIntact()) {
                        iterator.remove();
                    }
                    levelCleared = bricks.isEmpty();
                    break;
                }
            }

            // 6. Update levelCleared
            if (brickRemoved && bricks.isEmpty()) {
                levelCleared = true;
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

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball and paddle after losing a life
            paddleX = 5;
            ballX = 5;
            ballY = 5;
            ballVX = 0;
            ballVY = -1;
            levelCleared = false;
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

            void reduceDurability() {
                durability--;
            }

            boolean isIntact() {
                return durability > 0;
            }
        }
    }
}