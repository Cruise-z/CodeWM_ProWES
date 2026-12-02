import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        // Safe demo: clear bricks, set a safe ball, and tick with no move
        engine.clearBricks();
        engine.setBall(5, 5, 1, 1);
        engine.tick(Move.NONE);
        // The main method should return normally without exceptions
    }

    public static class Engine {
        private int boardWidth = 10;
        private int boardHeight = 10;
        private int paddleX = 5;
        private int paddleY = 8;
        private int ballX = 5;
        private int ballY = 5;
        private int ballVX = 1;
        private int ballVY = 1;
        private List<Brick> bricks = new ArrayList<>();
        private int score = 0;
        private int lives = 3;
        private boolean levelCleared = false;

        public Engine() {
            // Constructs a new Engine with internal defaults
        }

        public void reset() {
            // Initializes a new game
            score = 0;
            lives = 3;
            levelCleared = false;
            paddleX = 5;
            ballX = 5;
            ballY = 5;
            ballVX = 1;
            ballVY = 1;
            bricks.clear();
        }

        public void setBall(int x, int y, int vx, int vy) {
            // Deterministically sets ball position and integer velocity for fixtures
            ballX = x;
            ballY = y;
            ballVX = vx;
            ballVY = vy;
        }

        public void clearBricks() {
            // Removes all bricks
            bricks.clear();
        }

        public void addBrick(int x, int y, int durability) {
            // Adds a brick at integer grid coordinates with integer durability
            bricks.add(new Brick(x, y, durability));
        }

        public void tick(Move move) {
            // Performs one discrete tick
            // 1) paddle move
            movePaddle(move);
            // 2) ball motion
            moveBall();
            // 3) bottom loss check
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }
            // 4) wall and paddle collisions
            handleWallAndPaddleCollisions();
            // 5) brick collision/removal
            int removedBricks = handleBricks();
            // 6) score update
            score += removedBricks * 100;
            // 7) levelCleared update
            levelCleared = removedBricks > 0 && bricks.isEmpty();
        }

        private void movePaddle(Move move) {
            switch (move) {
                case LEFT:
                    if (paddleX > 0) paddleX--;
                    break;
                case RIGHT:
                    if (paddleX < boardWidth - 1) paddleX++;
                    break;
                case NONE:
                    // Paddle stays
                    break;
            }
        }

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private void handleWallAndPaddleCollisions() {
            // Left and Right walls
            if (ballX < 0 || ballX >= boardWidth) {
                ballVX = -ballVX;
            }
            // Top wall
            if (ballY < 0) {
                ballVY = -ballVY;
            }
            // Paddle collision
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY = -ballVY;
            }
        }

        private int handleBricks() {
            int removedBricks = 0;
            for (int i = bricks.size() - 1; i >= 0; i--) {
                Brick brick = bricks.get(i);
                if (brick.getX() == ballX && brick.getY() == ballY) {
                    brick.decreaseDurability();
                    if (brick.getDurability() <= 0) {
                        bricks.remove(brick);
                        removedBricks++;
                    }
                    ballVY = -ballVY;
                }
            }
            return removedBricks;
        }

        private void repositionBallAndPaddleAfterLoss() {
            // Reposition ball and paddle to safe positions
            ballX = 5;
            ballY = 5;
            ballVX = 1;
            ballVY = 1;
            paddleX = 5;
        }

        public int getScore() {
            // Returns the current score
            return score;
        }

        public int getLives() {
            // Returns the remaining lives
            return lives;
        }

        public boolean isLevelCleared() {
            // Returns true only if a brick was removed and brick count reaches zero in the same tick
            return levelCleared;
        }

        public int getBrickCount() {
            // Returns the current number of bricks
            return bricks.size();
        }

        private static class Brick {
            private int x;
            private int y;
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

            public int getDurability() {
                return durability;
            }

            public void decreaseDurability() {
                durability--;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}