import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Start a safe, no-IO demo and return normally without exceptions
        Engine engine = new Engine();
        engine.reset();

        // Optional safe demo ticks
        engine.setBall(5, 4, 0, -1);
        engine.addBrick(5, 3, 1);
        engine.tick(Move.NONE);

        // No IO or external interaction
    }

    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int INITIAL_LIVES = 3;
        private static final int INITIAL_SCORE = 0;
        private static final int INITIAL_PADDLE_POSITION_X = 4; // Center
        private static final int INITIAL_PADDLE_POSITION_Y = 8;
        private static final int INITIAL_BALL_POSITION_X = 5;
        private static final int INITIAL_BALL_POSITION_Y = 9;
        private static final int INITIAL_BALL_VELOCITY_X = 0;
        private static final int INITIAL_BALL_VELOCITY_Y = -1;

        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private int paddleX;
        private int paddleY;
        private int score;
        private int lives;
        private boolean levelCleared;
        private List<Brick> bricks;

        public Engine() {
            reset();
        }

        public void reset() {
            ballX = INITIAL_BALL_POSITION_X;
            ballY = INITIAL_BALL_POSITION_Y;
            ballVX = INITIAL_BALL_VELOCITY_X;
            ballVY = INITIAL_BALL_VELOCITY_Y;
            paddleX = INITIAL_PADDLE_POSITION_X;
            paddleY = INITIAL_PADDLE_POSITION_Y;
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
            levelCleared = false;

            // 1) Move the paddle
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            } else if (move == Move.RIGHT && paddleX < BOARD_WIDTH - 1) {
                paddleX++;
            }

            // 2) Move the ball
            ballX += ballVX;
            ballY += ballVY;

            // 3) Check for bottom-crossing life loss
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4) Handle walls and paddle collisions
            handleWallCollisions();
            handlePaddleCollision();

            // 5) Handle brick collisions
            levelCleared = handleBricks();

            // 6) Update score if bricks were removed
            if (levelCleared) {
                score += 100 * bricks.size();
            }
        }

        private void handleWallCollisions() {
            if (ballX < 0 || ballX >= BOARD_WIDTH) {
                ballVX *= -1; // Reflect off left/right walls
            }
            if (ballY == 0) {
                ballVY *= -1; // Reflect off top wall
            }
        }

        private void handlePaddleCollision() {
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY *= -1; // Reflect off paddle
            }
        }

        private boolean handleBricks() {
            for (int i = bricks.size() - 1; i >= 0; i--) {
                Brick brick = bricks.get(i);
                if (ballY == brick.y && ballX >= brick.x && ballX <= brick.x + 1) {
                    if (brick.durability > 0) {
                        brick.durability--;
                    }
                    if (brick.durability == 0) {
                        bricks.remove(brick);
                    }
                    return bricks.isEmpty();
                }
            }
            return false;
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = INITIAL_BALL_POSITION_X;
            ballY = INITIAL_BALL_POSITION_Y;
            ballVX = INITIAL_BALL_VELOCITY_X;
            ballVY = INITIAL_BALL_VELOCITY_Y;
            paddleX = INITIAL_PADDLE_POSITION_X;
            paddleY = INITIAL_PADDLE_POSITION_Y;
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
        LEFT,
        RIGHT,
        NONE
    }
}