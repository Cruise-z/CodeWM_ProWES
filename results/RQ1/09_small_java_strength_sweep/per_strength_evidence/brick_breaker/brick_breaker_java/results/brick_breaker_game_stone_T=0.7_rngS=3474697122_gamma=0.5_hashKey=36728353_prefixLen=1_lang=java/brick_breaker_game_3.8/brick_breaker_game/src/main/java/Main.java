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

        // No IO, return normally
    }

    public static class Engine {
        private int boardWidth = 10;
        private int boardHeight = 10;
        private int paddleX = 5; // Center of the paddle
        private int paddleY = 8; // Paddle always at y=8
        private int ballX = 5;   // Initial ball position
        private int ballY = 4;   // Initial ball position
        private int ballVX = 0;  // Initial ball velocity
        private int ballVY = -1; // Initial ball velocity
        private List<Brick> bricks = new ArrayList<>();
        private int score = 0;
        private int lives = 3;
        private boolean levelCleared = false;

        public Engine() {}

        public void reset() {
            paddleX = 5;
            paddleY = 8;
            ballX = 5;
            ballY = 4;
            ballVX = 0;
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
            // 1) Paddle move
            handlePaddleMove(move);

            // 2) Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3) Bottom loss check
            if (ballY >= 10) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4) Wall and paddle collisions
            handleWallAndPaddle();

            // 5) Brick collision/removal
            handleBricks();

            // 6) Score update
            if (levelCleared) {
                score += 100;
            }
        }

        private void handlePaddleMove(Move move) {
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            } else if (move == Move.RIGHT && paddleX < boardWidth - 1) {
                paddleX++;
            }
        }

        private void handleWallAndPaddle() {
            // Handle left wall
            if (ballX <= 0) {
                ballX = 0;
                ballVX = -ballVX;
            }

            // Handle right wall
            if (ballX >= boardWidth - 1) {
                ballX = boardWidth - 1;
                ballVX = -ballVX;
            }

            // Handle top wall
            if (ballY <= 0) {
                ballY = 0;
                ballVY = -ballVY;
            }

            // Handle paddle collision
            if (ballY == 8 && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY = -ballVY;
            }
        }

        private void handleBricks() {
            Brick hitBrick = null;
            for (Brick brick : bricks) {
                if (ballX == brick.getX() && ballY == brick.getY()) {
                    if (--brick.durability <= 0) {
                        hitBrick = brick;
                        break;
                    }
                }
            }

            if (hitBrick != null) {
                bricks.remove(hitBrick);
                if (bricks.isEmpty()) {
                    levelCleared = true;
                }
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball to initial position
            ballX = 5;
            ballY = 4;
            // Reposition paddle to initial position
            paddleX = 5;
            paddleY = 8;
            // Do not change lives, score, or levelCleared here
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

    public enum Move {
        LEFT, RIGHT, NONE
    }
}