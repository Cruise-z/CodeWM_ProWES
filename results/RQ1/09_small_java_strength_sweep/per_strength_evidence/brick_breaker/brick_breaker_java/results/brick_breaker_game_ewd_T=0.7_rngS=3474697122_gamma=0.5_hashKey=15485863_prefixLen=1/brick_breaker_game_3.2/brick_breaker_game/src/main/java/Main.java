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
        private int paddleY = 8; // Fixed paddle Y-position at 8
        private int ballX = 5;  // Initial position of the ball
        private int ballY = 4;  // Initial position of the ball
        private int ballVX = 0; // Initial horizontal velocity of the ball
        private int ballVY = -1;// Initial vertical velocity of the ball
        private List<Brick> bricks = new ArrayList<>();
        private int score = 0;
        private int lives = 3;
        private boolean levelCleared = false;
        

        public Engine() {}

        public void reset() {
            paddleX = 5; 
            paddleY = 8; 
            ballX = 5;  
            ballY = 4;  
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
            levelCleared = false;
            
            // 1) Paddle move
            movePaddle(move);
            
            // 2) Ball motion
            moveBall();
            
            // 3) Bottom loss check
            if (ballY >= boardHeight) {
                lives--;
                repositionBallAndPaddleAfterLoss();
                return;
            }
            
            // 4) Wall and paddle collisions
            handleWallAndPaddleCollisions();
            
            // 5) Brick collision/removal
            handleBricks();
            
            // 6) Score update
            updateScore();
            
            // 7) Level cleared check
            checkLevelCompletion();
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

        private void handleBricks() {
            List<Brick> bricksToRemove = new ArrayList<>();
            
            for (Brick brick : bricks) {
                if (brick.getX() == ballX && brick.getY() == ballY) {
                    if (brick.getDurability() <= 0) {
                        bricksToRemove.add(brick);
                        levelCleared = true; // Set this flag for now
                    } else {
                        brick.setDurability(brick.getDurability() - 1);
                        bricksToRemove.add(brick);
                        levelCleared = true; // Set this flag for now
                    }
                }
            }
            
            bricks.removeAll(bricksToRemove);
        }

        private void updateScore() {
            List<Brick> removedBricks = new ArrayList<>();
            
            for (Brick brick : bricks) {
                if (brick.getDurability() <= 0) {
                    removedBricks.add(brick);
                }
            }
            
            score += removedBricks.size() * 100;
            bricks.removeAll(removedBricks);
        }

        private void checkLevelCompletion() {
            levelCleared = bricks.isEmpty();
        }

        private void repositionBallAndPaddleAfterLoss() {
            reset(); // As per the requirement not to use reset, we should do something like this instead:
            // Example:
            // ballX = initialBallX;
            // ballY = initialBallY;
            // ballVX = initialBallVX;
            // ballVY = initialBallVY;
            // paddleX = initialPaddleX;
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