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

        // Getters for verification
        int score = engine.getScore();
        int lives = engine.getLives();
        boolean levelCleared = engine.isLevelCleared();
        int brickCount = engine.getBrickCount();

        // Main returns normally without IO or exceptions
    }

    public static class Engine {
        private final int boardWidth = 10;
        private final int boardHeight = 10;
        private int paddleX;
        private final int paddleY = 8;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private final List<Brick> bricks = new ArrayList<>();
        private int score;
        private int lives;
        private boolean levelCleared;

        public Engine() {
            reset();
        }

        public void reset() {
            paddleX = 5; // Center of the board
            ballX = 5;
            ballY = 7;
            ballVX = 0;
            ballVY = 1;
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
            // 1) Paddle move
            movePaddle(move);

            // 2) Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3) Bottom loss check
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4) Wall and paddle collisions
            handleWallAndPaddle();

            // 5) Brick collision/removal
            handleBricks();

            // 6) Score update
            updateScoreAndLevelCleared();
        }

        private void movePaddle(Move move) {
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            } else if (move == Move.RIGHT && paddleX < boardWidth - 1) {
                paddleX++;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = 5;
            ballY = 7;
            ballVX = 0;
            ballVY = 1;
            paddleX = 5;
        }

        private void handleWallAndPaddle() {
            // Handle left and right walls
            if (ballX <= 0 || ballX >= boardWidth - 1) {
                ballVX *= -1;
            }

            // Handle top wall
            if (ballY <= 0) {
                ballVY *= -1;
            }

            // Handle paddle collision
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY *= -1;
            }
        }

        private void handleBricks() {
            Brick brickToRemove = null;
            for (Brick brick : bricks) {
                if (brick.getX() == ballX && brick.getY() == ballY) {
                    brick.decrementDurability();
                    if (brick.getDurability() <= 0) {
                        brickToRemove = brick;
                    }
                    break;
                }
            }
            if (brickToRemove != null) {
                bricks.remove(brickToRemove);
            }
        }

        private void updateScoreAndLevelCleared() {
            if (!bricks.isEmpty()) {
                int bricksRemovedThisTick = bricks.size() - getBrickCount();
                if (bricksRemovedThisTick > 0) {
                    score += bricksRemovedThisTick * 100;
                    levelCleared = bricks.isEmpty();
                }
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

            public void decrementDurability() {
                if (durability > 0) {
                    durability--;
                }
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}