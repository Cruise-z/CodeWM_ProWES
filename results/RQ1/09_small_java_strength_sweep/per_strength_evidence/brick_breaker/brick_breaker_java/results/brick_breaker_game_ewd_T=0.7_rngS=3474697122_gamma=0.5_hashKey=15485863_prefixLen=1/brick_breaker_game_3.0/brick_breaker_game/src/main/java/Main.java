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

            if (lives <= 0) {
                return;
            }

            handleWallAndPaddleCollisions();
            handleBricksCollisions();
            updateScore();
            checkLevelCompletion();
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
                if (lives <= 0) {
                    // Game Over, can reset if needed
                }
                repositionBallAndPaddleAfterLoss();
            }
        }

        private void handleWallAndPaddleCollisions() {
            // Left wall collision
            if (ballX <= 0) {
                ballX = 0;
                ballVX = -ballVX;
            }
            // Right wall collision
            if (ballX >= boardWidth - 1) {
                ballX = boardWidth - 1;
                ballVX = -ballVX;
            }
            // Top wall collision
            if (ballY <= 0) {
                ballY = 0;
                ballVY = -ballVY;
            }
            // Paddle collision
            if (ballY == paddleY && ballX >= paddleX && ballX <= paddleX + 1) {
                ballY = paddleY - 1;
                ballVY = -ballVY;
            }
        }

        private void handleBricksCollisions() {
            Brick brickToRemove = null;
            for (Brick brick : bricks) {
                if (brick.getX() <= ballX && brick.getX() + 1 >= ballX &&
                    brick.getY() <= ballY && brick.getY() + 1 >= ballY) {
                    brick.setDurability(brick.getDurability() - 1);
                    if (brick.getDurability() <= 0) {
                        brickToRemove = brick;
                        break;
                    } else {
                        // Handle partial collision logic if needed
                    }
                    ballVY = -ballVY;
                }
            }
            if (brickToRemove != null) {
                bricks.remove(brickToRemove);
            }
        }

        private void updateScore() {
            int bricksRemovedThisTick = bricks.stream()
                .filter(Brick::isDestroyed)
                .count();
            score += bricksRemovedThisTick * 100;
        }

        private void checkLevelCompletion() {
            levelCleared = bricks.isEmpty();
        }

        private void repositionBallAndPaddleAfterLoss() {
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

            boolean isDestroyed() {
                return durability <= 0;
            }
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}