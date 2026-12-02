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
            if (bottomCrossCheck()) {
                return;
            }
            handleWallAndPaddle();
            handleBricks();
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

        private boolean bottomCrossCheck() {
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return true;
            }
            return false;
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball to above paddle
            ballX = paddleX;
            ballY = paddleY - 1;
            // Reset ball velocity
            ballVX = 0;
            ballVY = 1;
        }

        private void handleWallAndPaddle() {
            // Handle left wall
            if (ballX < 0) {
                ballX = 0;
                ballVX *= -1;
            }
            // Handle right wall
            if (ballX >= boardWidth) {
                ballX = boardWidth - 1;
                ballVX *= -1;
            }
            // Handle top wall
            if (ballY < 0) {
                ballY = 0;
                ballVY *= -1;
            }
            // Handle paddle collision
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY *= -1;
            }
        }

        private void handleBricks() {
            boolean brickRemoved = false;
            for (int i = 0; i < bricks.size(); i++) {
                Brick brick = bricks.get(i);
                if (ballX == brick.getX() && ballY == brick.getY()) {
                    if (brick.reduceDurability()) {
                        bricks.remove(i);
                        score += 100;
                        brickRemoved = true;
                        i--; // Adjust index since a brick was removed
                    }
                }
            }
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

            public boolean reduceDurability() {
                durability--;
                return durability <= 0;
            }
        }
    }

    public enum Move {
        LEFT,
        RIGHT,
        NONE
    }
}