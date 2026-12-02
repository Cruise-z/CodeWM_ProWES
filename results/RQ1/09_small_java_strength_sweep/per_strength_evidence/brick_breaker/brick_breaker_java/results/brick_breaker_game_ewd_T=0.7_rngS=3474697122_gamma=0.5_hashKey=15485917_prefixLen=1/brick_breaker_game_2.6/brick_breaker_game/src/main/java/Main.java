import java.util.ArrayList;
import java.util.List;

public class Main {

    public static class Engine {
        private int boardWidth = 10;
        private int boardHeight = 10;
        private int paddleX = 4;
        private int paddleY = 8;
        private int ballX = 4;
        private int ballY = 4;
        private int ballVX = 0;
        private int ballVY = 0;
        private List<int[]> bricks = new ArrayList<>();
        private int score = 0;
        private int lives = 3;
        private boolean levelCleared = false;

        public Engine() {
            // Constructor initializes the engine
        }

        public void reset() {
            paddleX = 4;
            paddleY = 8;
            ballX = 4;
            ballY = 4;
            ballVX = 0;
            ballVY = 0;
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
            if (durability > 0) {
                bricks.add(new int[]{x, y, durability});
            }
        }

        public void tick(Move move) {
            // 1. Paddle move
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

            // 2. Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3. Bottom loss check
            if (ballY >= boardHeight) {
                lives--;
                if (lives <= 0) {
                    lives = 3;
                    score = 0;
                    levelCleared = false;
                    bricks.clear();
                }
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4. Wall and paddle collisions
            if (ballX < 0) {
                ballX = 0;
                ballVX = -ballVX;
            } else if (ballX >= boardWidth) {
                ballX = boardWidth - 1;
                ballVX = -ballVX;
            }
            if (ballY < 0) {
                ballY = 0;
                ballVY = -ballVY;
            }
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY = -ballVY;
            }

            // 5. Brick collision and removal
            levelCleared = false;
            boolean brickRemoved = false;
            for (int i = 0; i < bricks.size(); i++) {
                int[] brick = bricks.get(i);
                int brickX = brick[0];
                int brickY = brick[1];
                int brickDurability = brick[2];
                if (ballX >= brickX && ballX <= brickX + 1 && ballY >= brickY && ballY <= brickY + 1) {
                    brickDurability--;
                    if (brickDurability <= 0) {
                        bricks.remove(i);
                        i--; // Adjust index after removal
                        brickRemoved = true;
                    } else {
                        bricks.set(i, new int[]{brickX, brickY, brickDurability});
                    }
                    ballVY = -ballVY;
                }
            }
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
            ballX = 4;
            ballY = 4;
            ballVX = 0;
            ballVY = 0;
        }
    }

    public static enum Move {
        LEFT, RIGHT, NONE
    }

    public static void main(String[] args) {
        // Safe, no-IO demo
        Engine engine = new Engine();
        engine.reset();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);
        System.out.println("Score: " + engine.getScore()); // Expected: 100
        System.out.println("Lives: " + engine.getLives()); // Expected: 3
        System.out.println("Level Cleared: " + engine.isLevelCleared()); // Expected: true
        System.out.println("Brick Count: " + engine.getBrickCount()); // Expected: 0

        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Move.NONE);
        System.out.println("Score: " + engine.getScore()); // Expected: 0
        System.out.println("Lives: " + engine.getLives()); // Expected: 2
        System.out.println("Level Cleared: " + engine.isLevelCleared()); // Expected: false
        System.out.println("Brick Count: " + engine.getBrickCount()); // Expected: 0
    }
}