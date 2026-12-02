import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();

        // Run a simple demo without input/output
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int PADDLE_WIDTH = 3;
        private static final int SCORE_INCREMENT = 100;

        private int paddleX;
        private int ballX;
        private int ballY;
        private int ballVx;
        private int ballVy;
        private List<Brick> bricks;
        private int score;
        private int lives;
        private boolean levelCleared;

        public Engine() {
            reset();
        }

        public void reset() {
            paddleX = (BOARD_WIDTH - PADDLE_WIDTH) / 2;
            ballX = BOARD_WIDTH / 2;
            ballY = PADDLE_Y - 1;
            ballVx = 0;
            ballVy = -1;
            bricks = new ArrayList<>();
            score = 0;
            lives = 3;
            levelCleared = false;
        }

        public void setBall(int x, int y, int vx, int vy) {
            this.ballX = Math.min(Math.max(x, 0), BOARD_WIDTH - 1);
            this.ballY = Math.min(Math.max(y, 0), BOARD_HEIGHT - 1);
            this.ballVx = vx;
            this.ballVy = vy;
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
                    paddleX = Math.max(paddleX - 1, 0);
                    break;
                case RIGHT:
                    paddleX = Math.min(paddleX + 1, BOARD_WIDTH - PADDLE_WIDTH);
                    break;
            }

            // 2. Ball movement
            moveBall();
            
            // 3. Check for losing a life
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4. Wall, top, and paddle collisions
            if (ballX < 0 || ballX >= BOARD_WIDTH) {
                ballVx = -ballVx;
            }
            if (ballY < 0) {
                ballVy = -ballVy;
            }
            if (ballX >= paddleX && ballX < paddleX + PADDLE_WIDTH && ballY == PADDLE_Y) {
                ballVy = -ballVy;
            }

            // 5. Brick collision
            boolean didRemoveBrick = handleBrickCollision();

            // 6. Score update and level completion
            if (didRemoveBrick) {
                if (bricks.isEmpty()) {
                    levelCleared = true;
                }
            }
        }

        private void moveBall() {
            this.ballX += ballVx;
            this.ballY += ballVy;
            // Ensure no overflow/underflow
            this.ballX = Math.min(Math.max(ballX, 0), BOARD_WIDTH - 1);
            this.ballY = Math.min(Math.max(ballY, 0), BOARD_HEIGHT - 1);
        }

        private boolean handleBrickCollision() {
            boolean removed = false;
            for (int i = 0; i < bricks.size(); i++) {
                if (bricks.get(i).intersectsBall()) {
                    removed = true;
                    score += SCORE_INCREMENT;
                    if (bricks.get(i).reduceDurability()) {
                        bricks.remove(i);
                    }
                    break;
                }
            }
            return removed;
        }

        private void repositionBallAndPaddleAfterLoss() {
            paddleX = (BOARD_WIDTH - PADDLE_WIDTH) / 2;
            ballX = BOARD_WIDTH / 2;
            ballY = PADDLE_Y - 1;
            ballVx = 0;
            ballVy = -1;
            if (lives <= 0) {
                reset();
            }
            // No need to call reset() here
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
            private int x;
            private int y;
            private int durability;

            public Brick(int x, int y, int durability) {
                this.x = Math.min(Math.max(x, 0), BOARD_WIDTH - 1);
                this.y = Math.min(Math.max(y, 0), BOARD_HEIGHT - 1);
                this.durability = Math.min(Math.max(durability, 0), 9999); // Arbitrary max
            }

            public boolean intersectsBall() {
                return Main.Engine.getInstance().ballX == this.x && 
                        Main.Engine.getInstance().ballY == this.y;
            }

            public boolean reduceDurability() {
                durability--;
                return durability <= 0;
            }
            
            private Main.Engine getInstance() {
                return Main.Engine.getInstance();
            }
            
            private static ThreadLocal<Main.Engine> instance = new ThreadLocal<Main.Engine>() {
                @Override
                protected Main.Engine initialValue() {
                    return new Main.Engine();
                }
            };
        }
    }
}