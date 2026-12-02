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
        private int paddleX = 5; // Initial position of paddle, centered
        private int paddleY = 8; // Fixed paddle Y coordinate
        private int ballX = 5;  // Initial position of ball
        private int ballY = 7;  // Initial position of ball
        private int ballVX = 0; // Initial horizontal velocity of ball
        private int ballVY = -1;// Initial vertical velocity of ball
        private List<Brick> bricks = new ArrayList<>();
        private int score = 0;
        private int lives = 3;
        private boolean levelCleared = false;

        public Engine() {}

        public void reset() {
            paddleX = 5; 
            paddleY = 8; 
            ballX = 5;  
            ballY = 7;  
            ballVX = 0; 
            ballVY = -1;
            bricks.clear();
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
            bricks.add(new Brick(x, y, durability));
        }

        public void tick(Move move) {
            handlePaddleMove(move);
            handleBallMotion();
            handleBottomLoss();
            handleWallAndPaddleCollisions();
            handleBricksCollisions();
            handleScoreUpdate();
        }

        private void handlePaddleMove(Move move) {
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
                default:
                    // Do nothing
                    break;
            }
        }

        private void handleBallMotion() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private void handleBottomLoss() {
            if (ballY >= boardHeight) {
                lives--;
                levelCleared = false;
                repositionBallAndPaddleAfterLoss();
            }
        }

        private void handleWallAndPaddleCollisions() {
            handleLeftRightWallCollision();
            handleTopWallCollision();
            handlePaddleCollision();
        }

        private void handleLeftRightWallCollision() {
            if (ballX <= 0 || ballX >= boardWidth - 1) {
                ballVX = -ballVX;
            }
        }

        private void handleTopWallCollision() {
            if (ballY <= 0) {
                ballVY = -ballVY;
            }
        }

        private void handlePaddleCollision() {
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballVY = -ballVY;
            }
        }

        private void handleBricksCollisions() {
            Brick brickToRemove = null;
            for (Brick brick : bricks) {
                if (brick.getX() == ballX && brick.getY() == ballY) {
                    if (brick.getDurability() == 1) {
                        brickToRemove = brick;
                        score += 100;
                        bricks.remove(brick);
                        if (bricks.isEmpty()) {
                            levelCleared = true;
                        }
                    } else {
                        brick.setDurability(brick.getDurability() - 1);
                        bricks.remove(brick);
                        bricks.add(brick);
                        score += 100;
                        bricks.remove(brick);
                        if (bricks.isEmpty()) {
                            levelCleared = true;
                        }
                    }
                    ballVY = -ballVY;
                    break;
                }
            }
        }

        private void handleScoreUpdate() {}

        private void repositionBallAndPaddleAfterLoss() {
            paddleX = 5; 
            paddleY = 8; 
            ballX = 5;  
            ballY = 7;  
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