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

    public static class Engine {
        private int boardWidth;
        private int boardHeight;
        private int paddleX;
        private int paddleY;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private List<Brick> bricks;
        private int score;
        private int lives;
        private boolean levelCleared;

        public Engine() {
            boardWidth = 10;
            boardHeight = 10;
            bricks = new ArrayList<>();
        }

        public void reset() {
            score = 0;
            lives = 3;
            levelCleared = false;
            paddleX = 5; // Center of the board
            paddleY = 8; // Fixed at y=8
            ballX = 5;   // Center of the board
            ballY = 7;   // Above paddle
            ballVX = 0;
            ballVY = 1;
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
            movePaddle(move);
            moveBall();
            checkBottomBoundary();
            if (lives > 0) {
                checkWallAndPaddleCollisions();
                checkBrickCollisions();
                updateScoreAndLevelCleared();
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
                    if (paddleX < boardWidth - 1) {
                        paddleX++;
                    }
                    break;
                case NONE:
                    break;
            }
        }

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private void checkBottomBoundary() {
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            if (lives > 0) {
                ballX = paddleX;
                ballY = paddleY - 1;
                ballVX = 0;
                ballVY = -1;
            }
        }

        private void checkWallAndPaddleCollisions() {
            // Wall collisions
            if (ballX <= 0 || ballX >= boardWidth - 1) {
                ballVX = -ballVX;
            }
            if (ballY <= 0) {
                ballVY = -ballVY;
            }

            // Paddle collision
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY = -ballVY;
            }
        }

        private void checkBrickCollisions() {
            for (int i = bricks.size() - 1; i >= 0; i--) {
                Brick brick = bricks.get(i);
                if (ballX == brick.getX() && ballY == brick.getY()) {
                    if (brick.reduceDurability()) {
                        bricks.remove(i);
                    }
                    ballVY = -ballVY;
                    break;
                }
            }
        }

        private void updateScoreAndLevelCleared() {
            if (bricks.isEmpty()) {
                levelCleared = true;
            }
            score += bricks.stream().filter(Brick::isBroken).mapToInt(b -> 100).sum();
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

            public boolean isBroken() {
                return durability <= 0;
            }

            public boolean reduceDurability() {
                durability--;
                return isBroken();
            }
        }
    }

    public enum Move {
        LEFT,
        RIGHT,
        NONE
    }
}