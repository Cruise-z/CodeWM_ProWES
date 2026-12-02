import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Start a safe, no-IO demo and return normally without exceptions
        Engine engine = new Engine();
        engine.reset();
        engine.setBall(5, 4, 0, -1);
        engine.addBrick(5, 3, 1);
        engine.tick(Move.NONE);
        // No IO, no external interaction
    }

    public static class Engine {
        private int boardWidth = 10;
        private int boardHeight = 10;
        private int paddleX = 5; // Paddle center at x=5
        private int paddleY = 8; // Paddle fixed at y=8
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private List<Brick> bricks = new ArrayList<>();
        private int score = 0;
        private int lives = 3;
        private boolean levelCleared = false;

        public Engine() {
            reset();
        }

        public void reset() {
            score = 0;
            lives = 3;
            levelCleared = false;
            paddleX = 5; // Paddle center at x=5
            ballX = 5; // Ball centered above paddle initially
            ballY = 7;
            ballVX = 0;
            ballVY = -1;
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
            levelCleared = false;

            // 1) Handle paddle move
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
                    // No movement
                    break;
            }

            // 2) Advance ball
            ballX += ballVX;
            ballY += ballVY;

            // 3) Handle bottom-crossing life loss
            if (ballY >= boardHeight) {
                lives--;
                if (lives > 0) {
                    repositionBallAndPaddleAfterLoss();
                }
                return;
            }

            // 4) Handle wall collision
            if (ballX <= 0 || ballX >= boardWidth - 1) {
                ballVX *= -1; // Reflect off vertical wall
            }
            if (ballY <= 0) {
                ballVY *= -1; // Reflect off top wall
            }

            // 5) Handle paddle collision
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY *= -1; // Reflect off paddle
            }

            // 6) Handle brick collision
            List<Brick> bricksToRemove = new ArrayList<>();
            for (Brick brick : bricks) {
                if (ballX == brick.getX() && ballY == brick.getY()) {
                    if (brick.decreaseDurability()) {
                        bricksToRemove.add(brick);
                    }
                    ballVY *= -1; // Reflect off brick
                    score += 100;
                }
            }
            bricks.removeAll(bricksToRemove);

            // 7) Check for level cleared
            if (bricks.isEmpty()) {
                levelCleared = true;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = 5; // Back to initial ball position above paddle
            ballY = 7;
            ballVX = 0;
            ballVY = -1;
            paddleX = 5; // Paddle center at x=5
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

            public boolean decreaseDurability() {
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