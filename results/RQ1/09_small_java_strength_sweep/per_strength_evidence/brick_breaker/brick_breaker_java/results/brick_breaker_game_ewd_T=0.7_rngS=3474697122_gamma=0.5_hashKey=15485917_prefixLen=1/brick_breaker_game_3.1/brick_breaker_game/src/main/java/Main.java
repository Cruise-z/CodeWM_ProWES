import java.util.ArrayList;
import java.util.List;

public class Main {

    public static class Engine {
        private int boardWidth = 10;
        private int boardHeight = 10;
        private int paddleX = 4;
        private int paddleY = 8;
        private int ballX = 4;
        private int ballY = 4;
        private int ballVX = 0;
        private int ballVY = 0;
        private List<int[]> bricks = new ArrayList<>();
        private int score = 0;
        private int lives = 3;
        private boolean levelCleared = false;

        public Engine() {
            // Constructor initializes the engine
        }

        public void reset() {
            paddleX = 4;
            ballX = 4;
            ballY = 4;
            ballVX = 0;
            ballVY = 0;
            clearBricks();
            score = 0;
            lives = 3;
            levelCleared = false;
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
            bricks.add(new int[]{x, y, durability});
        }

        public void tick(Move move) {
            // 1. Paddle move
            switch (move) {
                case LEFT:
                    if (paddleX > 0) {
                        paddleX--;
                    }
                    break;
                case RIGHT:
                    if (paddleX < boardWidth - 1) {
                        paddleX++;
                    }
                    break;
                case NONE:
                    // Do nothing
                    break;
            }

            // 2. Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3. Bottom loss check
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            // 4. Wall and paddle collisions
            handleWallAndPaddle();

            // 5. Brick collision/removal
            levelCleared = handleBricks();

            // 6. Score update
            // score is updated in handleBricks()
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = 4;
            ballY = 4;
            ballVX = 0;
            ballVY = 0;
        }

        private void handleWallAndPaddle() {
            // Handle top wall collision
            if (ballY <= 0) {
                ballVY = -ballVY;
                ballY = 0;
            }

            // Handle right and left wall collision
            if (ballX >= boardWidth || ballX < 0) {
                ballVX = -ballVX;
                ballX = ballX >= boardWidth ? boardWidth - 1 : 0;
            }

            // Handle paddle collision
            if (ballY == paddleY && Math.abs(ballX - paddleX) <= 1) {
                ballVY = -ballVY;
                ballY = paddleY - 1;
                // Adjust horizontal direction based on collision point
                int dx = ballX - paddleX;
                if (dx == -1) {
                    ballVX = -1;
                } else if (dx == 1) {
                    ballVX = 1;
                }
            }
        }

        private boolean handleBricks() {
            levelCleared = false;
            boolean brickRemoved = false;
            for (int i = 0; i < bricks.size(); i++) {
                int[] brick = bricks.get(i);
                int bx = brick[0];
                int by = brick[1];
                int bd = brick[2];

                // Check if ball collides with brick
                if (ballX >= bx - 0.5 && ballX <= bx + 0.5 && ballY >= by - 0.5 && ballY <= by + 0.5) {
                    brick[2] -= 1;
                    brickRemoved = true;
                    if (brick[2] <= 0) {
                        bricks.remove(i);
                        i--; // Adjust index after removal
                    }
                    ballVY = -ballVY;
                    score += 100;
                }
            }
            if (brickRemoved && bricks.isEmpty()) {
                levelCleared = true;
            }
            return levelCleared;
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

    public static class Move {
        public static final Move LEFT = new Move();
        public static final Move RIGHT = new Move();
        public static final Move NONE = new Move();
    }

    public static void main(String[] args) {
        // Safe, no-IO demo
        Engine engine = new Engine();
        engine.reset();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE); // Expected: score=100, lives=3, levelCleared=true, brickCount=0
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Move.NONE); // Expected: lives=2, score=0, levelCleared=false
    }
}