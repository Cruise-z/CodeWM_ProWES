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
        private int paddleX = 5; // Initial position of paddle, center at y=8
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
            ballX = 5;
            ballY = 7;
            ballVX = 0;
            ballVY = -1;
            score = 0;
            lives = 3;
            levelCleared = false;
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
            levelCleared = false;
            
            // 1) Paddle move
            handlePaddleMovement(move);
            
            // 2) Ball motion
            moveBall();
            
            // 3) Bottom loss check
            if (checkBottomCrossing()) {
                lives--;
                if (lives <= 0) {
                    reset(); // Optional: Reset game if lives are exhausted
                }
                repositionBallAndPaddleAfterLoss();
                return;
            }
            
            // 4) Wall and paddle collisions
            handleWallAndPaddleCollisions();
            
            // 5) Brick collision/removal
            handleBricks();
            
            // 6) Score update
            updateScore();
            
            // 7) Level cleared state
            checkLevelCleared();
        }

        private void handlePaddleMovement(Move move) {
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

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private boolean checkBottomCrossing() {
            return ballY >= boardHeight;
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
            if (ballY == 7 && ballX >= paddleX - 1 && ballX <= paddleX + 1) {
                ballY = 7;
                ballVY = -ballVY;
            }
        }

        private void handleBricks() {
            for (int i = bricks.size() - 1; i >= 0; i--) {
                Brick brick = bricks.get(i);
                if (brick.getX() == ballX && brick.getY() == ballY) {
                    if (brick.getDurability() <= 1) {
                        bricks.remove(i);
                    } else {
                        brick.setDurability(brick.getDurability() - 1);
                    }
                    ballVY = -ballVY;
                    break;
                }
            }
        }

        private void updateScore() {
            score += (bricks.isEmpty() ? 0 : 100);
        }

        private void checkLevelCleared() {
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
        }
    }

    public enum Move {
        LEFT, RIGHT, NONE
    }
}