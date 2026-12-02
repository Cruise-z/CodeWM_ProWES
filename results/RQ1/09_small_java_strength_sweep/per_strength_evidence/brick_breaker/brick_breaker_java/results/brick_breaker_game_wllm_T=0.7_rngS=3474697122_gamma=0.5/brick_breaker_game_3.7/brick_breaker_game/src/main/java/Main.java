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

            // 3. Bottom loss check (ballY >= 10) decrement lives without calling public reset(),
            if (ballY >= BOARD_HEIGHT) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }
            // 4. Wall (left/right/top) and paddle collisions
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                // Collision with paddle
                ballVY *= -1;
            }
            if (ballY == 0) {
                // Collision with top wall
                ballVY *= -1;
            }
            if (ballX < 0 || ballX >= BOARD_WIDTH) {
                // Collision with side walls
                ballVX *= -1;
            }
            // 5. Brick collision
            List<Integer> bricksToRemove = new ArrayList<>();
            for (int i = 0; i < bricks.size(); ++i) {
                Brick brick = bricks.get(i);
                if (ballY == brick.y - 1 && ballX >= brick.x && ballX <= brick.x + 1) {
                    // Collision from top
                    ballVY *= -1;
                    if (brick.durability > 0) {
                        brick.durability--;
                    } else {
                        bricksToRemove.add(i);
                    }
                } else if (ballY == brick.y + 1 && ballX >= brick.x && ballX <= brick.x + 1) {
                    // Collision from bottom
                    ballVY *= -1;
                    if (brick.durability > 0) {
                        brick.durability--;
                    } else {
                        bricksToRemove.add(i);
                    }
                } else if (ballY >= brick.y && ballY <= brick.y + 1 && ballX == brick.x + 2) {
                    // Collision from right side
                    ballVX *= -1;
                    if (brick.durability > 0) {
                        brick.durability--;
                    } else {
                        bricksToRemove.add(i);
                    }
                } else if (ballY >= brick.y && ballY <= brick.y + 1 && ballX == brick.x - 1) {
                    // Collision from left side
                    ballVX *= -1;
                    if (brick.durability > 0) {
                        brick.durability--;
                    } else {
                        bricksToRemove.add(i);
                    }
                }
            }
            if (!bricksToRemove.isEmpty()) {
                bricksToRemove.sort((a, b) -> b - a);
                for (int index : bricksToRemove) {
                    bricks.remove(index);
                }
                score += bricksToRemove.size() * 100;
                if (bricks.isEmpty()) {
                    levelCleared = true;
                }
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

    public static enum Move {
        LEFT,
        RIGHT,
        NONE
    }

    public static void main(String[] args) {
        // Safe, no-IO demo that returns normally without exceptions
        Main.Engine engine = new Engine();
        engine.reset();

        // Optional demo ticks
        engine.setBall(5, 4, 0, -1);
        engine.addBrick(5, 3, 1);
        engine.tick(Main.Move.NONE);
        System.out.println("Score after first tick: " + engine.getScore());
        System.out.println("Lives after first tick: " + engine.getLives());
        System.out.println("Brick count after first tick: " + engine.getBrickCount());

        engine.setBall(5, 9, 0, 1);
        engine.tick(Main.Move.NONE);
        System.out.println("Score after second tick: " + engine.getScore());
        System.out.println("Lives after second tick: " + engine.getLives());
        System.out.println("Brick count after second tick: " + engine.getBrickCount());

        // End of demo; ensure no persistent state is left behind that could affect subsequent tests
    }
}