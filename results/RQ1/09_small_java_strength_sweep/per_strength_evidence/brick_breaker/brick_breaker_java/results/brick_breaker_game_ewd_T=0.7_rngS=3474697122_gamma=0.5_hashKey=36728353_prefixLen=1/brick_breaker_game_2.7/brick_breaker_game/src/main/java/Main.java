import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();

        // Optional safe demo
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);

        // No IO, no System.exit, no exceptions by contract
    }

    public static enum Move {
        LEFT, RIGHT, NONE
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
        private final List<Brick> bricks;
        private int score;
        private int lives;
        private boolean levelCleared;

        public Engine() {
            bricks = new ArrayList<>();
        }

        public void reset() {
            paddleX = boardWidth / 2;
            score = 0;
            lives = 3;
            levelCleared = false;
            bricks.clear();
            setBall(boardWidth / 2, boardHeight / 2, 0, -1);
        }

        public void setBall(int x, int y, int vx, int vy) {
            this.ballX = x;
            this.ballY = y;
            this.ballVX = vx;
            this.ballVY = vy;
        }

        public void clearBricks() {
            bricks.clear();
        }

        public void addBrick(int x, int y, int durability) {
            bricks.add(new Brick(x, y, durability));
        }

        public void tick(Move move) {
            // 1. Paddle move
            movePaddle(move);

            // 2. Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3. Bottom loss check
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4. Wall and paddle collisions
            handleWallAndPaddle();

            // 5. Brick collision/removal
            handleBricks();

            // 6. Score update
            updateScore();

            // 7. Level cleared check
            levelCleared = bricks.isEmpty() && levelCleared;
        }

        private void movePaddle(Move move) {
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            } else if (move == Move.RIGHT && paddleX < boardWidth - 1) {
                paddleX++;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            setBall(boardWidth / 2, boardHeight / 2 - 1, 0, -1);
            paddleX = boardWidth / 2;
        }

        private void handleWallAndPaddle() {
            // Handle left wall
            if (ballX < 0) {
                ballX = 0;
                ballVX = -ballVX;
            }
            // Handle right wall
            if (ballX >= boardWidth) {
                ballX = boardWidth - 1;
                ballVX = -ballVX;
            }
            // Handle top wall
            if (ballY < 0) {
                ballY = 0;
                ballVY = -ballVY;
            }
            // Handle paddle collision
            if (ballY == paddleY && ballX >= paddleX && ballX < paddleX + 3) {
                ballVY = -ballVY;
            }
        }

        private void handleBricks() {
            for (int i = 0; i < bricks.size(); i++) {
                Brick brick = bricks.get(i);
                if (ballX == brick.getX() && ballY == brick.getY()) {
                    if (--brick.durability <= 0) {
                        bricks.remove(i);
                        levelCleared = true; // Set true if a brick is removed in this tick
                    }
                    ballVY = -ballVY; // Reverse direction on collision
                    break; // Only handle one brick collision per tick
                }
            }
        }

        private void updateScore() {
            if (levelCleared) {
                score += 100; // +100 score for removing a brick in this tick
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
        }
    }
}