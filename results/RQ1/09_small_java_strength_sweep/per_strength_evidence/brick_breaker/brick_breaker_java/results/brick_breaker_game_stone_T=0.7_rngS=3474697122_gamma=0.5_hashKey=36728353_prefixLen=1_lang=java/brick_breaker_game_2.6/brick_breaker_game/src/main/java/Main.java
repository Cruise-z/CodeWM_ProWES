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
            ballY = 7;   // Above the paddle
            ballVX = 0;  // No initial horizontal velocity
            ballVY = -1; // Initial vertical velocity towards bricks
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
            // 1) Paddle move
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            } else if (move == Move.RIGHT && paddleX < boardWidth - 1) {
                paddleX++;
            }

            // 2) Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3) Bottom loss check
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return; // Do not proceed with further collision checks
            }

            // 4) Wall and paddle collisions
            handleWallAndPaddle();

            // 5) Brick collision
            handleBricks();

            // 6) Score update
            if (levelCleared) {
                score += 100;
            }
        }

        private void handleWallAndPaddle() {
            // Handle left wall
            if (ballX <= 0) {
                ballVX = -ballVX;
                ballX = 0;
            }

            // Handle right wall
            if (ballX >= boardWidth - 1) {
                ballVX = -ballVX;
                ballX = boardWidth - 1;
            }

            // Handle top wall
            if (ballY <= 0) {
                ballVY = -ballVY;
                ballY = 0;
            }

            // Handle paddle collision
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY = -ballVY;
            }
        }

        private void handleBricks() {
            for (int i = 0; i < bricks.size(); i++) {
                Brick brick = bricks.get(i);
                if (ballX >= brick.getX() && ballX <= brick.getX() + 1 &&
                    ballY >= brick.getY() && ballY <= brick.getY() + 1) {
                    bricks.remove(i);
                    levelCleared = bricks.isEmpty();
                    break;
                }
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            paddleX = 5; // Center of the board
            paddleY = 8; // Fixed at y=8
            ballX = 5;   // Center of the board
            ballY = 7;   // Above the paddle
            ballVX = 0;  // No initial horizontal velocity
            ballVY = -1; // Initial vertical velocity towards bricks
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
    }

    public enum Move {
        LEFT, RIGHT, NONE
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