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
        private int ballX = 0;
        private int ballY = 0;
        private int ballVX = 0;
        private int ballVY = 0;
        private int score = 0;
        private int lives = 0;
        private boolean levelCleared = false;
        private List<Brick> bricks = new ArrayList<>();
        
        public Engine() {}

        public void reset() {
            score = 0;
            lives = 3;
            levelCleared = false;
            paddleX = 5;  // Safe center at y=8, paddle is fixed
            ballX = 5;    // Safe default x
            ballY = 7;    // Safe default y just above paddle
            ballVX = -1;
            ballVY = -2;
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
                if (lives <= 0) {
                    lives = 0;  // Ensure lives don't go below zero
                }
                repositionBallAndPaddleAfterLoss();
                return;
            }

            handleWallAndPaddleCollisions();
            handleBricks();

            levelCleared = (levelCleared && getBrickCount() == 0);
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
                default:
                    // Do nothing, paddle stays at the same position
                    break;
            }
        }

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;
        }

        private void handleWallAndPaddleCollisions() {
            handleVerticalWalls();
            handleHorizontalWalls();
            handlePaddleCollisions();
        }

        private void handleVerticalWalls() {
            if (ballX <= 0 || ballX >= boardWidth) {
                ballVX = -ballVX;
            }
        }

        private void handleHorizontalWalls() {
            if (ballY < 0) {
                ballVY = -ballVY;
            }
        }

        private void handlePaddleCollisions() {
            int ballNextX = ballX + ballVX;
            int ballNextY = ballY + ballVY;

            int ballCenter = ballX + Math.abs(ballVX / 2);

            if (ballNextY + Math.abs(ballVY / 2) > boardHeight - 2 &&
                paddleX <= ballCenter &&
                paddleX + Math.abs(ballVX / 2) > ballCenter &&
                ballNextX <= boardWidth &&
                ballNextX >= 0
                )
            {
                ballVY = -ballVY;
            }
        }

        private void handleBricks() {
            List<Brick> removedBricks = new ArrayList<>();
            
            for (Brick brick : bricks) {
                if (brick.collidesWithBall(ballX, ballY, ballVX, ballVY)) {
                    removedBricks.add(brick);
                }
            }
            
            for (Brick brick : removedBricks) {
                brick.reduceDurability();
                
                if (brick.getDurability() <= 0) {
                    bricks.remove(brick);
                }
                
                score += 100;
            }

            levelCleared = removedBricks.size() > 0 && getBrickCount() == 0;
        }

        private void repositionBallAndPaddleAfterLoss() {
            reset(); // Reset to ensure game continues properly without calling reset externally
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
            int x;
            int y;
            int durability;

            Brick(int x, int y, int durability) {
                this.x = x;
                this.y = y;
                this.durability = durability;
            }

            boolean collidesWithBall(int ballX, int ballY, int ballVX, int ballVY) {
                return ballX >= x && ballX <= x + 1 && ballY >= y && ballY <= y + 1;
            }

            void reduceDurability() {
                this.durability -= 1;
            }

            int getDurability() {
                return this.durability;
            }
        }

    }

    public enum Move {
        LEFT, RIGHT, NONE
    }

}