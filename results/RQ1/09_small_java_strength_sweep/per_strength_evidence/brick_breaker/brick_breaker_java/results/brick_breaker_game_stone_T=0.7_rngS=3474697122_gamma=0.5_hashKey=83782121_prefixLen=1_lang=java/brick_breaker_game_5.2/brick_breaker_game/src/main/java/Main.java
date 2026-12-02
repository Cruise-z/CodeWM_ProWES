import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        // Optional safe demo
        engine.setBall(5, 5, 1, -2);
        engine.tick(Move.RIGHT);
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int BALL_REPOSITION_X = 5;
        private static final int BALL_REPOSITION_Y = 7;
        private static final int BALL_REPOSITION_VX = 0;
        private static final int BALL_REPOSITION_VY = 1;

        private int paddleX;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private List<Brick> bricks;
        private int score;
        private int lives;
        private boolean levelCleared;

        public Engine() {
            initializeDefaultValues();
        }

        public void initializeDefaultValues() {
            paddleX = BOARD_WIDTH / 2;
            ballX = BALL_REPOSITION_X;
            ballY = BALL_REPOSITION_Y;
            ballVX = BALL_REPOSITION_VX;
            ballVY = BALL_REPOSITION_VY;
            bricks = new ArrayList<>();
            score = 0;
            lives = 3;
            levelCleared = false;
        }

        public void reset() {
            initializeDefaultValues();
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
                bricks.add(new Brick(x, y, durability));
            }
        }

        public void tick(Move move) {
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            } else if (move == Move.RIGHT && paddleX < BOARD_WIDTH - 1) {
                paddleX++;
            }

            // Advance Ball
            ballX += ballVX;
            ballY += ballVY;

            // Wall Collision Handling
            if (ballY <= 0) {
                ballVY = -ballVY;
            }
            if (ballY >= BOARD_HEIGHT - 1) {
                ballVY = -ballVY;
            }
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) {
                ballVX = -ballVX;
            }

            // Floor Collision
            if (ballY >= BALL_REPOSITION_Y) {
                lives--;

                if (lives <= 0) {
                    // Game Over
                    // No action for lives <= 0
                } else {
                    // Reposition Ball
                    ballX = BALL_REPOSITION_X;
                    ballY = BALL_REPOSITION_Y;
                }
            }

            // Paddle Collision
            if (ballY == BOARD_HEIGHT - 1 && Math.abs(paddleX - ballX) < 1) {
                ballVY = -ballVY;
            }

            // Brick Collision
            levelCleared = false;
            boolean brickRemoved = false;

            for (int i = 0; i < bricks.size(); ++i) {
                if (bricks.get(i).isColliding(ballX, ballY)) {
                    score += 100;
                    bricks.remove(i);
                    ballVY = -ballVY;
                    ballVX = -ballVX;
                    i--;
                    brickRemoved = true;
                }
            }

            if (bricks.size() == 0 && brickRemoved) {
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

            public boolean isColliding(int ballX, int ballY) {
                return ballY == y && Math.abs(x - ballX) < 1;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}