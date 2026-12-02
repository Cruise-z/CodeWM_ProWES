import java.util.ArrayList;
import java.util.List;

public class Main {

    public static enum Move {
        LEFT, RIGHT, NONE
    }

    public static class Engine {

        private final int boardWidth = 10;
        private final int boardHeight = 10;

        private int paddleX = 5; // Center of the board (10x10)
        private final int paddleY = 8; // Paddle always at y=8
        private int ballX = 5;
        private int ballY = 9;
        private int ballVX = 0;
        private int ballVY = 0;

        private List<int[]> bricks; // Each brick is represented as an int array [x, y, durability]
        private int score;
        private int lives;
        private boolean levelCleared;

        public Engine() {
            reset();
        }

        public void reset() {
            paddleX = 5;
            score = 0;
            lives = 3;
            levelCleared = false;
            bricks.clear();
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
            bricks.add(new int[]{x, y, durability});
        }

        public void tick(Move move) {
            // 1. Paddle move
            if (move == Move.LEFT) {
                if (paddleX > 0) paddleX -= 1;
            } else if (move == Move.RIGHT) {
                if (paddleX < boardWidth - 1) paddleX += 1;
            }

            // 2. Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3. Check for ball bottom boundary crossing
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4. Wall, top, and paddle collisions
            if (ballX < 0 || ballX >= boardWidth) {
                ballVX = -ballVX;
            }
            if (ballY <= 0) { // Top boundary reflection
                ballVY = -ballVY;
            } else if (ballY == 8 && ballX >= paddleX - 1 && ballX <= paddleX + 1) { // Paddle reflection
                ballVY = -(ballVY);
                if (ballX == paddleX) { ballVX = 0; }
                if (ballX == paddleX - 1) { ballVX = -(Math.abs(ballVX)); }
                if (ballX == paddleX + 1) { ballVX = Math.abs(ballVX); }
            }

            // 5. Brick collision
            List<int[]> collidedBricks = new ArrayList<>();
            for (int[] brick : bricks) {
                int bx = brick[0];
                int by = brick[1];

                if (ballX == bx && ballY == by) {  // Simplistic collision
                    score += 100;
                    collidedBricks.add(brick);
                    levelCleared = bricks.isEmpty() && !levelCleared;

                    break; // Assuming only one brick can be hit per tick
                }
            }

            bricks.removeAll(collidedBricks);

            // 6. Score update and level completion check handled in collision
        }

        private void repositionBallAndPaddleAfterLoss() {
            paddleX = 5;
            paddleY = 8;
            setBall(5, 9, 0, -1); // Ball repositioned above center
            // No lives are assigned back in this method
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

    public static void main(String[] args) {
        // Safe, no-IO demo
        Engine engine = new Engine();

        engine.addBrick(5, 3, 1); // One brick in center
        engine.setBall(5, 4, 0, -1); // Ball positioned above brick moving downward
        engine.tick(Move.NONE); // Collision with brick in next frame
    }
}