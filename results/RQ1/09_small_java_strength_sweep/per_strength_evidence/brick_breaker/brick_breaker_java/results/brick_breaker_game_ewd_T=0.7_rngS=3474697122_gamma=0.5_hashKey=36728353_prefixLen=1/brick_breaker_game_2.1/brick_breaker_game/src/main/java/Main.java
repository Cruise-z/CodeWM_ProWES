import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();

        // Optional safe demo
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);

        // Example of checking game state
        System.out.println("Score: " + engine.getScore());
        System.out.println("Lives: " + engine.getLives());
        System.out.println("Brick Count: " + engine.getBrickCount());
        System.out.println("Level Cleared: " + engine.isLevelCleared());
    }

    public static class Engine {

        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int PADDLE_Y = 8;
        private static final int BALL_START_X = 5;
        private static final int BALL_START_Y = 4;
        private static final int BALL_START_VX = 0;
        private static final int BALL_START_VY = 0;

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
            reset();
        }

        public void reset() {
            paddleX = BOARD_WIDTH / 2;
            ballX = BALL_START_X;
            ballY = BALL_START_Y;
            ballVX = BALL_START_VX;
            ballVY = BALL_START_VY;
            bricks = new ArrayList<>();
            score = 0;
            lives = 3;
            levelCleared = false;
        }

        public void setBall(int x, int y, int vx, int vy) {
            this.ballX = x;
            this.ballY = y;
            this.ballVX = vx;
            this.ballVY = vy;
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
            handleWallAndPaddle();

            // 5. Brick collision/removal
            boolean brickRemoved = handleBricks();

            // 6. Score update
            if (brickRemoved) {
                score += 100;
            }

            // 7. Level cleared state
            if (brickRemoved && bricks.isEmpty()) {
                levelCleared = true;
            } else {
                levelCleared = false;
            }
        }

        private void movePaddle(Move move) {
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            } else if (move == Move.RIGHT && paddleX < BOARD_WIDTH - 1) {
                paddleX++;
            }
        }

        private void handleWallAndPaddle() {
            // Handle left wall
            if (ballX <= 0) {
                ballVX = Math.abs(ballVX);
            }

            // Handle right wall
            if (ballX >= BOARD_WIDTH - 1) {
                ballVX = -Math.abs(ballVX);
            }

            // Handle top wall
            if (ballY <= 0) {
                ballVY = Math.abs(ballVY);
            }

            // Handle paddle collision
            if (ballY == PADDLE_Y - 1 && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY = -Math.abs(ballVY);
            }
        }

        private boolean handleBricks() {
            boolean brickRemoved = false;
            for (int i = 0; i < bricks.size(); i++) {
                Brick brick = bricks.get(i);
                if (ballX == brick.getX() && ballY == brick.getY()) {
                    if (brick.decrementDurability()) {
                        bricks.remove(i);
                        i--; // Adjust index as brick is removed
                        brickRemoved = true;
                    }
                    ballVY = -Math.abs(ballVY); // Reverse direction
                    break;
                }
            }
            return brickRemoved;
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball to a default position
            ballX = BALL_START_X;
            ballY = BALL_START_Y;
            ballVX = BALL_START_VX;
            ballVY = BALL_START_VY;

            // Reposition paddle to the center
            paddleX = BOARD_WIDTH / 2;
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

            public boolean decrementDurability() {
                durability--;
                return durability <= 0;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}