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
        private int paddleX = 5;  // Paddle always stays at y=8
        private int ballX = 5;
        private int ballY = 4;
        private int ballVX = 0;
        private int ballVY = -1;
        private int score = 0;
        private int lives = 3;
        private boolean levelCleared = false;
        private List<Brick> bricks = new ArrayList<>();
        
        public Engine() {}

        public void reset() {
            score = 0;
            lives = 3;
            levelCleared = false;
            paddleX = 5;  // Paddle always stays at y=8
            ballX = 5;
            ballY = 4;
            ballVX = 0;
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
            movePaddle(move);
            moveBall();
            
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }

            handleWallAndPaddleCollisions();
            handleBricks();

            scoreUpdate();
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

            // Bounce ball off the left and right walls
            if (ballX <= 0 || ballX >= boardWidth) {
                ballVX = -ballVX;
            }

            // Bounce ball off the top wall
            if (ballY <= 0) {
                ballVY = -ballVY;
            }
        }

        private void handleWallAndPaddleCollisions() {
            // Paddle collision at y=8
            if (ballY == 7 && ballX >= paddleX - 1 && ballX <= paddleX + 1) {
                ballVY = -ballVY;
            }
        }

        private void handleBricks() {
            levelCleared = false;
            for (int i = bricks.size() - 1; i >= 0; i--) {
                Brick brick = bricks.get(i);
                if (brick.getX() == ballX && brick.getY() == ballY) {
                    if (brick.getDurability() <= 0) {
                        bricks.remove(i);
                        if (bricks.isEmpty()) {
                            levelCleared = true;
                        }
                    } else {
                        brick.setDurability(brick.getDurability() - 1);
                        bricks.remove(i);
                        if (bricks.isEmpty()) {
                            levelCleared = true;
                        }
                    }
                    ballVY = -ballVY;
                    return;
                }
            }
        }

        private void scoreUpdate() {
            for (Brick brick : bricks) {
                if (brick.getDurability() == 0) {
                    score += 100;
                    bricks.remove(brick);
                }
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            ballX = 5;
            ballY = 4;
            ballVX = 0;
            ballVY = -1;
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

        private static class Brick {
            private int x;
            private int y;
            private int durability;

            Brick(int x, int y, int durability) {
                this.x = x;
                this.y = y;
                this.durability = durability;
            }

            int getX() {
                return x;
            }

            int getY() {
                return y;
            }

            int getDurability() {
                return durability;
            }

            void setDurability(int durability) {
                this.durability = durability;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}