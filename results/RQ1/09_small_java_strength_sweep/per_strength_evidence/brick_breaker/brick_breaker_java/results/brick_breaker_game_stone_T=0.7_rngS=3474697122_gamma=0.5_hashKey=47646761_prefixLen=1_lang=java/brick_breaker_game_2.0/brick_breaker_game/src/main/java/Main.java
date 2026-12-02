import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        // Safe demo: clear bricks, set ball, tick with no move
        engine.clearBricks();
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);
        // Further demo actions can be added here
    }

    public static class Engine {
        private int boardWidth = 10;
        private int boardHeight = 10;
        private int paddleX = 5;
        private int paddleY = 8;
        private int ballX = 5;
        private int ballY = 4;
        private int ballVX = 0;
        private int ballVY = -1;
        private List<Brick> bricks = new ArrayList<>();
        private int score = 0;
        private int lives = 3;
        private boolean levelCleared = false;

        public Engine() {
            // Constructor initializes with default values
        }

        public void reset() {
            score = 0;
            lives = 3;
            levelCleared = false;
            paddleX = 5;
            paddleY = 8;
            ballX = 5;
            ballY = 4;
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
            // 1. Paddle move
            switch (move) {
                case LEFT:
                    if (paddleX > 0) paddleX--;
                    break;
                case RIGHT:
                    if (paddleX < boardWidth - 1) paddleX++;
                    break;
                case NONE:
                    // No move
                    break;
            }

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

            // 5. Brick collisions
            boolean brickRemoved = handleBricks();

            // 6. Score update
            if (brickRemoved) {
                score += 100;
                if (bricks.isEmpty()) {
                    levelCleared = true;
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

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball and paddle to safe default positions
            ballX = 5;
            ballY = 4;
            ballVX = 0;
            ballVY = -1;
            paddleX = 5;
            paddleY = 8;
        }

        private void handleWallAndPaddle() {
            // Left wall collision
            if (ballX <= 0) {
                ballX = 0;
                ballVX = -ballVX;
            }
            // Right wall collision
            if (ballX >= boardWidth - 1) {
                ballX = boardWidth - 1;
                ballVX = -ballVX;
            }
            // Top wall collision
            if (ballY <= 0) {
                ballY = 0;
                ballVY = -ballVY;
            }
            // Paddle collision
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY = -ballVY;
            }
        }

        private boolean handleBricks() {
            boolean brickRemoved = false;
            for (int i = 0; i < bricks.size(); i++) {
                Brick brick = bricks.get(i);
                if (brick.getX() == ballX && brick.getY() == ballY) {
                    brick.reduceDurability();
                    if (brick.getDurability() <= 0) {
                        bricks.remove(i);
                        brickRemoved = true;
                        break;
                    }
                }
            }
            return brickRemoved;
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

            public int getDurability() {
                return durability;
            }

            public void reduceDurability() {
                durability--;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}