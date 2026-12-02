import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();

        // Example demo ticks
        engine.setBall(5, 4, 0, -1);
        engine.addBrick(5, 3, 1);
        engine.tick(Move.NONE); // Brick hit and remove, score becomes 100, level cleared

        engine.reset();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Move.NONE); // Ball drops, lives decrement
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int INITIAL_PADDDLE_X = 4;
        private static final int INITIAL_PADDDLE_Y = 8;
        private static final int INITIAL_BALL_X = 5;
        private static final int INITIAL_BALL_Y = 4;
        private static final int INITIAL_BALL_VX = 0;
        private static final int INITIAL_BALL_VY = -1;
        private static final int INITIAL_SCORE = 0;
        private static final int INITIAL_LIVES = 3;
        private static final int INITIAL_BRICK_COUNT = 0;
        private static final int INITIAL_BRICK_DAMAGE = 100;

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
        private int brickCount;

        public Engine() {
            reset();
        }

        public void reset() {
            paddleX = INITIAL_PADDDLE_X;
            paddleY = INITIAL_PADDDLE_Y;
            ballX = INITIAL_BALL_X;
            ballY = INITIAL_BALL_Y;
            ballVX = INITIAL_BALL_VX;
            ballVY = INITIAL_BALL_VY;
            bricks = new ArrayList<>();
            score = INITIAL_SCORE;
            lives = INITIAL_LIVES;
            levelCleared = false;
            brickCount = INITIAL_BRICK_COUNT;
        }

        public void setBall(int x, int y, int vx, int vy) {
            ballX = x;
            ballY = y;
            ballVX = vx;
            ballVY = vy;
        }

        public void clearBricks() {
            bricks.clear();
            brickCount = 0;
        }

        public void addBrick(int x, int y, int durability) {
            bricks.add(new Brick(x, y, durability));
            brickCount++;
        }

        public void tick(Move move) {
            levelCleared = false;

            // 1) Handle paddle moves
            applyPaddleMove(move);

            // 2) Advance ball
            applyBallMotion();

            // 3) Handle ball losing life by touching floor
            if (handleLossCondition()) return;

            // 4) Handle ball walls and paddle reflections
            handleWallAndPaddleCollisions();

            // 5) Handle ball bricks collision and remove bricks
            applyBrickCollisionHandling();

            // 6) Handle ball hit and remove bricks updating points and completed level flag
            applyScoreUpdatesAndLevelFlags();
        }

        private void applyPaddleMove(Move move) {
            switch (move) {
                case LEFT:
                    if (paddleX > 0) paddleX--;
                    break;
                case RIGHT:
                    if (paddleX < BOARD_WIDTH - 1) paddleX++;
                    break;
                case NONE:
                    // Do nothing
                    break;
            }
        }

        private void applyBallMotion() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private boolean handleLossCondition() {
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                levelCleared = false;
                repositionBallAndPaddleAfterLoss();
                return true;
            }
            return false;
        }

        private void handleWallAndPaddleCollisions() {
            // 4-a Left/right walls
            if (ballX <= 0 || ballX >= BOARD_WIDTH - 1) ballVX = -ballVX;

            // 4-b Top wall
            if (ballY <= 0) ballVY = -ballVY;

            // 4-c Paddle hits ball
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY = -ballVY;
            }
        }

        private void applyBrickCollisionHandling() {
            for (int i = 0; i < bricks.size(); i++) {
                Brick brick = bricks.get(i);
                if (ballX == brick.x && ballY == brick.y) {
                    // 5-a Hit -> Decrease Brick Strength by 1
                    brick.durability--;
                    // 5-b Breakage Occur When strength is negative then -> Increment points and remove bricks
                    if (brick.durability <= 0) {
                        bricks.remove(i);
                        levelCleared = initialClearOfLevelFlagDuringSameTick() && bricks.isEmpty();
                        score += INITIAL_BRICK_DAMAGE;
                        brickCount--;
                        break;
                    }
                }
            }
        }

        private void applyScoreUpdatesAndLevelFlags() {
            score += (levelCleared ? INITIAL_BRICK_DAMAGE : 0);
        }

        private boolean initialClearOfLevelFlagDuringSameTick() {
            return lives > 0 &&
                    ((initialClearOfLevelFlagDuringSameTick() && bricks.isEmpty()) || bricks.removeIf(brick -> brick.durability <= 0));
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = INITIAL_BALL_X;
            ballY = INITIAL_BALL_Y;
            ballVX = INITIAL_BALL_VX;
            ballVY = INITIAL_BALL_VY;
            paddleX = INITIAL_PADDDLE_X;
            paddleY = INITIAL_PADDDLE_Y;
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
            return brickCount;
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