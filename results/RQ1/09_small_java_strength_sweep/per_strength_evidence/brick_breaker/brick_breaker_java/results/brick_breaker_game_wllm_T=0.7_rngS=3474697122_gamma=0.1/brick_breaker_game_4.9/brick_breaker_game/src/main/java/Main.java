
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();

        // Example demo ticks
        engine.setBall(5, 4, 0, -1);
        engine.addBrick(5, 3, 1);
        engine.tick(Main.Move.NONE); // Brick hit and remove, score becomes 100, level cleared

        engine.reset();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Main.Move.NONE); // Ball drops, lose a life
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int INITIAL_LIVES = 3;
        private static final int INITIAL_SCORE = 0;
        private static final int INITIAL_BRICK_COUNT = 0;
        private static final int INITIAL_PADDLE_X = 4; // Center of 10 units, which is [0..9]
        private static final int INITIAL_PADDLE_Y = 8;
        private static final int INITIAL_BALL_X = 4; // Example center initial condition
        private static final int INITIAL_BALL_Y = 6;
        private static final int INITIAL_BALL_VX = 1; // Example small initial condition
        private static final int INITIAL_BALL_VY = 1;
        private static final int SCORE_PER_BRICK = 100;

        private int paddleX;
        private int paddleY;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private int score;
        private int lives;
        private boolean levelCleared;
        private List<Brick> bricks;

        public Engine() {
            reset();
        }

        public void reset() {
            paddleX = INITIAL_PADDLE_X;
            paddleY = INITIAL_PADDLE_Y;
            ballX = INITIAL_BALL_X;
            ballY = INITIAL_BALL_Y;
            ballVX = INITIAL_BALL_VX;
            ballVY = INITIAL_BALL_VY;
            score = INITIAL_SCORE;
            lives = INITIAL_LIVES;
            levelCleared = false;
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
            levelCleared = false;
        }

        public void addBrick(int x, int y, int durability) {
            bricks.add(new Brick(x, y, durability));
        }

        public void tick(Move move) {
            applyPaddleMove(move);
            applyBallMotion();
            applyBottomCheckAndLoss();
            applyCollisions();
            applyScoreUpdatesAndLevelCompletion();
        }

        private void applyPaddleMove(Move move) {
            switch (move) {
                case LEFT:
                    if (paddleX > 0) {
                        paddleX--;
                    }
                    break;
                case RIGHT:
                    if (paddleX < BOARD_WIDTH - 1) {
                        paddleX++;
                    }
                    break;
                case NONE:
                    // No paddle movement needed
                    break;
            }
        }

        private void applyBallMotion() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private void applyBottomCheckAndLoss() {
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                levelCleared = false;
                repositionBallAndPaddleAfterLoss();
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = INITIAL_BALL_X;
            ballY = INITIAL_BALL_Y;
            ballVX = Math.abs(ballVX);
            ballVY = Math.abs(ballVY);
            paddleX = INITIAL_PADDLE_X;
            paddleY = INITIAL_PADDLE_Y;
        }

        private void applyCollisions() {
            applyWallCollisions();
            applyPaddleCollision();
            applyBrickCollision();
        }

        private void applyWallCollisions() {
            // Left and right walls
            if (ballX <= 0 || ballX >= (BOARD_WIDTH - 1)) {
                ballVX *= -1;
            }
            // Top wall
            if (ballY <= 0) {
                ballVY *= -1;
            }
        }

        private void applyPaddleCollision() {
            if (ballY == paddleY && ballX >= paddleX - 1 && ballX <= paddleX + 1) {
                // Simple bounce, reflect ball upwards
                ballVY *= -1;
            }
        }

        private void applyBrickCollision() {
            for (int i = 0; i < bricks.size(); ) {
                Brick brick = bricks.get(i);
                if (ballX >= brick.getX() && ballX <= brick.getX() &&
                    ballY >= brick.getY() && ballY <= brick.getY()) {
                    // Ball is intersecting with the brick
                    // Remove durability from brick
                    brick.hit();
                    // Increase the score if durability goes to zero
                    if (brick.isDestroyed()) {
                        bricks.remove(i);
                        score += SCORE_PER_BRICK;
                        levelCleared = checkForLevelClearance(); // True if no bricks left, else false
                    } else {
                        i++; // Increment only if no brick was destroyed
                    }
                    // Reflect ball
                    ballVY *= -1;
                } else {
                    i++;
                }
            }
        }

        private boolean checkForLevelClearance() {
            return bricks.isEmpty();
        }

        private void applyScoreUpdatesAndLevelCompletion() {
            // Additional scoring and leveling updates are applied upon collisions or brick destruction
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

            public int getX() {
                return x;
            }

            public int getY() {
                return y;
            }

            public void hit() {
                this.durability--;
            }

            public boolean isDestroyed() {
                return this.durability <= 0;
            }
        }
    }

    public enum Move {
        LEFT,
        RIGHT,
        NONE
    }
}