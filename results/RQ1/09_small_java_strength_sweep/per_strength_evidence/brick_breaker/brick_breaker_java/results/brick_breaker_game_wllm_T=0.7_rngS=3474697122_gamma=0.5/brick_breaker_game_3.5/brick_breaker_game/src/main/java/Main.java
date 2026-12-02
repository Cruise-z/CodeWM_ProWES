import java.util.ArrayList;
import java.util.List;

class Main {
    public static class Engine {
        private static final int BOARD_WIDTH = 10;
        private static final int BOARD_HEIGHT = 10;
        private static final int INITIAL_PADDLE_X = 4;
        private static final int INITIAL_PADDLE_Y = 8;
        private static final int INITIAL_BALL_X = 4;
        private static final int INITIAL_BALL_Y = 7;
        private static final int INITIAL_BALL_VX = 0;
        private static final int INITIAL_BALL_VY = -1;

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
            bricks = new ArrayList<>();
            reset();
        }

        public void reset() {
            ballX = INITIAL_BALL_X;
            ballY = INITIAL_BALL_Y;
            ballVX = INITIAL_BALL_VX;
            ballVY = INITIAL_BALL_VY;
            paddleX = INITIAL_PADDLE_X;
            paddleY = INITIAL_PADDLE_Y;
            score = 0;
            lives = 3;
            levelCleared = false;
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

        public void tick(Main.Move move) {
            levelCleared = false;

            // 1. Paddle move
            if (move == Main.Move.LEFT) {
                if (paddleX > 0) {
                    paddleX--;
                }
            } else if (move == Main.Move.RIGHT) {
                if (paddleX < BOARD_WIDTH - 2) {
                    paddleX++;
                }
            }

            // 2. Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3. Bottom loss check (ballY >= 10) decrements lives and returns without calling public reset()
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4. Wall (left/right/top) and paddle collisions
            if (ballX < 0 || ballX >= BOARD_WIDTH || ballY == 0) {
                // Reverse horizontal or top wall collision
                if (ballX < 0) ballX *= -1; // Reflect off left wall
                if (ballX >= BOARD_WIDTH) ballX = (BOARD_WIDTH - 1) - (ballX - BOARD_WIDTH); // Reflect off right wall
                if (ballY == 0) ballVY *= -1; // Reflect off top wall
            }
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 2) {
                // Paddle collision
                ballVY *= -1; // Reflect off paddle
            }

            // 5. Brick collision/removal
            List<Brick> bricksToRemove = new ArrayList<>();
            for (Brick brick : bricks) {
                if (ballY == brick.y - 1 && ballX >= brick.x && ballX <= brick.x + 2) {
                    // Top of brick collision
                    ballVY *= -1; // Reflect off top of brick
                    if (brick.durability > 0) {
                        brick.durability--;
                        if (brick.durability == 0) {
                            bricksToRemove.add(brick);
                            score += 100;
                        }
                    } else {
                        bricksToRemove.add(brick);
                    }
                }
            }
            bricks.removeAll(bricksToRemove);

            // 6. Score update (+100 per removed brick in this tick)
            if (!bricksToRemove.isEmpty()) {
                levelCleared = bricks.size() == 0; // Check if all bricks are removed in this tick
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = INITIAL_BALL_X;
            ballY = INITIAL_BALL_Y;
            ballVX = INITIAL_BALL_VX;
            ballVY = INITIAL_BALL_VY;
            paddleX = INITIAL_PADDLE_X;
            paddleY = INITIAL_PADDLE_Y;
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
    }

    public enum Move {
        LEFT,
        RIGHT,
        NONE
    }

    public static void main(String[] args) {
        // Start a safe, no-IO demo and returns normally without exceptions
        // Example of how the game might work internally
        Engine engine = new Engine();
        engine.reset();

        // Optional safe demo with one tick and print results
        engine.setBall(5, 4, 0, -1); // Place ball above a single brick
        engine.addBrick(5, 3, 1);      // Place a single durable brick
        engine.tick(Move.NONE);         // Perform one tick

        System.out.println("Score: " + engine.getScore());
        System.out.println("Lives: " + engine.getLives());
        System.out.println("Bricks Left: " + engine.getBrickCount());
        System.out.println("Level Cleared: " + engine.isLevelCleared());

        // Another tick to drop the ball
        engine.reset();                    // Reset the game state
        engine.setBall(5, 9, 0, 1);      // Place ball at the bottom
        engine.tick(Move.NONE);          // Perform one tick

        System.out.println("Score after ball drop: " + engine.getScore());
        System.out.println("Lives after ball drop: " + engine.getLives());
        System.out.println("Bricks Left: " + engine.getBrickCount());
        System.out.println("Level Cleared: " + engine.isLevelCleared());
    }
}