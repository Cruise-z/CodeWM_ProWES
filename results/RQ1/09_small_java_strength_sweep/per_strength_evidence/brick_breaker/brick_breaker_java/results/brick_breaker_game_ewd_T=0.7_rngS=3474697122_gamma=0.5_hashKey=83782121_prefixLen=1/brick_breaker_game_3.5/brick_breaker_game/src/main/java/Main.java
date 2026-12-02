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
            paddleX = 5; // Centered paddle at x=5, y=8
            paddleY = 8;
            ballX = 5;   // Default ball position and velocity
            ballY = 7;
            ballVX = 1;
            ballVY = -1;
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
            boolean brickRemoved = false;
            
            // 1. Paddle movement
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
                return; // Do not proceed with further collision checks
            }

            // 4. Wall collision
            if (ballX <= 0 || ballX >= 9) {
                ballVX *= -1; // Reflect off vertical walls
            }
            if (ballY <= 0) {
                ballVY *= -1; // Reflect off the top wall
            }

            // 5. Paddle collision
            if (ballY == 9 && Math.abs(paddleX - ballX) <= 1) {
                ballVY *= -1; // Reflect off the paddle
            }

            // 6. Brick collision
            for (int i = bricks.size() - 1; i >= 0; i--) {
                Brick brick = bricks.get(i);
                if (Math.abs(brick.getX() - ballX) <= 0 && Math.abs(brick.getY() - ballY) <= 0 && brick.getDurability() > 0) {
                    brick.setDurability(brick.getDurability() - 1);
                    score += 100;
                    if (brick.getDurability() <= 0) {
                        bricks.remove(i);
                        brickRemoved = true;
                    }
                }
            }

            // 7. Score update and level completion
            if (bricks.isEmpty() && brickRemoved) {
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

        private int score, lives, ballX, ballY, ballVX, ballVY, paddleX, paddleY;
        private boolean levelCleared;
        private final List<Brick> bricks = new ArrayList<>();

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition the ball and paddle to their default starting positions
            paddleX = 5; // Centered paddle at x=5, y=8
            paddleY = 8;
            ballX = 5;   // Default ball position and velocity
            ballY = 7;
            ballVX = 1;
            ballVY = -1;
            // Do not reset the score, lives, levelClear state
        }

        public static class Brick {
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

            public int getDurability() {
                return durability;
            }

            public void setDurability(int durability) {
                this.durability = durability;
            }

            private final int x;
            private final int y;
            private int durability;
        }
    }

    public static enum Move {
        LEFT, RIGHT, NONE
    }

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();

        // Optional safe demo: add a brick and move the ball to hit it
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);

        // Optionally, you can perform additional actions and print the state
        System.out.println("Score: " + engine.getScore());
        System.out.println("Lives: " + engine.getLives());
        System.out.println("Level Cleared: " + engine.isLevelCleared());
        System.out.println("Brick Count: " + engine.getBrickCount());

        // Another optional test: ball drop that decrements lives
        engine.reset();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Move.NONE);

        System.out.println("After bottom drop:");
        System.out.println("Score: " + engine.getScore());
        System.out.println("Lives: " + engine.getLives());
        System.out.println("Level Cleared: " + engine.isLevelCleared());
        System.out.println("Brick Count: " + engine.getBrickCount());

        // Return normally
    }
}