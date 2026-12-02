import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Engine engine = new Engine();
        engine.reset();
        
        // Optional safe demo:
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Move.NONE);
    }

    public static class Engine {
        private int boardWidth = 10;
        private int boardHeight = 10;
        private int paddleX = 5; // Centered at y=8
        private int ballX = 5;  // Safe default x
        private int ballY = 7;  // Safe default y just above the paddle
        private int ballVX = 0; // Safe default vx
        private int ballVY = -1;// Safe default vy upwards
        private List<Brick> bricks = new ArrayList<>();
        private int score = 0;
        private int lives = 3;
        private boolean levelCleared = false;
        private int brickCount = 0;

        public Engine() {}

        public void reset() {
            paddleX = 5;
            ballX = 5;
            ballY = 7;
            ballVX = 0;
            ballVY = -1;
            score = 0;
            lives = 3;
            levelCleared = false;
            bricks.clear();
            brickCount = 0;
        }

        public void setBall(int x, int y, int vx, int vy) {
            ballX = x;
            ballY = y;
            ballVX = vx;
            ballVY = vy;
        }

        public void clearBricks() {
            bricks.clear();
            brickCount = 0;
        }

        public void addBrick(int x, int y, int durability) {
            bricks.add(new Brick(x, y, durability));
            brickCount++;
        }

        public void tick(Move move) {
            levelCleared = false;
            movePaddle(move);
            moveBall();
            
            if (ballY >= boardHeight) {
                lives--;
                if (lives <= 0) {
                    lives = 0; // Ensure lives don't go below 0
                }
                repositionBallAndPaddleAfterLoss();
                return;
            }

            handleWallAndPaddleCollisions();
            handleBricks();

            if (brickCount == 0) {
                levelCleared = true;
            }
        }

        private void movePaddle(Move move) {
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
        }

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;

            // Handle horizontal bounds
            if (ballX <= 0 || ballX >= boardWidth) {
                ballVX = -ballVX;
            }

            // Handle vertical top bound
            if (ballY < 0) {
                ballVY = -ballVY;
            }
        }

        private void handleWallAndPaddleCollisions() {
            // Handle vertical bottom bound is handled separately in tick()
            
            // Handle paddle collision
            if (ballY == 8 && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY = -ballVY;
            }

            // Handle vertical top bound
            if (ballY < 0) {
                ballVY = -ballVY;
            }
        }

        private void handleBricks() {
            for (int i = 0; i < bricks.size(); i++) {
                Brick brick = bricks.get(i);
                if (brick.getX() == ballX && brick.getY() == ballY) {
                    if (brick.getDurability() <= 0) {
                        bricks.remove(i);
                        i--; // Decrease index to compensate for list size decrease
                        brickCount--;
                        score += 100;
                        levelCleared = true; // This tick removed a brick
                    } else {
                        brick.setDurability(brick.getDurability() - 1);
                        ballVY = -ballVY;
                        break; // Assume only one brick can be hit per tick
                    }
                }
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            paddleX = 5; // Centered at y=8
            ballX = 5;  // Safe default x
            ballY = 7;  // Safe default y just above the paddle
            ballVX = 0; // Safe default vx
            ballVY = -1;// Safe default vy upwards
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
            return brickCount;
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

            public void setDurability(int durability) {
                this.durability = durability;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}