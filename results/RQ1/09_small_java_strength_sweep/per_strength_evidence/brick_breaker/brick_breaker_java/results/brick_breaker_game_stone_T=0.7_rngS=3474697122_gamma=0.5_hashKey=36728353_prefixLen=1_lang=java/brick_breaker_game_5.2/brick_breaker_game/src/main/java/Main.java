import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();

        // Run a simple demo without input/output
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
            paddleX = 4; // Center of the paddle
            paddleY = 8; // Paddle always stays at row 8
            ballX = 5;
            ballY = 7;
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
            movePaddle(move);

            // 2) Ball motion
            moveBall();

            // 3) Bottom loss check
            if (ballY >= 10) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4) Handle wall and paddle collisions
            handleWallAndPaddle();

            // 5) Handle brick collisions
            handleBricks();

            // 6) Score update
            // Level completion handled in handleBricks
        }

        private void movePaddle(Move move) {
            switch (move) {
                case LEFT:
                    if (paddleX > 0) {
                        paddleX--;
                    }
                    break;
                case RIGHT:
                    if (paddleX < boardWidth - 3) { // Paddle width = 3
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

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball to initial position
            setBall(5, 7, 0, -1);
            // Paddle position is already reset on reset()
        }

        private void handleWallAndPaddle() {
            // Handle left wall
            if (ballX <= 0) {
                ballVX = -ballVX;
            }

            // Handle right wall
            if (ballX >= 9) {
                ballVX = -ballVX;
            }

            // Handle top wall
            if (ballY <= 0) {
                ballVY = -ballVY;
            }

            // Handle paddle collision
            if (ballX >= paddleX && ballX <= paddleX + 3 && ballY == 8) {
                ballVY = -ballVY;
            }
        }

        private void handleBricks() {
            boolean砖WasRemoved = false;
            for (int i = bricks.size() - 1; i >= 0; i--) {
                Brick brick = bricks.get(i);
                if (ballX == brick.getX() && ballY == brick.getY()) {
                    if (brick.hit() <= 0) {
                        bricks.remove(i);
                        砖WasRemoved = true;
                        score += 100;
                    }
                }
            }
            levelCleared = brickWasRemoved && bricks.isEmpty();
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

        public static class Brick {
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

            public int hit() {
                return --durability;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}