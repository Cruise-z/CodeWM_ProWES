import java.util.ArrayList;
import java.util.List;

public class Main {

    public static class Engine {
        public Engine() {
            reset();
        }

        public void reset() {
            score = 0;
            lives = 3;
            levelCleared = false;
            paddleX = 5; // Centered paddle at y=8
            paddleY = 8;
            ballX = 5; // Default ball position
            ballY = 7; // Above paddle
            ballVX = 1; // Example velocity
            ballVY = -1; // Example velocity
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
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            } else if (move == Move.RIGHT && paddleX < 9) {
                paddleX++;
            }

            // 2. Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3. Bottom loss check
            if (ballY >= 10) {
                lives--;
                if (lives >= 0) {
                    repositionBallAndPaddleAfterLoss();
                }
                return; // Early exit on loss
            }

            // 4. Wall and paddle collisions
            handleWallAndPaddle();

            // 5. Brick collision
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
            // Reposition ball above paddle in the center
            ballX = 5;
            ballY = 7;
            paddleX = 5;
            paddleY = 8;
        }

        private void handleWallAndPaddle() {
            // Left and right wall collisions
            if (ballX <= 0 || ballX >= 9) {
                ballVX *= -1;
            }

            // Top wall collision
            if (ballY <= 0) {
                ballVY *= -1;
            }

            // Paddle collision
            if (ballY == 8 && Math.abs(ballX - paddleX) <= 1) {
                ballVY *= -1; // Reflect upwards
            }
        }

        private boolean handleBricks() {
            boolean brickRemoved = false;
            for (int i = bricks.size() - 1; i >= 0; i--) {
                Brick brick = bricks.get(i);
                if (Math.abs(brick.x - ballX) <= 1 && Math.abs(brick.y - ballY) <= 1) {
                    brick.durability--;
                    if (brick.durability <= 0) {
                        bricks.remove(i);
                        brickRemoved = true;
                    }
                    ballVY *= -1; // Reflect upwards
                    break;
                }
            }
            return brickRemoved;
        }

        private int boardWidth = 10;
        private int boardHeight = 10;
        private int paddleX;
        private int paddleY;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private List<Brick> bricks = new ArrayList<>();
        private int score;
        private int lives;
        private boolean levelCleared;

        private static class Brick {
            int x;
            int y;
            int durability;

            Brick(int x, int y, int durability) {
                this.x = x;
                this.y = y;
                this.durability = durability;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }

    public static void main(String[] args) {
        // Safe, no-IO demo and return normally without exceptions
        Engine engine = new Engine();
        engine.reset();
        engine.setBall(5, 4, 0, -1);
        engine.addBrick(5, 3, 1);
        engine.tick(Move.NONE);
        // After this tick, ball hits brick, brick is removed, score is updated, and level is cleared
    }
}