import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        // Optional safe demo
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int SCORE_PER_BRICK = 100;

        private int paddleX;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private int score;
        private int lives;
        private boolean levelCleared;
        private List<Brick> bricks;

        public Engine() {
            reset();
        }

        public void reset() {
            paddleX = BOARD_WIDTH / 2;
            ballX = BOARD_WIDTH / 2;
            ballY = PADDLE_Y - 1;
            ballVX = 0;
            ballVY = -1;
            score = 0;
            lives = 3;
            levelCleared = false;
            bricks = new ArrayList<>();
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
            handlePaddleMove(move);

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
            handleWallCollision();
            handlePaddleCollision();

            // 5. Brick collision
            boolean brickRemoved = handleBrickCollision();

            // 6. Score update
            if (brickRemoved) {
                score += SCORE_PER_BRICK;
            }

            // Level cleared check
            levelCleared = brickRemoved && bricks.isEmpty();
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

        private void handlePaddleMove(Move move) {
            switch (move) {
                case LEFT:
                    if (paddleX > 0) {
                        paddleX--;
                    }
                    break;
                case RIGHT:
                    if (paddleX < BOARD_WIDTH - 1) {
                        paddleX++;
                    }
                    break;
                case NONE:
                    // No movement
                    break;
            }
        }

        private void handleWallCollision() {
            // Left wall
            if (ballX <= 0) {
                ballX = 0;
                ballVX = -ballVX;
            }
            // Right wall
            if (ballX >= BOARD_WIDTH - 1) {
                ballX = BOARD_WIDTH - 1;
                ballVX = -ballVX;
            }
            // Top wall
            if (ballY <= 0) {
                ballY = 0;
                ballVY = -ballVY;
            }
        }

        private void handlePaddleCollision() {
            if (ballY == PADDLE_Y && ballX >= paddleX && ballX <= paddleX + 1) {
                ballY = PADDLE_Y - 1;
                ballVY = -ballVY;
            }
        }

        private boolean handleBrickCollision() {
            boolean brickRemoved = false;
            for (Brick brick : new ArrayList<>(bricks)) {
                if (ballX >= brick.getX() && ballX <= brick.getX() + 1 &&
                    ballY >= brick.getY() && ballY <= brick.getY() + 1) {
                    brick.decreaseDurability();
                    if (brick.getDurability() <= 0) {
                        bricks.remove(brick);
                        brickRemoved = true;
                    }
                    ballVY = -ballVY;
                    break;
                }
            }
            return brickRemoved;
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = BOARD_WIDTH / 2;
            ballY = PADDLE_Y - 1;
            ballVX = 0;
            ballVY = -1;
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

            public int getX() {
                return x;
            }

            public int getY() {
                return y;
            }

            public int getDurability() {
                return durability;
            }

            public void decreaseDurability() {
                durability--;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}