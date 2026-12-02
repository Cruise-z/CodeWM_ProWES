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
            paddleX = 5; // Centered paddle at y=8
            paddleY = 8;
            ballX = 5; // Default ball position
            ballY = 7; // Above paddle
            ballVX = 0; // No initial horizontal velocity
            ballVY = -1; // Moves up initially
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
            if (durability > 0 && x >= 0 && x < boardWidth && y >= 0 && y < boardHeight) {
                bricks.add(new Brick(x, y, durability));
            }
        }

        public void tick(Move move) {
            // 1) Paddle move
            handlePaddleMove(move);

            // 2) Ball motion
            ballX += ballVX;
            ballY += ballVY;

            // 3) Bottom loss check
            if (ballY >= boardHeight) {
                lives--;
                if (lives >= 0) {
                    repositionBallAndPaddleAfterLoss();
                }
                return; // Early exit to prevent further processing
            }

            // 4) Wall and paddle collisions
            handleWallAndPaddleCollisions();

            // 5) Brick collision/removal
            boolean brickRemoved = handleBricks();

            // 6) Score update
            if (brickRemoved) {
                score += 100;
                if (bricks.isEmpty()) {
                    levelCleared = true;
                }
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

        private void handlePaddleMove(Move move) {
            if (move == Move.LEFT && paddleX > 0) {
                paddleX--;
            } else if (move == Move.RIGHT && paddleX < boardWidth - paddleWidth) {
                paddleX++;
            }
        }

        private void handleWallAndPaddleCollisions() {
            // Left wall collision
            if (ballX <= 0) {
                ballX = 0;
                ballVX *= -1;
            }

            // Right wall collision
            if (ballX >= boardWidth - 1) {
                ballX = boardWidth - 1;
                ballVX *= -1;
            }

            // Top wall collision
            if (ballY <= 0) {
                ballY = 0;
                ballVY *= -1;
            }

            // Paddle collision
            if (ballY == paddleY) {
                if (ballX >= paddleX && ballX <= paddleX + paddleWidth) {
                    ballVY *= -1; // Reverse direction
                    // Calculate new X velocity based on collision position
                    ballVX += (ballX - paddleX - paddleWidth / 2);
                    // Clamp ballVX to reasonable limits
                    ballVX = Math.max(-maxVelocity, Math.min(maxVelocity, ballVX));
                }
            }
        }

        private boolean handleBricks() {
            boolean brickRemoved = false;
            for (int i = bricks.size() - 1; i >= 0; i--) {
                Brick brick = bricks.get(i);
                if (ballY == brick.y && Math.abs(ballX - brick.x) < 1) {
                    // Simplified collision logic: ball intersects brick horizontally
                    ballVY *= -1; // Reverse direction
                    brick.durability--;

                    if (brick.durability <= 0) {
                        bricks.remove(i);
                        brickRemoved = true;
                    }
                }
            }
            return brickRemoved;
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reset ball above paddle with no velocity
            ballX = paddleX + paddleWidth / 2;
            ballY = paddleY - 1;
            ballVX = 0;
            ballVY = -1;
            // Do not reset lives, score, levelCleared here
        }

        private static final int boardWidth = 10;
        private static final int boardHeight = 10;
        private static final int paddleWidth = 1; // Simplified paddle width as single point
        private static final int maxVelocity = 1; // Maximum ball velocity
        private int paddleX, paddleY, ballX, ballY, ballVX, ballVY, score, lives;
        private boolean levelCleared;
        private final List<Brick> bricks = new ArrayList<>();
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }

    public static void main(String[] args) {
        Engine engine = new Engine();
        // Optional safe demo: clearBricks(), setBall(safe), tick(NONE)
        engine.reset();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Move.NONE);
    }

    private static class Brick {
        public int x;
        public int y;
        public int durability;

        public Brick(int x, int y, int durability) {
            this.x = x;
            this.y = y;
            this.durability = durability;
        }
    }
}