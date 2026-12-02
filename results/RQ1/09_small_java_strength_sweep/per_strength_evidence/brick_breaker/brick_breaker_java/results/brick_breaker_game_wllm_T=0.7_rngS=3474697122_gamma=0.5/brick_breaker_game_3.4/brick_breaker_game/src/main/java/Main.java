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

        public void tick(Move move) {
            levelCleared = false;

            // 1. Paddle move
            if (move == Move.LEFT) {
                if (paddleX > 0) {
                    paddleX--;
                }
            } else if (move == Move.RIGHT) {
                if (paddleX < BOARD_WIDTH - 2) {
                    paddleX++;
                }
            }

            // 2. Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3. Bottom loss check
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4. Handle walls, ceiling, and paddle collisions
            if (ballX < 0 || ballX >= BOARD_WIDTH) {
                ballVX *= -1; // Horizontal bounce
            }
            if (ballY < 0) {
                ballVY *= -1; // Vertical bounce
            }
            if (ballY == paddleY && ballX >= paddleX && ballX < paddleX + 2) {
                ballVY *= -1; // Paddle collision
            }

            // 5. Handle bricks
            List<Brick> bricksToRemove = new ArrayList<>();
            for (Brick brick : bricks) {
                if (ballY == brick.y - 1 && ballX >= brick.x && ballX <= brick.x + 1) {
                    // Top collision
                    brick.durability--;
                    if (brick.durability <= 0) {
                        bricksToRemove.add(brick);
                    } else {
                        levelCleared = bricks.size() == 0; // Check for level cleared if durability is not 0
                    }
                    ballVY *= -1; // Vertical bounce
                } else if (ballY == brick.y + 1 && ballX >= brick.x && ballX <= brick.x + 1) {
                    // Bottom collision
                    brick.durability--;
                    if (brick.durability <= 0) {
                        bricksToRemove.add(brick);
                    } else {
                        levelCleared = bricks.size() == 0; // Check for level cleared if durability is not 0
                    }
                    ballVY *= -1; // Vertical bounce
                } else if (ballY >= brick.y - 1 && ballY <= brick.y + 1 && ballX == brick.x - 1) {
                    // Left collision
                    brick.durability--;
                    if (brick.durability <= 0) {
                        bricksToRemove.add(brick);
                    } else {
                        levelCleared = bricks.size() == 0; // Check for level cleared if durability is not 0
                    }
                    ballVX *= -1; // Horizontal bounce
                } else if (ballY >= brick.y - 1 && ballY <= brick.y + 1 && ballX == brick.x + 2) {
                    // Right collision
                    brick.durability--;
                    if (brick.durability <= 0) {
                        bricksToRemove.add(brick);
                    } else {
                        levelCleared = bricks.size() == 0; // Check for level cleared if durability is not 0
                    }
                    ballVX *= -1; // Horizontal bounce
                }
            }
            bricks.removeAll(bricksToRemove);

            if (!bricksToRemove.isEmpty()) {
                score += bricksToRemove.size() * 100; // Increase score for each brick destroyed
                levelCleared = bricks.size() == 0; // Check for level cleared after removing bricks
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = INITIAL_BALL_X;
            ballY = INITIAL_BALL_Y;
            ballVX = INITIAL_BALL_VX;
            ballVY = INITIAL_BALL_VY;
            paddleX = INITIAL_PADDLE_X;
            paddleY = INITIAL_PADDLE_Y;
            levelCleared = false;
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
        private final int x;
        private final int y;
        private int durability;

        public Brick(int x, int y, int durability) {
            this.x = x;
            this.y = y;
            this.durability = durability;
        }
    }

    public static enum Move {
        LEFT,
        RIGHT,
        NONE
    }

    public static void main(String[] args) {
        // A safe, no-IO demo path and returns without exceptions
        // This can be expanded in the future with additional demo steps.
        // For now, we simply create an engine and call reset.
        Engine engine = new Engine();
        engine.reset();

        // Example of adding bricks and setting ball
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);

        // Perform one tick
        engine.tick(Move.NONE);

        // Print out state for demonstration
        System.out.println("Score: " + engine.getScore());
        System.out.println("Lives: " + engine.getLives());
        System.out.println("Bricks remaining: " + engine.getBrickCount());
        System.out.println("Level cleared: " + engine.isLevelCleared());

        // Additional checks for level completion
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Move.NONE);
        System.out.println("Score after ball drop: " + engine.getScore());
        System.out.println("Lives after ball drop: " + engine.getLives());
        System.out.println("Bricks remaining after ball drop: " + engine.getBrickCount());
        System.out.println("Level cleared after ball drop: " + engine.isLevelCleared());
    }
}