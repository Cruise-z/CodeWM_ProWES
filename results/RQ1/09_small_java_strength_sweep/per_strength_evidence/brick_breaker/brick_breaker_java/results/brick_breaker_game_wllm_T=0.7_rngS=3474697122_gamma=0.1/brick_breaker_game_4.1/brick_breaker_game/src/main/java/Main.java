
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();

        // Safe demo: one tick with a brick and ball setup
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);

        // Print results for demonstration
        System.out.println("Score: " + engine.getScore());
        System.out.println("Lives: " + engine.getLives());
        System.out.println("Level Cleared: " + engine.isLevelCleared());
        System.out.println("Brick Count: " + engine.getBrickCount());
    }

    public static class Engine {
        private int boardWidth = 10;
        private int boardHeight = 10;
        private int paddleX = 4; // Center of the board
        private int paddleY = 8;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private List<Brick> bricks;
        private int score;
        private int lives;
        private boolean levelCleared;

        public Engine() {
            reset();
        }

        public void reset() {
            score = 0;
            lives = 3;
            levelCleared = false;
            paddleX = 4; // Center the paddle horizontally
            paddleY = 8;
            ballX = 4; // Center the ball horizontally
            ballY = 4; // Place the ball above the paddle
            ballVX = 1;
            ballVY = -1;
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
            // 1) Paddle move
            movePaddle(move);

            // 2) Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3) Bottom loss check
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return; // Early return to prevent further processing in this tick
            }

            // 4) Wall and paddle collisions
            handleWallAndPaddle();

            // 5) Brick collision/removal
            boolean brickRemoved = handleBricks();
            score += brickRemoved ? 100 : 0;

            // 6) Score update (+100 per removed brick)
            levelCleared = brickRemoved && bricks.isEmpty();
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
                    // Do nothing
                    break;
            }
        }

        private void handleWallAndPaddle() {
            // Left and right wall
            if (ballX <= 0 || ballX >= boardWidth - 1) {
                ballVX = -ballVX;
            }

            // Top wall
            if (ballY <= 0) {
                ballVY = -ballVY;
            }

            // Paddle collision
            if (ballY == paddleY && Math.abs(ballX - paddleX) <= 1) {
                ballVY = -ballVY;
            }
        }

        private boolean handleBricks() {
            for (int i = 0; i < bricks.size(); i++) {
                Brick brick = bricks.get(i);
                if (brick.isColliding(ballX, ballY)) {
                    brick.hit();
                    if (brick.isDestroyed()) {
                        bricks.remove(i);
                        return true;
                    }
                }
            }
            return false;
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = paddleX; // Place ball directly over the paddle
            ballY = paddleY - 1;
            ballVX = 1; // Reset ball velocity
            ballVY = -1;
            levelCleared = false; // Ensure level is not cleared due to lost life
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

            public boolean isColliding(int bx, int by) {
                // Assuming a 1x1 size for simplicity
                return bx == x && by == y;
            }

            public void hit() {
                durability--;
            }

            public boolean isDestroyed() {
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