import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Safe, no-IO demo
        Engine engine = new Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 4, 0, -1);
        engine.addBrick(5, 3, 1);
        engine.tick(Move.NONE);
        // No IO or exceptions expected
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int INITIAL_LIVES = 3;
        private static final int SCORE_PER_BRICK = 100;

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
            reset();
        }

        public void reset() {
            paddleX = 4; // Centered at y=8
            paddleY = 8;
            ballX = 5; // Default ball position
            ballY = 4;
            ballVX = 1; // Default ball velocity
            ballVY = 1;
            bricks = new ArrayList<>();
            score = 0;
            lives = INITIAL_LIVES;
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
            // 1. Paddle move
            movePaddle(move);

            // 2. Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3. Bottom loss check
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4. Wall and paddle collisions
            handleWallCollisions();
            handlePaddleCollision();

            // 5. Brick collisions
            handleBricks();

            // 6. Score update
            updateScoreAndLevel();
        }

        private void movePaddle(Move move) {
            switch (move) {
                case LEFT:
                    if (paddleX > 0) paddleX--;
                    break;
                case RIGHT:
                    if (paddleX < BOARD_WIDTH - 1) paddleX++;
                    break;
                case NONE:
                    // No movement
                    break;
            }
        }

        private void handleWallCollisions() {
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX *= -1; // Reflect off vertical walls
            }
            if (ballY <= 0) {
                ballVY *= -1; // Reflect off top wall
            }
        }

        private void handlePaddleCollision() {
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY *= -1; // Reflect off paddle
            }
        }

        private void handleBricks() {
            for (int i = bricks.size() - 1; i >= 0; i--) {
                Brick brick = bricks.get(i);
                if (ballY == brick.y && ballX >= brick.x && ballX <= brick.x + 1) {
                    brick.durability--;
                    if (brick.durability <= 0) {
                        bricks.remove(i);
                    }
                    ballVY *= -1; // Reflect off brick
                    levelCleared = bricks.isEmpty();
                    break;
                }
            }
        }

        private void updateScoreAndLevel() {
            if (levelCleared) {
                score += SCORE_PER_BRICK;
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = 5; // Reset ball position
            ballY = 4;
            ballVX = 1; // Reset ball velocity
            ballVY = 1;
            paddleX = 4; // Centered at y=8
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
}