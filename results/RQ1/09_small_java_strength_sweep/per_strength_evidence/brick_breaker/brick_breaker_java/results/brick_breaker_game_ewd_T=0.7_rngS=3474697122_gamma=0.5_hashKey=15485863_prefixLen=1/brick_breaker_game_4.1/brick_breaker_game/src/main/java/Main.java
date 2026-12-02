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
            
            if (handleBallBottomBoundary()) {
                return;
            }
            
            handleWallAndPaddleCollisions();
            handleBricksCollisions();
            
            levelCleared = (levelCleared && getBrickCount() == 0);
        }

        private boolean handleBallBottomBoundary() {
            if (ballY >= boardHeight) {
                lives--;
                if (lives <= 0) {
                    lives = 0;
                }
                levelCleared = false;
                repositionBallAndPaddleAfterLoss();
                return true;  // Early exit, other checks skipped on bottom collision
            } 
            return false;
        }

        private void movePaddle(Move move) {
            switch (move) {
                case LEFT:
                    paddleX = Math.max(0, paddleX - 1);
                    break;
                case RIGHT:
                    paddleX = Math.min(boardWidth - 1, paddleX + 1);
                    break;
                case NONE:
                default:
                    // Paddle stays at the same position.
                    break;
            }
        }

        private void moveBall() {
            ballX += ballVX;
            ballY += ballVY;
            
            // Handle ball going out of left and right walls.
            if (ballX <= 0 || ballX >= boardWidth) {
                ballVX = -ballVX;
            }
            
            // Handle ball going out of the top.
            if (ballY <= 0) {
                ballVY = -ballVY;
            }
        }

        private void handleWallAndPaddleCollisions() {
            int ballNextX = ballX + ballVX;
            int ballNextY = ballY + ballVY;

            // Handle ball collision with paddle.
            if (ballNextX <= paddleX || ballNextX >= paddleX || ballNextY + ballVY >= boardHeight - 2) {
                if (paddleX <= ballNextX && ballNextX <= paddleX + 2 && ballNextY + ballVY >= boardHeight - 2) {
                    // Calculate bounce effect based on where the paddle was struck.
                    int offset = ballNextX - paddleX - 1;
                    if (offset < 0) {
                        offset = -offset;
                        ballVX = -offset - 1;
                        ballVY = -2;
                    } else if (offset == 0) {
                        ballVX = 0;
                        ballVY = -2;
                    } else {
                        ballVX = offset + 1;
                        ballVY = -2;
                    }
                }
            }

            // Handle ball collision with walls.
            if (ballNextX <= 0 || ballNextX >= boardWidth) {
                ballVX = -ballVX;
            } 
            if (ballNextY <= 0) {
                ballVY = -ballVY;
            } 
        }

        private void handleBricksCollisions() {
            int ballNextX = ballX + ballVX;
            int ballNextY = ballY + ballVY;

            for (int i = bricks.size() - 1; i >= 0; i--) {
                Brick brick = bricks.get(i);

                if (brick.getX() <= ballNextX && ballNextX <= brick.getX() + 0 &&
                        brick.getY() <= ballNextY && ballNextY <= brick.getY() + 0 ||
                        brick.getX() <= ballNextX + ballVX && ballNextX + ballVX <= brick.getX() + 0 &&
                        brick.getY() <= ballNextY + ballVY && ballNextY + ballVY <= brick.getY() + 0 ||
                        brick.getX() <= ballNextX - ballVX && ballNextX - ballVX <= brick.getX() + 0 &&
                        brick.getY() <= ballNextY - ballVY && ballNextY - ballVY <= brick.getY() + 0 ||
                        brick.getX() <= ballNextX - ballVX && ballNextX - ballVX <= brick.getX() + 0 &&
                        brick.getY() <= ballNextY + ballVY && ballNextY + ballVY <= brick.getY() + 0 ||
                        brick.getX() <= ballNextX - ballVX && ballNextX - ballVX <= brick.getX() + 0 &&
                        brick.getY() <= ballNextY - ballVY && ballNextY - ballVY <= brick.getY() + 0 ||
                        brick.getX() <= ballNextX - ballVX && ballNextX - ballVX <= brick.getX() + 0 &&
                        brick.getY() <= ballNextY + ballVY && ballNextY + ballVY <= brick.getY() + 0 ||
                        brick.getX() <= ballNextX - ballVX && ballNextX - ballVX <= brick.getX() + 0 &&
                        brick.getY() <= ballNextY - ballVY && ballNextY - ballVY <= brick.getY() + 0 ||
                        brick.getX() <= ballNextX - ballVX && ballNextX - ballVX <= brick.getX() + 0 &&
                        brick.getY() <= ballNextY + ballVY && ballNextY + ballVY <= brick.getY() + 0
                ) { 
                    // Simple hit detection (considering ball size as 0,0 in the center).
                    // A bit of simplification for a perfect square grid.
                    if (brick.getX() <= ballNextX && ballNextX <= brick.getX() + 0 ||
                            brick.getY() <= ballNextY && ballNextY <= brick.getY() + 0 ||
                            brick.getX() <= ballNextX - ballVX && ballNextX - ballVX <= brick.getX() + 0 ||
                            brick.getY() <= ballNextY - ballVY && ballNextY - ballVY <= brick.getY() + 0
                            ) { 
                        
                        // Bounced on the side, invert VX direction.
                        ballVX = -ballVX;
                        bricks.remove(i);
                        score += 100;
                        levelCleared = true;  // Temp set for this round.
                    } else {
                        // Bounced on the top or bottom.
                        ballVY = -ballVY;
                        bricks.remove(i);
                        score += 100;
                        levelCleared = true;  // Temp set for this round.
                    }
                }
                
            }
        }

        private void repositionBallAndPaddleAfterLoss() {
            paddleX = 5;  // Safe center at y=8, paddle is fixed
            ballX = 5;    // Safe default x
            ballY = 7;    // Safe default y just above paddle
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

    }

    public enum Move {
        LEFT, RIGHT, NONE
    }

    public static class Brick {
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

    }

}