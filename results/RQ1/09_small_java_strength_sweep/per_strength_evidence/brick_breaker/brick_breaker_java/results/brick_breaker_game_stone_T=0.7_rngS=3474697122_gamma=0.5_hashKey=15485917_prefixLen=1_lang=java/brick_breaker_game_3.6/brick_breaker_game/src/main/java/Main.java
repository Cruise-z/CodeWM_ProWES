import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        // Safe, no-IO demo
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);
        engine.getScore();
        engine.getLives();
        engine.isLevelCleared();
        engine.getBrickCount();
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
            ballY = BOARD_HEIGHT / 2;
            ballVX = 0;
            ballVY = 0;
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
            if (durability > 0) {
                bricks.add(new Brick(x, y, durability));
            }
        }

        public void tick(Move move) {
            levelCleared = false;
            movePaddle(move);
            moveBall();
            if (ballY >= BOARD_HEIGHT) {
                loseLife();
            } else {
                checkCollisions();
            }
        }

        private void movePaddle(Move move) {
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
                    // Do nothing
                    break;
            }
        }

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;

            // Handle wall collision
            if (ballX < 0) {
                ballX = 0;
                ballVX = -ballVX;
            } else if (ballX >= BOARD_WIDTH) {
                ballX = BOARD_WIDTH - 1;
                ballVX = -ballVX;
            }
            if (ballY < 0) {
                ballY = 0;
                ballVY = -ballVY;
            }

            // Handle paddle collision
            if (ballY == PADDLE_Y && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY = -ballVY;
                ballY = PADDLE_Y - 1;
            }
        }

        private void loseLife() {
            if (lives > 0) {
                lives--;
            }
            repositionBallAndPaddleAfterLoss();
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = BOARD_WIDTH / 2;
            ballY = BOARD_HEIGHT / 2;
            ballVX = 0;
            ballVY = 0;
        }

        private void checkCollisions() {
            List<Brick> bricksToRemove = new ArrayList<>();
            for (Brick brick : bricks) {
                if (ballX >= brick.getX() && ballX <= brick.getX() + 1 &&
                    ballY >= brick.getY() && ballY <= brick.getY() + 1) {
                    brick.decreaseDurability();
                    if (brick.getDurability() <= 0) {
                        bricksToRemove.add(brick);
                        score += SCORE_PER_BRICK;
                    }
                    ballVY = -ballVY;
                    break;
                }
            }
            bricks.removeAll(bricksToRemove);
            if (bricksToRemove.size() > 0 && bricks.isEmpty()) {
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
        LEFT,
        RIGHT,
        NONE
    }
}