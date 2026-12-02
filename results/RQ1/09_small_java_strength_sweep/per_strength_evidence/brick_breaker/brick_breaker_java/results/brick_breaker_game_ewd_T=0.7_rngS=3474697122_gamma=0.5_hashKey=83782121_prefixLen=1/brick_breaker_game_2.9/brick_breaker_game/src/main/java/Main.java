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
            updateBallPosition();
            // 3) Bottom loss check
            if (isBallBelowBottom()) {
                handleBottomCollision();
                return; // Do not proceed with further checks if ball goes below
            }
            // 4) Wall (left/right/top) and paddle collisions
            handleWallAndPaddleCollisions();
            // 5) Brick collision/removal
            boolean brickRemoved = handleBricks();
            // 6) Score update (+100 per removed brick in this tick)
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
            } else if (move == Move.RIGHT && paddleX < boardWidth - 1) {
                paddleX++;
            }
        }

        private void updateBallPosition() {
            ballX += ballVX;
            ballY += ballVY;
            if (ballX < 0 || ballX >= boardWidth) {
                ballVX *= -1; // Reflect off vertical walls
            }
            if (ballY < 0) {
                ballVY *= -1; // Reflect off top wall
            }
        }

        private boolean isBallBelowBottom() {
            return ballY >= boardHeight;
        }

        private void handleBottomCollision() {
            lives--;
            if (lives >= 0) {
                repositionBallAndPaddleAfterLoss();
            }
            // Do not call reset() here; keep levelCleared and score
        }

        private void handleWallAndPaddleCollisions() {
            // Left or Right wall reflection
            if (ballX <= 0 || ballX >= boardWidth - 1) {
                ballVX *= -1;
            }
            // Top wall reflection
            if (ballY <= 0) {
                ballVY *= -1;
            }
            // Paddle collision
            if (ballY == paddleY) {
                if (Math.abs(ballX - paddleX) <= 1) {
                    ballVY *= -1; // Reflect off paddle
                }
            }
        }

        private boolean handleBricks() {
            boolean brickRemoved = false;
            for (int i = bricks.size() - 1; i >= 0; i--) {
                Brick brick = bricks.get(i);
                if (isBallHittingBrick(brick)) {
                    brick.durability--;
                    if (brick.durability <= 0) {
                        bricks.remove(i);
                        brickRemoved = true;
                    }
                }
            }
            return brickRemoved;
        }

        private boolean isBallHittingBrick(Brick brick) {
            return ballX >= brick.x && ballX <= brick.x + 1 && ballY == brick.y;
        }

        private void repositionBallAndPaddleAfterLoss() {
            paddleX = 5; // Reset to center
            paddleY = 8;
            ballX = 5; // Above paddle
            ballY = 7;
            ballVX = 0; // No initial horizontal velocity
            ballVY = -1; // Moves up initially
        }

        private static final int boardWidth = 10;
        private static final int boardHeight = 10;

        private int score = 0;
        private int lives = 3;
        private boolean levelCleared = false;
        private int paddleX;
        private int paddleY;
        private int ballX;
        private int ballY;
        private int ballVX;
        private int ballVY;
        private final List<Brick> bricks = new ArrayList<>();
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Move.NONE);
        System.out.println("Lives remaining: " + engine.getLives()); // Should print 2
        System.out.println("Score: " + engine.getScore()); // Should print 0

        engine.reset();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);
        System.out.println("Lives remaining: " + engine.getLives()); // Should print 3
        System.out.println("Score: " + engine.getScore()); // Should print 100
        System.out.println("Level cleared: " + engine.isLevelCleared()); // Should print true
        System.out.println("Bricks remaining: " + engine.getBrickCount()); // Should print 0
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